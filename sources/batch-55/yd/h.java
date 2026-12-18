package yd;

import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.LoadControl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class h implements k5.p {
    public final /* synthetic */ LoadControl a;

    public /* synthetic */ h(LoadControl loadControl) {
        this.a = loadControl;
    }

    public final Object get() {
        return ExoPlayer.Builder.o(this.a);
    }
}
