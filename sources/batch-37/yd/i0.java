package yd;

import io.bidmachine.media3.exoplayer.ExoPlayerImplInternal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class i0 implements ExoPlayerImplInternal.PlaybackInfoUpdateListener {
    public final /* synthetic */ io.bidmachine.media3.exoplayer.a a;

    public /* synthetic */ i0(io.bidmachine.media3.exoplayer.a aVar) {
        this.a = aVar;
    }

    public final void onPlaybackInfoUpdate(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        io.bidmachine.media3.exoplayer.a.l(this.a, playbackInfoUpdate);
    }
}
