package com.unity3d.services.ads.adunit;

import android.os.Bundle;
import android.view.View;
import com.unity3d.services.core.misc.ViewUtilities;
import com.unity3d.services.core.webview.WebViewApp;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class WebViewHandler implements IAdUnitViewHandler {
    public boolean create(IAdUnitActivity iAdUnitActivity) {
        return true;
    }

    public void onCreate(IAdUnitActivity iAdUnitActivity, Bundle bundle) {
    }

    public void onPause(IAdUnitActivity iAdUnitActivity) {
    }

    public void onResume(IAdUnitActivity iAdUnitActivity) {
    }

    public void onStart(IAdUnitActivity iAdUnitActivity) {
    }

    public void onStop(IAdUnitActivity iAdUnitActivity) {
    }

    public boolean destroy() {
        if (WebViewApp.getCurrentApp() != null && WebViewApp.getCurrentApp().getWebView() != null) {
            ViewUtilities.removeViewFromParent(WebViewApp.getCurrentApp().getWebView());
            return true;
        }
        return true;
    }

    public View getView() {
        if (WebViewApp.getCurrentApp() != null) {
            return WebViewApp.getCurrentApp().getWebView();
        }
        return null;
    }

    public void onDestroy(IAdUnitActivity iAdUnitActivity) {
        destroy();
    }
}
