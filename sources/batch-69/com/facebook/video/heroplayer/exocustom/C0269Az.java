package com.facebook.video.heroplayer.exocustom;

import android.media.MediaCodec;
import com.facebook.ads.redexgen.X.mf;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final /* synthetic */ class C0269Az implements MediaCodec.OnFrameRenderedListener {
    public final /* synthetic */ AN A00;
    public final /* synthetic */ mf A01;

    public /* synthetic */ C0269Az(mf mfVar, AN an) {
        this.A01 = mfVar;
        this.A00 = an;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        this.A01.A00(this.A00, mediaCodec, j, j2);
    }
}
