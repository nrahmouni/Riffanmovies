package oe;

import io.bidmachine.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ PreloadMediaSource a;

    public /* synthetic */ h(PreloadMediaSource preloadMediaSource) {
        this.a = preloadMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreloadMediaSource.b(this.a);
    }
}
