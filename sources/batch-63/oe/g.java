package oe;

import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ PreloadMediaSource a;
    public final /* synthetic */ Timeline b;

    public /* synthetic */ g(PreloadMediaSource preloadMediaSource, Timeline timeline) {
        this.a = preloadMediaSource;
        this.b = timeline;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreloadMediaSource.e(this.a, this.b);
    }
}
