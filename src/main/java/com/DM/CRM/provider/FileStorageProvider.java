package com.DM.CRM.provider;

import org.springframework.core.io.Resource;

import java.io.InputStream;

/**
 * Where file bytes are kept. app.provider.storage picks the class:
 * local = LocalFileStorageProvider (VPS disk), r2 = R2FileStorageProvider (added when keys arrive).
 * A key looks like "12/3f9c....png" (clientId first). Callers never build disk paths themselves.
 */
public interface FileStorageProvider {

    /** Writes the bytes under the key. Fails if the key already exists. */
    void save(String key, InputStream data);

    /** Opens the stored file. Throws NotFoundException when it is missing. */
    Resource load(String key);

    /** Deletes the file. Does nothing when it is already gone. */
    void delete(String key);
}