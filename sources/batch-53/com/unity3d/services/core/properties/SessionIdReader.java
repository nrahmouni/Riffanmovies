package com.unity3d.services.core.properties;

import java.util.UUID;
import wh.p;

/* JADX INFO: compiled from: SessionIdReader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class SessionIdReader {
    public static final SessionIdReader INSTANCE = new SessionIdReader();
    private static final String sessionId;

    private SessionIdReader() {
    }

    static {
        String string = UUID.randomUUID().toString();
        p.f(string, "randomUUID().toString()");
        sessionId = string;
    }

    public final String getSessionId() {
        return sessionId;
    }
}
