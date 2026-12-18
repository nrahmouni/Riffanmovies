package jc;

import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.load.BaseAdLoader;
import java.io.File;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ File a;
    public final /* synthetic */ BaseAdLoader.assetDownloadListener.1 b;
    public final /* synthetic */ DownloadRequest c;
    public final /* synthetic */ BaseAdLoader d;

    public /* synthetic */ c(File file, BaseAdLoader.assetDownloadListener.1 r2, DownloadRequest downloadRequest, BaseAdLoader baseAdLoader) {
        this.a = file;
        this.b = r2;
        this.c = downloadRequest;
        this.d = baseAdLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseAdLoader.assetDownloadListener.1.a(this.a, this.b, this.c, this.d);
    }
}
