package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.m4;
import com.facebook.ads.redexgen.X.or;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class E0 implements Comparable<E0> {
    public final boolean A00;
    public final boolean A01;

    public E0(or orVar, int i) {
        this.A00 = (orVar.A0H & 1) != 0;
        this.A01 = AnonymousClass92.A0S(i, false);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final int compareTo(E0 e0) {
        return m4.A01().A09(this.A01, e0.A01).A09(this.A00, e0.A00).A05();
    }
}
