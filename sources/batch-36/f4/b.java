package f4;

import com.google.android.exoplayer2.offline.DownloadService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ DownloadService.b a;
    public final /* synthetic */ DownloadService b;

    public /* synthetic */ b(DownloadService.b bVar, DownloadService downloadService) {
        this.a = bVar;
        this.b = downloadService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService.b.c(this.a, this.b);
    }
}
