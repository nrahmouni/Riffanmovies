package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class W0 {
    public static final AtomicReference<InterfaceC0357Vz> A00 = new AtomicReference<>(null);

    public static InterfaceC0357Vz A00() {
        InterfaceC0357Vz errorLogger = A00.get();
        if (errorLogger == null) {
            return new PR();
        }
        return errorLogger;
    }

    public static void A01(InterfaceC0357Vz interfaceC0357Vz) {
        A00.set(interfaceC0357Vz);
    }
}
