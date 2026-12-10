package com.DM.CRM.render;

import org.apache.poi.ss.usermodel.CellStyle;

/** The cell styles of one Excel workbook (styles belong to a workbook, so they are made once per file). */
public record XlsxStyles(CellStyle title, CellStyle head, CellStyle money, CellStyle whole, CellStyle percent) {
}
