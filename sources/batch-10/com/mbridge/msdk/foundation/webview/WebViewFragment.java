package com.mbridge.msdk.foundation.webview;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.fragment.BaseFragment;
import com.mbridge.msdk.foundation.tools.s0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class WebViewFragment extends BaseFragment {

    public class a implements BrowserView.e {
        public void a() {
            WebViewFragment.this.getActivity().finish();
        }

        public void a(WebView webView, int i, String str, String str2) {
        }

        public void a(WebView webView, String str) {
        }

        public boolean b(WebView webView, String str) {
            return false;
        }

        public void c(WebView webView, String str) {
        }

        public a() {
        }

        public void a(WebView webView, String str, Bitmap bitmap) {
            if (s0.a.b(str) && s0.a.a(WebViewFragment.this.getActivity().getApplicationContext(), str, null)) {
                WebViewFragment.this.getActivity().finish();
            }
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        BrowserView browserView = new BrowserView(getActivity());
        browserView.loadUrl(getActivity().getIntent().getExtras().getString("msg"));
        browserView.setListener(new a());
        return browserView;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
