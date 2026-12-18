package de;

import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.OfflineLicenseHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d0 implements Runnable {
    public final /* synthetic */ OfflineLicenseHelper a;
    public final /* synthetic */ com.google.common.util.concurrent.d b;
    public final /* synthetic */ DrmSession c;

    public /* synthetic */ d0(OfflineLicenseHelper offlineLicenseHelper, com.google.common.util.concurrent.d dVar, DrmSession drmSession) {
        this.a = offlineLicenseHelper;
        this.b = dVar;
        this.c = drmSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineLicenseHelper.e(this.a, this.b, this.c);
    }
}
