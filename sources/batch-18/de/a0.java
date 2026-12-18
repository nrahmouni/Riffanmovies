package de;

import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.OfflineLicenseHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class a0 implements Runnable {
    public final /* synthetic */ OfflineLicenseHelper a;
    public final /* synthetic */ DrmSession b;
    public final /* synthetic */ com.google.common.util.concurrent.d c;

    public /* synthetic */ a0(OfflineLicenseHelper offlineLicenseHelper, DrmSession drmSession, com.google.common.util.concurrent.d dVar) {
        this.a = offlineLicenseHelper;
        this.b = drmSession;
        this.c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineLicenseHelper.c(this.a, this.b, this.c);
    }
}
