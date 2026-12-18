package com.ironsource;

import android.webkit.JavascriptInterface;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class bh {
    private eh a;

    public bh(eh ehVar) {
        this.a = ehVar;
    }

    @JavascriptInterface
    public void receiveMessageFromExternal(String str) {
        Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/bh;->receiveMessageFromExternal(Ljava/lang/String;)V");
        CreativeInfoManager.onReceiveMessageFromExternal("com.supersonicads", this, str);
        safedk_bh_receiveMessageFromExternal_7f23ee0b59bf96e41d9a7f49a4a411da(str);
    }

    @JavascriptInterface
    public void safedk_bh_receiveMessageFromExternal_7f23ee0b59bf96e41d9a7f49a4a411da(String p0) {
        this.a.handleMessageFromAd(p0);
    }
}
