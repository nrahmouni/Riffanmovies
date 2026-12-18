package mc;

import android.webkit.WebView;
import com.vungle.ads.internal.ui.VungleWebClient;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ VungleWebClient a;
    public final /* synthetic */ WebView b;

    public /* synthetic */ b(VungleWebClient vungleWebClient, WebView webView) {
        this.a = vungleWebClient;
        this.b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VungleWebClient.c(this.a, this.b);
    }
}
