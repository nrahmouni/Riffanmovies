package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.redexgen.X.Q0;
import com.facebook.ads.redexgen.X.QG;
import com.facebook.ads.redexgen.X.QH;
import com.facebook.ads.redexgen.X.QL;
import com.facebook.ads.redexgen.X.QN;
import com.facebook.ads.redexgen.X.QQ;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.Vk;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6I, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C6I implements QQ {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C6I(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    public final void ACD() {
        Vk.A00(new QG(this));
    }

    public final void ACH() {
        Vk.A00(new QH(this));
    }

    public final void ADB(V1 v1) {
        Vk.A00(new QN(this, v1));
    }

    public final void AE6() {
        Vk.A00(new Q0(this));
    }

    public final void AEB() {
        Vk.A00(new QL(this));
    }
}
