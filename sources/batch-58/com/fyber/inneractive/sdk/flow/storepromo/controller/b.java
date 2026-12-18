package com.fyber.inneractive.sdk.flow.storepromo.controller;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.endcard.j;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.response.e;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b implements com.fyber.inneractive.sdk.flow.storepromo.loader.a {
    public final InneractiveAdRequest a;
    public final e b;
    public c c;
    public com.fyber.inneractive.sdk.flow.storepromo.ui.c d;
    public com.fyber.inneractive.sdk.flow.storepromo.loader.b e;
    public com.fyber.inneractive.sdk.flow.storepromo.b f;
    public boolean g = false;
    public com.fyber.inneractive.sdk.flow.storepromo.controller.listener.a h;
    public j i;

    public final void a() {
        com.fyber.inneractive.sdk.flow.storepromo.ui.c cVar = this.d;
        if (cVar != null) {
            if (cVar.b != null && cVar.a != null) {
                cVar.d.setAnimationListener(cVar.i);
                cVar.a.setAnimation(cVar.d);
                cVar.a.setVisibility(8);
            }
            j jVar = this.i;
            if (jVar == null || jVar.b.a() == null || jVar.b.a().f().b() == null) {
                return;
            }
            IAlog.a("%sonStorePromoDismissed restoring endcard focus", new Object[]{IAlog.a(jVar)});
            jVar.b.a().f().b().requestFocus();
        }
    }

    public b(com.fyber.inneractive.sdk.flow.storepromo.model.c cVar, com.fyber.inneractive.sdk.flow.storepromo.b bVar, com.fyber.inneractive.sdk.flow.storepromo.loader.b bVar2, com.fyber.inneractive.sdk.flow.storepromo.controller.listener.a aVar, e eVar, InneractiveAdRequest inneractiveAdRequest) {
        this.h = aVar;
        this.c = new c(cVar, this, this);
        this.f = bVar;
        this.a = inneractiveAdRequest;
        this.b = eVar;
        this.e = bVar2;
    }

    public final void a(com.fyber.inneractive.sdk.flow.storepromo.controller.webview.a aVar, com.fyber.inneractive.sdk.flow.storepromo.model.c cVar) {
        this.d = new com.fyber.inneractive.sdk.flow.storepromo.ui.c(IAConfigManager.O.v.a(), aVar, this.f);
        u uVar = u.VAST_EVENT_SP_LOADED;
        InneractiveAdRequest inneractiveAdRequest = this.a;
        e eVar = this.b;
        String str = cVar.h;
        w wVar = new w(uVar, inneractiveAdRequest, eVar);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("templateURL", str);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"templateURL", str});
        }
        wVar.f.put(jSONObject);
        wVar.a(null);
        IAlog.a("StorePromoController: onContentLoadedSuccess", new Object[0]);
    }

    @Override // com.fyber.inneractive.sdk.flow.storepromo.controller.listener.a
    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, String str2) {
        this.g = true;
        a();
        com.fyber.inneractive.sdk.flow.storepromo.controller.listener.a aVar = this.h;
        if (aVar != null) {
            aVar.a(bVar, str, str2);
        }
    }
}
