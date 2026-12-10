package com.DM.CRM.service;

import com.DM.CRM.enums.InvoiceDocType;

import java.time.LocalDate;

/**
 * Gives the next document number: prefix / financial year / running number, for example INV/2026-27/0001.
 * The financial year runs April to March. Numbers are per document type and per financial year.
 * Must be called inside the transaction that saves the invoice, so a failed save never burns a number.
 */
public interface InvoiceNumberService {

    String next(InvoiceDocType docType, LocalDate issueDate);
}