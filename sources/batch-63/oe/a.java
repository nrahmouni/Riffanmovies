package oe;

import io.bidmachine.media3.exoplayer.source.MediaSource;
import io.bidmachine.media3.exoplayer.source.preload.BasePreloadManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ BasePreloadManager a;
    public final /* synthetic */ MediaSource b;

    public /* synthetic */ a(BasePreloadManager basePreloadManager, MediaSource mediaSource) {
        this.a = basePreloadManager;
        this.b = mediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BasePreloadManager.a(this.a, this.b);
    }
}
