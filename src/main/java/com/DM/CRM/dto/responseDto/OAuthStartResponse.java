package com.DM.CRM.dto.responseDto;

/** url = where the browser must go to log in. state is returned for Postman tests only. */
public record OAuthStartResponse(String url, String state) {
}
