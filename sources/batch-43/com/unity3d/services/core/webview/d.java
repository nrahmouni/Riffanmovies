package com.unity3d.services.core.webview;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class d implements OnApplyWindowInsetsListener {
    public final /* synthetic */ WebView a;

    public /* synthetic */ d(WebView webView) {
        this.a = webView;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return WebView.a(this.a, view, windowInsetsCompat);
    }
}
