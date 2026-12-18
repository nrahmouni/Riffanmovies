package b;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.yk.e.activity.GameActivity;
import com.yk.e.util.DownloadManager;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: GameActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class e extends WebViewClient {
    public final /* synthetic */ GameActivity a;

    public e(GameActivity gameActivity) {
        this.a = gameActivity;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.contains(".apk")) {
            DownloadManager downloadManager = new DownloadManager();
            GameActivity gameActivity = this.a;
            downloadManager.get(gameActivity, gameActivity.Ilil.getMainParams(), this.a.Ilil.adPlcID, str);
            return true;
        }
        if (str.contains("tel:")) {
            GameActivity gameActivity2 = this.a;
            gameActivity2.iI丨LLL1 = str;
            GameActivity.IL1Iii(gameActivity2, str);
            return true;
        }
        if (str.startsWith("http") || str.startsWith("https")) {
            this.a.ILil.scrollTo(0, 0);
            return false;
        }
        StringUtil.gotoProtocol(this.a, str);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.a.I丨L.setVisibility(8);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.a.I丨L.setVisibility(0);
    }
}
