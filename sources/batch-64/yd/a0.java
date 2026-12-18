package yd;

import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.trackselection.TrackSelector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a0 implements k5.p {
    public final /* synthetic */ TrackSelector a;

    public /* synthetic */ a0(TrackSelector trackSelector) {
        this.a = trackSelector;
    }

    public final Object get() {
        return ExoPlayer.Builder.t(this.a);
    }
}
