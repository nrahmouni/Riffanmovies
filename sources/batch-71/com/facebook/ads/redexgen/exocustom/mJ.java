package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.6N;
import com.facebook.ads.redexgen.X.9A;
import com.facebook.ads.redexgen.X.Cr;
import com.facebook.ads.redexgen.X.Cs;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class mJ implements Cr, Cs {
    public final int A00;
    public final /* synthetic */ 9A A01;

    public mJ(9A r1, int i) {
        this.A01 = r1;
        this.A00 = i;
    }

    @MetaExoPlayerCustomization("Added in D21840558 for FBVP")
    public final long A81() {
        return 9A.A0W(this.A01)[this.A00].A0S();
    }

    public final boolean AAV() {
        return this.A01.A0f(this.A00);
    }

    public final void ABs() throws IOException {
        this.A01.A0d(this.A00);
    }

    public final int AGf(6N r3, nY nYVar, int i) {
        return this.A01.A0Y(this.A00, r3, nYVar, i);
    }

    public final int AJI(long j) {
        return this.A01.A0X(this.A00, j);
    }
}
