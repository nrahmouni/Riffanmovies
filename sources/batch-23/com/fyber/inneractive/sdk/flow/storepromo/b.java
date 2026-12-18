package com.fyber.inneractive.sdk.flow.storepromo;

import android.text.TextUtils;
import android.view.View;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.storepromo.loader.f;
import com.fyber.inneractive.sdk.flow.storepromo.loader.g;
import com.fyber.inneractive.sdk.flow.storepromo.ui.c;
import com.fyber.inneractive.sdk.model.vast.v;
import com.fyber.inneractive.sdk.network.EnumC0028t;
import com.fyber.inneractive.sdk.response.e;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.util.o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b implements com.fyber.inneractive.sdk.flow.storepromo.loader.b, com.fyber.inneractive.sdk.flow.storepromo.controller.listener.a {
    public static final Object k = new Object();
    public final g a;
    public final e b;
    public final InneractiveAdRequest c;
    public com.fyber.inneractive.sdk.flow.storepromo.controller.b d;
    public com.fyber.inneractive.sdk.flow.storepromo.loader.b e;
    public final String f;
    public int g = 0;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public boolean i = false;
    public a j = new a();

    public final void a() {
        com.fyber.inneractive.sdk.flow.storepromo.controller.b bVar = this.d;
        if (bVar != null) {
            c cVar = bVar.d;
            if (cVar != null) {
                if (cVar.b != null && cVar.a != null) {
                    cVar.d.setAnimationListener(cVar.i);
                    cVar.a.setAnimation(cVar.d);
                    cVar.a.setVisibility(8);
                }
                if (cVar.b != null) {
                    cVar.a = null;
                    cVar.b = null;
                }
                com.fyber.inneractive.sdk.flow.storepromo.ui.b bVar2 = cVar.e;
                if (bVar2 != null) {
                    try {
                        o.a.unregisterReceiver(bVar2);
                    } catch (Exception unused) {
                    }
                    cVar.e = null;
                }
                cVar.f = null;
                bVar.d = null;
            }
            com.fyber.inneractive.sdk.flow.storepromo.controller.c cVar2 = bVar.c;
            if (cVar2 != null) {
                f fVar = cVar2.d;
                if (fVar != null) {
                    com.fyber.inneractive.sdk.flow.storepromo.controller.webview.a aVar = fVar.a;
                    if (aVar != null) {
                        aVar.destroy();
                        fVar.a = null;
                    }
                    fVar.e = null;
                    fVar.d = null;
                    fVar.c = null;
                    fVar.f = null;
                    fVar.b = null;
                }
                com.fyber.inneractive.sdk.flow.storepromo.controller.webview.a aVar2 = cVar2.b;
                if (aVar2 != null) {
                    aVar2.destroy();
                    cVar2.b = null;
                }
                cVar2.f = null;
                cVar2.g = null;
                cVar2.c = null;
                cVar2.d = null;
                bVar.c = null;
            }
            bVar.i = null;
            bVar.e = null;
            bVar.f = null;
            bVar.h = null;
            this.d = null;
        }
    }

    public b(v vVar, e eVar, InneractiveAdRequest inneractiveAdRequest) {
        this.a = new g(vVar, this);
        this.f = vVar.c;
        this.b = eVar;
        this.c = inneractiveAdRequest;
    }

    public final void a(g0 g0Var) {
        c cVar;
        View view;
        this.i = true;
        com.fyber.inneractive.sdk.flow.storepromo.loader.b bVar = this.e;
        if (bVar != null) {
            bVar.a(g0Var);
        }
        com.fyber.inneractive.sdk.flow.storepromo.controller.b bVar2 = this.d;
        com.fyber.inneractive.sdk.flow.storepromo.observer.b bVar3 = new com.fyber.inneractive.sdk.flow.storepromo.observer.b((bVar2 == null || (cVar = bVar2.d) == null || cVar.b == null || (view = cVar.a) == null || view.getParent() == null || cVar.b.getVisibility() != 0) ? false : true, this.i);
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((com.fyber.inneractive.sdk.flow.storepromo.observer.a) it.next()).a(bVar3);
        }
    }

    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, String str2) {
        a(bVar.name(), str, str2);
    }

    public final void a(String str, String str2, String str3) {
        IAlog.b("StorePromoManager: reportStorePromoError: %s, msg: %s", new Object[]{str, str2});
        if (this.j != null) {
            InneractiveAdRequest inneractiveAdRequest = this.c;
            e eVar = this.b;
            HashMap map = new HashMap(1);
            if (!TextUtils.isEmpty(str2)) {
                map.put("error", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                map.put("failedURL", str3);
            }
            com.fyber.inneractive.sdk.network.events.a.a(EnumC0028t.ERROR_STORE_PROMO_FAILURE, str, (String) null, inneractiveAdRequest, eVar, map, (Boolean) null);
            this.j = null;
        }
    }
}
