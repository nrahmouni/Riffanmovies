package f4;

import com.google.android.exoplayer2.offline.DownloadService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ DownloadService.c a;

    public /* synthetic */ c(DownloadService.c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService.c.a(this.a);
    }
}
