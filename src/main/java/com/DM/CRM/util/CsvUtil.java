package com.DM.CRM.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Small CSV helpers used by lead import and exports (UTF-8 or UTF-16 files, tab, comma or semicolon).
 */
public final class CsvUtil {

    private CsvUtil() {
    }

    /** Reads the file bytes as text. Detects UTF-8 BOM, UTF-16 LE/BE BOM; otherwise UTF-8. */
    public static String decode(byte[] data) {
        if (data == null || data.length == 0) {
            return "";
        }
        Charset charset = StandardCharsets.UTF_8;
        int offset = 0;
        if (data.length >= 3 && (data[0] & 0xFF) == 0xEF && (data[1] & 0xFF) == 0xBB && (data[2] & 0xFF) == 0xBF) {
            offset = 3;
        } else if (data.length >= 2 && (data[0] & 0xFF) == 0xFF && (data[1] & 0xFF) == 0xFE) {
            charset = StandardCharsets.UTF_16LE;
            offset = 2;
        } else if (data.length >= 2 && (data[0] & 0xFF) == 0xFE && (data[1] & 0xFF) == 0xFF) {
            charset = StandardCharsets.UTF_16BE;
            offset = 2;
        }
        return new String(data, offset, data.length - offset, charset);
    }

    /** Picks the separator that appears most in the header line: tab, semicolon or comma. */
    public static char detectDelimiter(String headerLine) {
        if (headerLine == null) {
            return ',';
        }
        int tabs = count(headerLine, '\t');
        int semicolons = count(headerLine, ';');
        int commas = count(headerLine, ',');
        if (tabs >= semicolons && tabs >= commas && tabs > 0) {
            return '\t';
        }
        if (semicolons > commas) {
            return ';';
        }
        return ',';
    }

    /** Splits one CSV line. Handles "quoted, values" and "" as an escaped quote. */
    public static List<String> splitLine(String line, char delimiter) {
        List<String> cells = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (inQuotes) {
                if (ch == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(ch);
                }
            } else if (ch == '"') {
                inQuotes = true;
            } else if (ch == delimiter) {
                cells.add(current.toString().trim());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }
        cells.add(current.toString().trim());
        return cells;
    }

    /** Makes a value safe for a CSV export (quotes it, and blocks spreadsheet formula injection). */
    public static String escape(String value) {
        if (value == null) {
            return "";
        }
        String safe = value;
        if (!safe.isEmpty() && "=+-@".indexOf(safe.charAt(0)) >= 0) {
            safe = "'" + safe;
        }
        if (safe.contains(",") || safe.contains("\"") || safe.contains("\n") || safe.contains("\r") || safe.contains("\t")) {
            return "\"" + safe.replace("\"", "\"\"") + "\"";
        }
        return safe;
    }

    private static int count(String text, char ch) {
        int total = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ch) {
                total++;
            }
        }
        return total;
    }
}
