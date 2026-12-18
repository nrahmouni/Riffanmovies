package jc;

import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.load.MraidJsLoader;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ AssetDownloadListener.DownloadError a;
    public final /* synthetic */ DownloadRequest b;
    public final /* synthetic */ AdPayload c;
    public final /* synthetic */ File d;

    public /* synthetic */ g(AssetDownloadListener.DownloadError downloadError, DownloadRequest downloadRequest, AdPayload adPayload, File file) {
        this.a = downloadError;
        this.b = downloadRequest;
        this.c = adPayload;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MraidJsLoader.downloadJs.1.2.b(this.a, this.b, this.c, this.d);
    }
}
