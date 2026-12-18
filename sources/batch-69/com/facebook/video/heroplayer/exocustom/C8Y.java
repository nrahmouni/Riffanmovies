package com.facebook.video.heroplayer.exocustom;

import android.media.AudioTrack;
import android.os.Handler;
import com.facebook.ads.redexgen.X.mw;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8Y, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final /* synthetic */ class C8Y implements Runnable {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ Handler A01;
    public final /* synthetic */ C3W A02;
    public final /* synthetic */ C8F A03;
    public final /* synthetic */ C8J A04;

    public /* synthetic */ C8Y(AudioTrack audioTrack, C8J c8j, Handler handler, C8F c8f, C3W c3w) {
        this.A00 = audioTrack;
        this.A04 = c8j;
        this.A01 = handler;
        this.A03 = c8f;
        this.A02 = c3w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mw.A0a(this.A00, this.A04, this.A01, this.A03, this.A02);
    }
}
