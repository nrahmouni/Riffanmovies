package com.yk.e.pl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ PreloadDownloadHandler a;
    public final /* synthetic */ String b;
    public final /* synthetic */ PreloadDownloadHandler.IGetMD5Callback c;

    public /* synthetic */ a(PreloadDownloadHandler preloadDownloadHandler, String str, PreloadDownloadHandler.IGetMD5Callback iGetMD5Callback) {
        this.a = preloadDownloadHandler;
        this.b = str;
        this.c = iGetMD5Callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreloadDownloadHandler.a(this.a, this.b, this.c);
    }
}
