package ie;

import io.bidmachine.media3.exoplayer.offline.DownloadHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ DownloadHelper a;

    public /* synthetic */ c(DownloadHelper downloadHelper) {
        this.a = downloadHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadHelper.d(this.a);
    }
}
