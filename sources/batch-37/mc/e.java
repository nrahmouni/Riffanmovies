package mc;

import android.os.Handler;
import android.webkit.WebView;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.ui.view.WebViewAPI;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ WebViewAPI.MraidDelegate a;
    public final /* synthetic */ String b;
    public final /* synthetic */ JsonObject c;
    public final /* synthetic */ Handler d;
    public final /* synthetic */ VungleWebClient e;
    public final /* synthetic */ WebView f;

    public /* synthetic */ e(WebViewAPI.MraidDelegate mraidDelegate, String str, JsonObject jsonObject, Handler handler, VungleWebClient vungleWebClient, WebView webView) {
        this.a = mraidDelegate;
        this.b = str;
        this.c = jsonObject;
        this.d = handler;
        this.e = vungleWebClient;
        this.f = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VungleWebClient.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
