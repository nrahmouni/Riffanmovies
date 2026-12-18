package com.facebook.ads.redexgen.X;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class RunnableC0192Pn implements Runnable {
    public final /* synthetic */ 6j A00;
    public final /* synthetic */ ArrayList A01;

    public RunnableC0192Pn(6j r1, ArrayList arrayList) {
        this.A00 = r1;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (C0201Pw c0201Pw : this.A01) {
            this.A00.A0e(c0201Pw.A04, c0201Pw.A00, c0201Pw.A01, c0201Pw.A02, c0201Pw.A03);
        }
        this.A01.clear();
        this.A00.A05.remove(this.A01);
    }
}
