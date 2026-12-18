package ie;

import io.bidmachine.media3.exoplayer.offline.DownloadService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ DownloadService.b a;
    public final /* synthetic */ DownloadService b;

    public /* synthetic */ l(DownloadService.b bVar, DownloadService downloadService) {
        this.a = bVar;
        this.b = downloadService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService.b.a(this.a, this.b);
    }
}
