package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.cT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class G0 implements cT {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0395Fy A01;

    public G0(C0395Fy c0395Fy, int i) {
        this.A01 = c0395Fy;
        this.A00 = i;
    }

    public final void ABr() {
        this.A01.A0E();
    }

    public final void ACZ() {
        this.A01.A0V(false, this.A00);
    }

    public final void ACy(int i) {
        C0395Fy.A02(this.A01, i);
    }

    public final void ADI(float f) {
        if (!this.A01.A08) {
            this.A01.A0J(f);
        }
    }

    public final void AFE(boolean z) {
        this.A01.A0U(z);
    }

    public final void AFg(String str) {
        this.A01.A0D.A0F().A3S(str);
        this.A01.A0I.A4b(this.A01.A0J.A7t());
        this.A01.A0K(3);
    }

    public final void AJr() {
        this.A01.setUnskippableSecondsComplete(false);
        this.A01.A0H.setProgressImmediate(0.0f);
        this.A01.A0H.setToolbarActionMode(2);
    }

    public final void AJs(float f) {
        this.A01.A0H.setProgress(100.0f * f);
    }
}
