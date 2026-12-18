package de;

import io.bidmachine.media3.exoplayer.drm.OfflineLicenseHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ OfflineLicenseHelper a;
    public final /* synthetic */ com.google.common.util.concurrent.d b;

    public /* synthetic */ b0(OfflineLicenseHelper offlineLicenseHelper, com.google.common.util.concurrent.d dVar) {
        this.a = offlineLicenseHelper;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineLicenseHelper.d(this.a, this.b);
    }
}
