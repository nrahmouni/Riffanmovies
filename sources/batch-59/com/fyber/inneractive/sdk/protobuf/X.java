package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class X implements Comparable {
    public final f0 a;
    public final int b;
    public final K1 c;
    public final boolean d;
    public final boolean e;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.b - ((X) obj).b;
    }

    public X(f0 f0Var, int i, K1 k1, boolean z, boolean z2) {
        this.a = f0Var;
        this.b = i;
        this.c = k1;
        this.d = z;
        this.e = z2;
    }
}
