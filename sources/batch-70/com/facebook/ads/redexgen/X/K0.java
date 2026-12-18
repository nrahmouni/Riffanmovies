package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class K0 implements Zo {
    public final WeakReference<5h> A00;

    public K0(5h r2) {
        this.A00 = new WeakReference<>(r2);
    }

    public /* synthetic */ K0(5h r1, 5o r2) {
        this(r1);
    }

    public final void ADT(Zn zn) {
        5h r1 = this.A00.get();
        if (r1 == null) {
            return;
        }
        5h.A09(r1, zn.A00() != null);
        5h.A07(r1);
    }
}
