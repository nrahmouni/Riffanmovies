package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x0 implements C0 {
    public final C0[] a;

    public final boolean a(Class cls) {
        for (C0 c0 : this.a) {
            if (c0.a(cls)) {
                return true;
            }
        }
        return false;
    }

    public final S0 b(Class cls) {
        for (C0 c0 : this.a) {
            if (c0.a(cls)) {
                return c0.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public x0(C0... c0Arr) {
        this.a = c0Arr;
    }
}
