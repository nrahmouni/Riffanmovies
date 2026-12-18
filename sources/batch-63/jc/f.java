package jc;

import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.load.MraidJsLoader;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.util.PathProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ MraidJsLoader.DownloadResultListener a;
    public final /* synthetic */ AdPayload b;
    public final /* synthetic */ PathProvider c;
    public final /* synthetic */ Downloader d;
    public final /* synthetic */ VungleThreadPoolExecutor e;

    public /* synthetic */ f(MraidJsLoader.DownloadResultListener downloadResultListener, AdPayload adPayload, PathProvider pathProvider, Downloader downloader, VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        this.a = downloadResultListener;
        this.b = adPayload;
        this.c = pathProvider;
        this.d = downloader;
        this.e = vungleThreadPoolExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MraidJsLoader.a(this.a, this.b, this.c, this.d, this.e);
    }
}
