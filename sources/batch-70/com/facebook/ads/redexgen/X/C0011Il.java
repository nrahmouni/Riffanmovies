package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0011Il implements Zo {
    public final WeakReference<5Q> A00;

    public C0011Il(5Q r2) {
        this.A00 = new WeakReference<>(r2);
    }

    public /* synthetic */ C0011Il(5Q r1, 5Y r2) {
        this(r1);
    }

    public final void ADT(Zn zn) {
        5Q r1 = this.A00.get();
        if (r1 == null) {
            return;
        }
        5Q.A07(r1, zn.A00() != null);
        5Q.A05(r1);
    }
}
