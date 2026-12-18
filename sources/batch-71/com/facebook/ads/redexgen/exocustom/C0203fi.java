package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.MediaViewListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0203fi implements Y1 {
    public final /* synthetic */ MediaViewListener A00;
    public final /* synthetic */ C0202fh A01;

    public C0203fi(C0202fh c0202fh, MediaViewListener mediaViewListener) {
        this.A01 = c0202fh;
        this.A00 = mediaViewListener;
    }

    @Override // com.facebook.ads.redexgen.exocustom.Y1
    public final void ACn() {
        this.A00.onComplete(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.exocustom.Y1
    public final void AD9() {
        this.A00.onEnterFullscreen(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.exocustom.Y1
    public final void ADF() {
        this.A00.onExitFullscreen(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.exocustom.Y1
    public final void ADN() {
        this.A00.onFullscreenBackground(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.exocustom.Y1
    public final void ADP() {
        this.A00.onFullscreenForeground(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.exocustom.Y1
    public final void AEX() {
        this.A00.onPlay(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.exocustom.Y1
    public final void AFu() {
        this.A00.onVolumeChange(this.A01.A03, this.A01.A05.getVolume());
    }

    @Override // com.facebook.ads.redexgen.exocustom.Y1
    public final void onPause() {
        this.A00.onPause(this.A01.A03);
    }
}
