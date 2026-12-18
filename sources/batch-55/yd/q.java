package yd;

import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.RenderersFactory;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class q implements k5.p {
    public final /* synthetic */ RenderersFactory a;

    public /* synthetic */ q(RenderersFactory renderersFactory) {
        this.a = renderersFactory;
    }

    public final Object get() {
        return ExoPlayer.Builder.h(this.a);
    }
}
