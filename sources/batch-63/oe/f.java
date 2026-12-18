package oe;

import io.bidmachine.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ PreloadMediaSource a;
    public final /* synthetic */ long b;

    public /* synthetic */ f(PreloadMediaSource preloadMediaSource, long j2) {
        this.a = preloadMediaSource;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreloadMediaSource.d(this.a, this.b);
    }
}
