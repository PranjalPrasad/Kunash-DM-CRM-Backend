package com.DM.CRM.util;

import com.DM.CRM.enums.MediaType;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;

/**
 * Rules about upload files: allowed extensions, type, size limit and a check of the first bytes,
 * so a renamed .exe cannot pass as a .jpg. The content type we serve comes from the extension here,
 * never from what the browser said.
 */
public final class MediaFileUtil {

    public static final long MB = 1024L * 1024L;

    private static final Set<String> RASTER = Set.of("jpg", "jpeg", "png", "gif");
    private static final Set<String> IMAGES = Set.of("jpg", "jpeg", "png", "gif", "webp", "svg");
    private static final Set<String> VIDEOS = Set.of("mp4", "mov", "webm");
    private static final Set<String> DOCUMENTS = Set.of("pdf", "doc", "docx", "xls", "xlsx", "ppt", "pptx", "csv", "txt");

    private MediaFileUtil() {
    }

    /** Lower case extension without the dot. Empty text when the name has none. */
    public static String extensionOf(String name) {
        if (name == null) {
            return "";
        }
        int dot = name.lastIndexOf('.');
        if (dot < 0 || dot == name.length() - 1) {
            return "";
        }
        return name.substring(dot + 1).toLowerCase(Locale.ROOT);
    }

    public static boolean isAllowed(String ext) {
        return IMAGES.contains(ext) || VIDEOS.contains(ext) || DOCUMENTS.contains(ext);
    }

    /** jpg, jpeg, png, gif: formats Java can read, so we can measure and make a thumbnail. */
    public static boolean isRaster(String ext) {
        return RASTER.contains(ext);
    }

    public static MediaType typeOf(String ext) {
        if (IMAGES.contains(ext)) {
            return MediaType.IMAGE;
        }
        if (VIDEOS.contains(ext)) {
            return MediaType.VIDEO;
        }
        return MediaType.DOCUMENT;
    }

    public static long maxSizeFor(MediaType type) {
        return switch (type) {
            case IMAGE -> 10 * MB;
            case DOCUMENT -> 15 * MB;
            case VIDEO -> 25 * MB;
        };
    }

    public static String contentTypeOf(String ext) {
        return switch (ext) {
            case "jpg", "jpeg" -> "image/jpeg";
            case "png" -> "image/png";
            case "gif" -> "image/gif";
            case "webp" -> "image/webp";
            case "svg" -> "image/svg+xml";
            case "mp4" -> "video/mp4";
            case "mov" -> "video/quicktime";
            case "webm" -> "video/webm";
            case "pdf" -> "application/pdf";
            case "doc" -> "application/msword";
            case "docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "xls" -> "application/vnd.ms-excel";
            case "xlsx" -> "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            case "ppt" -> "application/vnd.ms-powerpoint";
            case "pptx" -> "application/vnd.openxmlformats-officedocument.presentationml.presentation";
            case "csv" -> "text/csv";
            case "txt" -> "text/plain";
            default -> "application/octet-stream";
        };
    }

    /**
     * True when the browser may open the file in a tab. SVG can carry scripts, and office files
     * and csv make no sense in a tab, so those are always downloads.
     */
    public static boolean canShowInline(String ext) {
        return (RASTER.contains(ext) || "webp".equals(ext)) || VIDEOS.contains(ext) || "pdf".equals(ext);
    }

    /** Checks the first bytes of the file against its extension. header holds the first len bytes (up to 512). */
    public static boolean signatureMatches(String ext, byte[] header, int len) {
        return switch (ext) {
            case "jpg", "jpeg" -> len >= 3 && u(header, 0) == 0xFF && u(header, 1) == 0xD8 && u(header, 2) == 0xFF;
            case "png" -> len >= 4 && u(header, 0) == 0x89 && ascii(header, len, 1, "PNG");
            case "gif" -> ascii(header, len, 0, "GIF8");
            case "webp" -> ascii(header, len, 0, "RIFF") && ascii(header, len, 8, "WEBP");
            case "svg" -> new String(header, 0, len, StandardCharsets.UTF_8).toLowerCase(Locale.ROOT).contains("<svg");
            case "mp4" -> ascii(header, len, 4, "ftyp");
            case "mov" -> ascii(header, len, 4, "ftyp") || ascii(header, len, 4, "moov") || ascii(header, len, 4, "mdat")
                    || ascii(header, len, 4, "wide") || ascii(header, len, 4, "free") || ascii(header, len, 4, "skip");
            case "webm" -> len >= 4 && u(header, 0) == 0x1A && u(header, 1) == 0x45 && u(header, 2) == 0xDF && u(header, 3) == 0xA3;
            case "pdf" -> ascii(header, len, 0, "%PDF");
            case "docx", "xlsx", "pptx" -> ascii(header, len, 0, "PK");
            case "doc", "xls", "ppt" -> len >= 4 && u(header, 0) == 0xD0 && u(header, 1) == 0xCF && u(header, 2) == 0x11 && u(header, 3) == 0xE0;
            case "csv", "txt" -> noNullByte(header, len);
            default -> false;
        };
    }

    /** Display name from the uploaded file name: no folder part, no odd characters, at most 200 characters. */
    public static String cleanName(String raw) {
        String name = raw == null ? "" : raw.replace('\\', '/');
        name = name.substring(name.lastIndexOf('/') + 1);
        name = name.replaceAll("[\\p{Cntrl}<>\":|?*]", "_").trim();
        if (name.isEmpty()) {
            return "file";
        }
        if (name.length() > 200) {
            String ext = extensionOf(name);
            String suffix = ext.isEmpty() ? "" : "." + ext;
            name = name.substring(0, 200 - suffix.length()) + suffix;
        }
        return name;
    }

    private static int u(byte[] data, int index) {
        return data[index] & 0xFF;
    }

    private static boolean ascii(byte[] data, int len, int offset, String text) {
        if (len < offset + text.length()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (data[offset + i] != (byte) text.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    private static boolean noNullByte(byte[] data, int len) {
        for (int i = 0; i < len; i++) {
            if (data[i] == 0) {
                return false;
            }
        }
        return true;
    }
}