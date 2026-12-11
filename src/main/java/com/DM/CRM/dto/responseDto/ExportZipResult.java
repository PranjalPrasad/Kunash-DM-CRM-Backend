package com.DM.CRM.dto.responseDto;

/** A finished export ZIP and how many data rows it holds (all CSV files together). */
public record ExportZipResult(byte[] content, int rowCount) {
}
