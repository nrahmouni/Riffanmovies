package yd;

import io.bidmachine.media3.exoplayer.ExoPlayerImplInternal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class q0 implements Runnable {
    public final /* synthetic */ io.bidmachine.media3.exoplayer.a a;
    public final /* synthetic */ ExoPlayerImplInternal.PlaybackInfoUpdate b;

    public /* synthetic */ q0(io.bidmachine.media3.exoplayer.a aVar, ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        this.a = aVar;
        this.b = playbackInfoUpdate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.bidmachine.media3.exoplayer.a.u(this.a, this.b);
    }
}
