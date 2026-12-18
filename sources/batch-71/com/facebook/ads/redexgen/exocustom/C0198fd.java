package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.Vg;
import com.facebook.ads.redexgen.X.WT;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0198fd extends Vg {
    public final /* synthetic */ C0195fa A00;
    public final /* synthetic */ V1 A01;

    public C0198fd(C0195fa c0195fa, V1 v1) {
        this.A00 = c0195fa;
        this.A01 = v1;
    }

    public final void A01() {
        if (this.A00.A00.A00() != null) {
            this.A00.A00.A00().onAdError(WT.A00(this.A01));
        }
    }
}
