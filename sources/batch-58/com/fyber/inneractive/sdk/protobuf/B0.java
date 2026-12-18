package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class B0 {
    public static final A0 a;
    public static final A0 b;

    static {
        A0 a0 = null;
        try {
            a0 = (A0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = a0;
        b = new A0();
    }
}
