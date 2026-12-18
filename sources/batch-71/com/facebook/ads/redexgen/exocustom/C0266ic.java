package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.redexgen.X.7L;
import com.facebook.ads.redexgen.X.Re;
import com.facebook.ads.redexgen.X.TF;
import com.facebook.ads.redexgen.X.V1;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0266ic implements Re {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 7L A01;
    public final /* synthetic */ 7L A02;
    public final /* synthetic */ TF A03;

    public C0266ic(7L r1, int i, TF tf, 7L r4) {
        this.A01 = r1;
        this.A00 = i;
        this.A03 = tf;
        this.A02 = r4;
    }

    public final void ACM() {
        7L.A0E(this.A01, this.A00, this.A03);
    }

    public final void ACN() {
        7L.A00(this.A01).ADj(this.A02, V1.A00(AdErrorType.NO_FILL));
    }
}
