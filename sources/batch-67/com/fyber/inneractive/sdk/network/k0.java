package com.fyber.inneractive.sdk.network;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class k0 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f125a;

    @Override // java.lang.Throwable
    public final String toString() {
        return String.valueOf(this.f125a);
    }

    public k0(String str, int i) {
        super(str);
        this.f125a = i;
    }
}
