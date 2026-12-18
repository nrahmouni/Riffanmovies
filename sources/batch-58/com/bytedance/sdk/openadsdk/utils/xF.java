package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class xF {
    public static void IlO(Uri uri, com.bytedance.sdk.openadsdk.core.vSq vsq) {
        if (vsq == null || !vsq.IlO(uri)) {
            return;
        }
        try {
            vsq.MY(uri);
        } catch (Exception e) {
            e.toString();
        }
    }

    public static String IlO(WebView webView, int i) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i;
    }
}
