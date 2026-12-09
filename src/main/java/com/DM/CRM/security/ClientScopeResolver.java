package com.DM.CRM.security;

import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

/**
 * Turns "optional clientId from the screen filter" into a safe query scope.
 * clientId given: the caller must have access to it (403 otherwise).
 * clientId empty: Owner sees all, everyone else sees the clients assigned to them.
 */
@Component
public class ClientScopeResolver {

    private final ClientAccessService clientAccessService;

    public ClientScopeResolver(ClientAccessService clientAccessService) {
        this.clientAccessService = clientAccessService;
    }

    public ClientScope resolve(Long clientId) {
        Set<Long> ids = new HashSet<>();
        if (clientId != null) {
            clientAccessService.assertCanAccess(clientId);
            ids.add(clientId);
            return new ClientScope(false, ids);
        }
        if (clientAccessService.hasAllClientAccess()) {
            ids.add(-1L);
            return new ClientScope(true, ids);
        }
        ids.addAll(clientAccessService.accessibleClientIds());
        if (ids.isEmpty()) {
            ids.add(-1L);
        }
        return new ClientScope(false, ids);
    }
}
