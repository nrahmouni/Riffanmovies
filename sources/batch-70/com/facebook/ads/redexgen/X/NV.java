package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final /* synthetic */ class NV implements Runnable {
    public final /* synthetic */ id A00;
    public final /* synthetic */ NU A01;
    public final /* synthetic */ 72 A02;
    public final /* synthetic */ List A03;

    public /* synthetic */ NV(72 r1, id idVar, List list, NU nu) {
        this.A02 = r1;
        this.A00 = idVar;
        this.A03 = list;
        this.A01 = nu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A0a(this.A00, this.A03, this.A01);
    }
}
