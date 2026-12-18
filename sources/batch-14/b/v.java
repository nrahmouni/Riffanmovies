package b;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.yk.e.activity.GameActivity;

/* JADX INFO: compiled from: GameActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class v extends WebChromeClient {
    public final /* synthetic */ GameActivity a;

    public v(GameActivity gameActivity) {
        this.a = gameActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        this.a.I丨L.setProgress(i);
    }
}
