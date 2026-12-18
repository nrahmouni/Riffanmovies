package jc;

import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.load.BaseAdLoader;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ BaseAdLoader a;
    public final /* synthetic */ DownloadRequest b;
    public final /* synthetic */ AssetDownloadListener.DownloadError c;

    public /* synthetic */ b(BaseAdLoader baseAdLoader, DownloadRequest downloadRequest, AssetDownloadListener.DownloadError downloadError) {
        this.a = baseAdLoader;
        this.b = downloadRequest;
        this.c = downloadError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseAdLoader.assetDownloadListener.1.b(this.a, this.b, this.c);
    }
}
