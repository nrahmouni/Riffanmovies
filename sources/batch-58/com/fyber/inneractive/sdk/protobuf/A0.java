package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class A0 {
    public static z0 a(Object obj, Object obj2) {
        z0 z0Var = (z0) obj;
        z0 z0Var2 = (z0) obj2;
        if (!z0Var2.isEmpty()) {
            if (!z0Var.a) {
                z0Var = z0Var.isEmpty() ? new z0() : new z0(z0Var);
            }
            if (!z0Var.a) {
                throw new UnsupportedOperationException();
            }
            if (!z0Var2.isEmpty()) {
                z0Var.putAll(z0Var2);
            }
        }
        return z0Var;
    }
}
