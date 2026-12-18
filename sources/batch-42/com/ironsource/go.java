package com.ironsource;

import android.app.Activity;
import com.ironsource.sdk.IronSourceNetwork;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class go implements fo {
    @Override // com.ironsource.fo
    public void a(Activity activity, vj vjVar, Map<String, String> map) throws Exception {
        wh.p.g(activity, "activity");
        wh.p.g(vjVar, "adInstance");
        wh.p.g(map, "showParams");
        IronSourceNetwork.showAd(activity, vjVar, map);
    }

    @Override // com.ironsource.fo
    public boolean a(vj vjVar) {
        wh.p.g(vjVar, "adInstance");
        return IronSourceNetwork.isAdAvailableForInstance(vjVar);
    }
}
