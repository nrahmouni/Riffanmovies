package com.fyber.inneractive.sdk.activities;

import android.view.View;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveInternalBrowserActivity f104a;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/activities/i;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked("com.inneractive", view);
        safedk_i_onClick_1200834ee922fd5240cd40a80db83d37(view);
    }

    public i(InneractiveInternalBrowserActivity inneractiveInternalBrowserActivity) {
        this.f104a = inneractiveInternalBrowserActivity;
    }

    public void safedk_i_onClick_1200834ee922fd5240cd40a80db83d37(View p0) {
        WebView webView = this.f104a.e;
        if (webView == null || !webView.canGoBack()) {
            return;
        }
        this.f104a.e.goBack();
    }
}
