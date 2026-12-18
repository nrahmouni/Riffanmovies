package b;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.yk.e.activity.WebActivity;

/* JADX INFO: compiled from: WebActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b extends WebChromeClient {
    public final /* synthetic */ WebActivity a;

    public b(WebActivity webActivity) {
        this.a = webActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        this.a.I1I.setProgress(i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        if (!str.startsWith("http") && !str.startsWith("https")) {
            this.a.ILil.setText(str);
        } else {
            this.a.ILil.setText("加载中");
        }
    }
}
