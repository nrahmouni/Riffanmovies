package mc;

import android.os.Handler;
import android.webkit.WebView;
import com.vungle.ads.internal.ui.VungleWebClient;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ VungleWebClient a;
    public final /* synthetic */ Handler b;
    public final /* synthetic */ WebView c;

    public /* synthetic */ d(VungleWebClient vungleWebClient, Handler handler, WebView webView) {
        this.a = vungleWebClient;
        this.b = handler;
        this.c = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VungleWebClient.b(this.a, this.b, this.c);
    }
}
