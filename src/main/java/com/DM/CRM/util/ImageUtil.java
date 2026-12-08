package com.DM.CRM.util;

import net.coobird.thumbnailator.Thumbnails;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

/**
 * Image helpers for the media library: measure without loading the whole picture, and make thumbnails
 * with Thumbnailator (free library, no Cloudinary needed).
 */
public final class ImageUtil {

    /** Pictures with more pixels than this are refused, so one small file cannot use all server memory. */
    public static final long MAX_PIXELS = 40_000_000L;

    private static final int THUMB_WIDTH = 480;
    private static final int THUMB_HEIGHT = 360;

    private ImageUtil() {
    }

    /** Returns {width, height} read from the file header, or null when Java cannot read this format. */
    public static int[] readSize(InputStream in) throws IOException {
        try (ImageInputStream stream = ImageIO.createImageInputStream(in)) {
            if (stream == null) {
                return null;
            }
            Iterator<ImageReader> readers = ImageIO.getImageReaders(stream);
            if (!readers.hasNext()) {
                return null;
            }
            ImageReader reader = readers.next();
            try {
                reader.setInput(stream, true, true);
                return new int[]{reader.getWidth(0), reader.getHeight(0)};
            } finally {
                reader.dispose();
            }
        }
    }

    /** jpg stays jpg. png and gif become png, so transparent areas do not turn black. */
    public static String thumbnailExtension(String ext) {
        return ("jpg".equals(ext) || "jpeg".equals(ext)) ? "jpg" : "png";
    }

    public static byte[] thumbnail(InputStream in, String ext) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Thumbnails.of(in)
                .size(THUMB_WIDTH, THUMB_HEIGHT)
                .outputFormat(thumbnailExtension(ext))
                .toOutputStream(out);
        return out.toByteArray();
    }
}