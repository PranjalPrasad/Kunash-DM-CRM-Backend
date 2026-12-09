package com.DM.CRM.security;

import java.util.Set;

/**
 * Which clients a list query may read. allClients = true for the Owner (ids is ignored).
 * ids is never empty (holds -1 when nothing is assigned) so "in :ids" is always valid JPQL.
 */
public record ClientScope(boolean allClients, Set<Long> ids) {
}
