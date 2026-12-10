package com.DM.CRM.enums;

/**
 * File type of a report download. fromLabel also accepts the file extension (pdf, csv, xlsx).
 */
public enum ReportFormat {

    PDF("PDF", "pdf", "application/pdf"),
    CSV("CSV", "csv", "text/csv; charset=UTF-8"),
    XLSX("Excel", "xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    private final String label;
    private final String extension;
    private final String contentType;

    ReportFormat(String label, String extension, String contentType) {
        this.label = label;
        this.extension = extension;
        this.contentType = contentType;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public String getExtension() {
        return extension;
    }

    public String getContentType() {
        return contentType;
    }

    public static ReportFormat fromLabel(String label) {
        for (ReportFormat value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)
                    || value.extension.equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ReportFormat: " + label);
    }
}
