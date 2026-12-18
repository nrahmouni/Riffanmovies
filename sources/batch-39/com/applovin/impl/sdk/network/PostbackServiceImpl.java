package com.applovin.impl.sdk.network;

import com.applovin.impl.e5;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinPostbackService;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class PostbackServiceImpl implements AppLovinPostbackService {
    private final k a;

    public void dispatchPostbackRequest(e eVar, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(eVar, r5.b.e, appLovinPostbackListener);
    }

    public String toString() {
        return "PostbackService{}";
    }

    public void dispatchPostbackAsync(String str, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(e.b(this.a).f(str).g(false).b(), appLovinPostbackListener);
    }

    public void dispatchPostbackRequest(e eVar, r5.b bVar, AppLovinPostbackListener appLovinPostbackListener) {
        e5 e5Var = new e5(eVar, bVar, this.a, appLovinPostbackListener);
        e5Var.a(a(eVar));
        this.a.q0().a(e5Var, bVar);
    }

    public PostbackServiceImpl(k kVar) {
        this.a = kVar;
    }

    private boolean a(e eVar) {
        Map mapI = eVar.i();
        if (mapI == null) {
            return false;
        }
        Object obj = mapI.get("event");
        if ("postinstall".equals(obj)) {
            obj = mapI.get("sub_event");
        }
        return EventServiceImpl.ALLOW_PRE_INIT_EVENT_TYPES.contains(obj);
    }
}
