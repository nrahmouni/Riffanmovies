package ie;

import io.bidmachine.media3.exoplayer.offline.DownloadHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ DownloadHelper a;
    public final /* synthetic */ DownloadHelper.Callback b;

    public /* synthetic */ f(DownloadHelper downloadHelper, DownloadHelper.Callback callback) {
        this.a = downloadHelper;
        this.b = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadHelper.c(this.a, this.b);
    }
}
