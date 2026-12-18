package b;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.yk.e.activity.RewardWebActivity;

/* JADX INFO: compiled from: RewardWebActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class r extends WebViewClient {
    public final /* synthetic */ RewardWebActivity a;

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return false;
    }

    public r(RewardWebActivity rewardWebActivity) {
        this.a = rewardWebActivity;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.a.ll丨L1ii.setVisibility(8);
        this.a.I丨L.setVisibility(0);
    }
}
