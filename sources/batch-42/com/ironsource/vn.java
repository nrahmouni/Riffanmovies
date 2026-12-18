package com.ironsource;

import android.content.Context;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class vn implements un {
    @Override // com.ironsource.un
    public void a(int i) {
        SDKUtils.setDebugMode(i);
    }

    @Override // com.ironsource.un
    public void a(Context context, String str, String str2, Map<String, String> map) {
        wh.p.g(context, "applicationContext");
        wh.p.g(str, "applicationKey");
        wh.p.g(str2, "userId");
        wh.p.g(map, "initParams");
        IronSourceNetwork.initSDK(context, str, str2, map);
    }

    @Override // com.ironsource.un
    public void a(ro roVar) {
        wh.p.g(roVar, "onNetworkSDKInitListener");
        IronSourceNetwork.addInitListener(roVar);
    }

    @Override // com.ironsource.un
    public void a(String str) {
        wh.p.g(str, "controllerConfig");
        SDKUtils.setControllerConfig(str);
    }

    @Override // com.ironsource.un
    public void b(String str) {
        wh.p.g(str, gu.a);
        SDKUtils.setControllerUrl(str);
    }
}
