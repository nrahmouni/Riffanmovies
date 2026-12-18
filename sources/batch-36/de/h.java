package de;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSessionManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ DefaultDrmSessionManager.d a;
    public final /* synthetic */ Format b;

    public /* synthetic */ h(DefaultDrmSessionManager.d dVar, Format format) {
        this.a = dVar;
        this.b = format;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultDrmSessionManager.d.c(this.a, this.b);
    }
}
