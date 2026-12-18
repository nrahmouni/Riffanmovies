package com.ironsource;

import android.annotation.SuppressLint;
import android.os.Build;
import android.webkit.WebView;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface yk {

    public static final class a implements yk {
        private WebView a;
        private boolean b;

        public a() {
            this(0, 1, null);
        }

        public a(int i) {
            this.b = i >= 19;
        }

        public /* synthetic */ a(int i, int i2, wh.i iVar) {
            this((i2 & 1) != 0 ? Build.VERSION.SDK_INT : i);
        }

        @SuppressLint({"NewApi"})
        private final void b(String str) {
            WebView webView = this.a;
            if (webView != null) {
                webView.evaluateJavascript(str, null);
            }
        }

        private final void c(String str) {
            WebView webView = this.a;
            if (webView != null) {
                IronSourceNetworkBridge.webviewLoadUrl(webView, "javascript:" + str);
            }
        }

        @Override // com.ironsource.yk
        public void a(WebView webView) {
            wh.p.g(webView, "webView");
            this.a = webView;
        }

        @Override // com.ironsource.yk
        public void a(String str) {
            wh.p.g(str, "script");
            try {
                if (this.b) {
                    b(str);
                } else {
                    c(str);
                }
            } catch (Throwable th) {
                n9.d().a(th);
                this.b = false;
                c(str);
            }
        }

        @Override // com.ironsource.yk
        public boolean a() {
            return this.a != null;
        }
    }

    void a(WebView webView);

    void a(String str);

    boolean a();
}
