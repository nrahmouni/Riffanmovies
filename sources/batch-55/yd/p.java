package yd;

import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class p implements k5.p {
    public final /* synthetic */ MediaSource.Factory a;

    public /* synthetic */ p(MediaSource.Factory factory) {
        this.a = factory;
    }

    public final Object get() {
        return ExoPlayer.Builder.r(this.a);
    }
}
