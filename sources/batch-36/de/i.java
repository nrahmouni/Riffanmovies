package de;

import io.bidmachine.media3.exoplayer.drm.DefaultDrmSession;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSessionManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ DefaultDrmSession a;

    public /* synthetic */ i(DefaultDrmSession defaultDrmSession) {
        this.a = defaultDrmSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultDrmSessionManager.f.a(this.a);
    }
}
