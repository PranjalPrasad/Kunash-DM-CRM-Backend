package com.DM.CRM.util;

import java.util.Locale;

/**
 * Decides CGST + SGST (same state) or IGST (another state).
 * The first two digits of a GSTIN are the state code, so GSTINs are compared first. When a GSTIN is missing the
 * state names are compared. When nothing is known the sale is treated as inside the agency's own state.
 */
public final class GstUtil {

    private GstUtil() {
    }

    public static boolean isIntraState(String agencyGstin, String agencyState, String clientGstin, String clientState) {
        String agencyCode = stateCode(agencyGstin);
        String clientCode = stateCode(clientGstin);
        if (agencyCode != null && clientCode != null) {
            return agencyCode.equals(clientCode);
        }
        if (agencyState != null && !agencyState.isBlank() && clientState != null && !clientState.isBlank()) {
            return normalize(agencyState).equals(normalize(clientState));
        }
        return true;
    }

    private static String stateCode(String gstin) {
        if (gstin == null) {
            return null;
        }
        String value = gstin.trim();
        if (value.length() < 2 || !Character.isDigit(value.charAt(0)) || !Character.isDigit(value.charAt(1))) {
            return null;
        }
        return value.substring(0, 2);
    }

    private static String normalize(String state) {
        return state.trim().toLowerCase(Locale.ENGLISH).replaceAll("\\s+", " ");
    }
}