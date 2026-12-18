package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class S implements C0 {
    public static final S a = new S();

    public final boolean a(Class cls) {
        return a0.class.isAssignableFrom(cls);
    }

    public final S0 b(Class cls) {
        if (!a0.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (S0) a0.getDefaultInstance(cls.asSubclass(a0.class)).buildMessageInfo();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }
}
