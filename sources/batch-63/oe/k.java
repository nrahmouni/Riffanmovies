package oe;

import io.bidmachine.media3.exoplayer.source.MediaPeriod;
import io.bidmachine.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ PreloadMediaSource.c a;
    public final /* synthetic */ MediaPeriod b;

    public /* synthetic */ k(PreloadMediaSource.c cVar, MediaPeriod mediaPeriod) {
        this.a = cVar;
        this.b = mediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreloadMediaSource.c.a(this.a, this.b);
    }
}
