package mc;

import android.webkit.WebView;
import com.vungle.ads.internal.ui.VungleWebClient;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ VungleWebClient a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ String c;

    public /* synthetic */ c(VungleWebClient vungleWebClient, WebView webView, String str) {
        this.a = vungleWebClient;
        this.b = webView;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VungleWebClient.d(this.a, this.b, this.c);
    }
}
