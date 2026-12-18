package com.vungle.ads.internal.downloader;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ DownloadRequest a;
    public final /* synthetic */ AssetDownloader b;
    public final /* synthetic */ AssetDownloadListener c;

    public /* synthetic */ a(DownloadRequest downloadRequest, AssetDownloader assetDownloader, AssetDownloadListener assetDownloadListener) {
        this.a = downloadRequest;
        this.b = assetDownloader;
        this.c = assetDownloadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AssetDownloader.a(this.a, this.b, this.c);
    }
}
