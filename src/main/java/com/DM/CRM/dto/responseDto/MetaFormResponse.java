package com.DM.CRM.dto.responseDto;

/** One lead form of a Facebook page. linked = already linked to a campaign in the CRM. */
public record MetaFormResponse(String formId, String formName, String status, boolean linked) {
}
