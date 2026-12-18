package yd;

import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class f implements k5.p {
    public final /* synthetic */ BandwidthMeter a;

    public /* synthetic */ f(BandwidthMeter bandwidthMeter) {
        this.a = bandwidthMeter;
    }

    public final Object get() {
        return ExoPlayer.Builder.c(this.a);
    }
}
