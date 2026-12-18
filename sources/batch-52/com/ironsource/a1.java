package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a1 implements z0 {
    private final fo a;

    public a1(fo foVar) {
        wh.p.g(foVar, "networkShowApi");
        this.a = foVar;
    }

    public void a(Activity activity, vj vjVar) {
        wh.p.g(activity, "activity");
        wh.p.g(vjVar, "adInstance");
        IronLog.ADAPTER_API.verbose("Show: networkInstanceId=" + vjVar.g() + " adInstanceId=" + vjVar.e());
        this.a.a(activity, vjVar, new HashMap());
    }

    public boolean a(vj vjVar) {
        wh.p.g(vjVar, "adInstance");
        return this.a.a(vjVar);
    }
}
