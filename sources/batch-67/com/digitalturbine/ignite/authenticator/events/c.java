package com.digitalturbine.ignite.authenticator.events;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public enum c {
    FAILED_INIT_ENCRYPTION("failed to init encryption"),
    FAILED_EXTRACT_ENCRYPTED_DATA("failed to extract encrypted data"),
    FAILED_STORE_ENCRYPTED_DATA("failed to store encrypted data"),
    IGNITE_SERVICE_UNAVAILABLE("Ignite service unavailable"),
    IGNITE_SERVICE_INVALID_SESSION("Invalid session token"),
    ONE_DT_EMPTY_ENTITY("received empty one dt from the service"),
    ONE_DT_AUTHENTICATOR_DESTROYED("authenticator already destroyed");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, c> f91a = new HashMap();
    private final String value;

    static {
        for (c cVar : values()) {
            f91a.put(cVar.value, cVar);
        }
    }

    public final String a() {
        return this.value;
    }

    c(String str) {
        this.value = str;
    }
}
