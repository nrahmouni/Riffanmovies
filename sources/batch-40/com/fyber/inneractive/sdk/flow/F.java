package com.fyber.inneractive.sdk.flow;

import android.app.Application;
import android.os.Looper;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class F implements G, P {
    public final String a;
    public InneractiveAdSpot.RequestListener b;
    public InneractiveAdRequest c;
    public D d;
    public x e;
    public Q f;
    public final HashSet g;
    public C0037m h;
    public E i;
    public boolean j = true;
    public boolean k = false;
    public C0040p l;

    @Override // com.fyber.inneractive.sdk.flow.P
    public final void a(E e) {
        this.i = e;
        requestAd(null);
    }

    public final void setMediationName(InneractiveMediationName inneractiveMediationName) {
        InneractiveAdManager.setMediationName(inneractiveMediationName);
    }

    public final void addUnitController(InneractiveUnitController inneractiveUnitController) {
        if (inneractiveUnitController != null) {
            Q q = (Q) inneractiveUnitController;
            q.setAdSpot(this);
            if (this.g.size() > 0) {
                for (InneractiveUnitController inneractiveUnitController2 : new HashSet(this.g)) {
                    if (inneractiveUnitController2.getClass().equals(inneractiveUnitController.getClass())) {
                        removeUnitController(inneractiveUnitController2);
                    }
                }
            }
            this.g.add(q);
            if (this.e != null) {
                for (Q q2 : this.g) {
                    if (q2.supports(this)) {
                        this.f = q2;
                        return;
                    }
                }
            }
        }
    }

    public final void b() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ((InneractiveUnitController) it.next()).destroy();
        }
        this.g.clear();
        C0040p c0040p = this.l;
        if (c0040p != null) {
            c0040p.a(true);
            c0040p.b = null;
            this.l = null;
        }
        C0037m c0037m = this.h;
        if (c0037m != null) {
            C0036l c0036l = c0037m.g;
            if (c0036l != null) {
                IAConfigManager.removeListener(c0036l);
            }
            com.fyber.inneractive.sdk.network.m mVar = c0037m.d;
            if (mVar != null) {
                mVar.a();
                c0037m.d = null;
            }
            c0037m.a(true);
            c0037m.b = null;
            this.h = null;
        }
        this.b = null;
        a();
        InneractiveAdSpotManager.get().removeSpot(this);
    }

    public final x getAdContent() {
        return this.e;
    }

    public final InneractiveAdRequest getCurrentProcessedRequest() {
        return this.c;
    }

    public final String getLocalUniqueId() {
        return this.a;
    }

    public final InneractiveMediationName getMediationName() {
        return IAConfigManager.O.m;
    }

    public final String getMediationNameString() {
        return IAConfigManager.O.l;
    }

    public final String getMediationVersion() {
        return IAConfigManager.O.n;
    }

    public final String getRequestedSpotId() {
        InneractiveAdRequest inneractiveAdRequest = this.c;
        return inneractiveAdRequest != null ? inneractiveAdRequest.getSpotId() : "";
    }

    public final InneractiveUnitController getSelectedUnitController() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024 */
    public final boolean isReady() {
        boolean z;
        x xVar;
        x xVar2 = this.e;
        if (xVar2 == null) {
            return false;
        }
        if (xVar2.c() != null) {
            com.fyber.inneractive.sdk.response.e eVarC = this.e.c();
            eVarC.getClass();
            if (eVarC.a < System.currentTimeMillis()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z && (xVar = this.e) != null) {
            com.fyber.inneractive.sdk.response.e eVarC2 = xVar.c();
            if (!this.k && eVarC2 != null) {
                long minutes = TimeUnit.MILLISECONDS.toMinutes(System.currentTimeMillis() - eVarC2.c);
                long j = eVarC2.b;
                long j2 = minutes - j;
                IAlog.a("Firing Event 802 - AdExpired - time passed- " + j2 + ", sessionTimeOut - " + j, new Object[0]);
                com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.IA_AD_EXPIRED;
                InneractiveAdRequest inneractiveAdRequest = xVar.a;
                JSONArray jSONArrayB = xVar.c.b();
                com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVarC2);
                wVar.b = tVar;
                wVar.a = inneractiveAdRequest;
                wVar.d = jSONArrayB;
                JSONObject jSONObject = new JSONObject();
                Long lValueOf = Long.valueOf(j2);
                try {
                    jSONObject.put("time_passed", lValueOf);
                } catch (Exception unused) {
                    IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"time_passed", lValueOf});
                }
                Long lValueOf2 = Long.valueOf(j);
                try {
                    jSONObject.put("timeout", lValueOf2);
                } catch (Exception unused2) {
                    IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"timeout", lValueOf2});
                }
                wVar.f.put(jSONObject);
                wVar.a(null);
                this.k = true;
            }
        }
        return !z && this.e.f();
    }

    public final void removeUnitController(InneractiveUnitController inneractiveUnitController) {
        if (inneractiveUnitController != null) {
            Q q = this.f;
            if (q != null && q.equals(inneractiveUnitController)) {
                this.f.destroy();
                this.f = null;
            }
            this.g.remove(inneractiveUnitController);
        }
    }

    public final void setMediationName(String str) {
        InneractiveAdManager.setMediationName(str);
    }

    public F() {
        String string = UUID.randomUUID().toString();
        this.a = string;
        this.g = new HashSet();
        IAlog.a("%sInneractiveAdSpotImpl created with UID: %s", new Object[]{IAlog.a(this), string});
    }

    @Override // com.fyber.inneractive.sdk.flow.G
    public final void a() {
        x xVar;
        JSONArray jSONArrayB;
        com.fyber.inneractive.sdk.config.global.r rVar;
        x xVar2 = this.e;
        if (xVar2 != null) {
            if (xVar2.d() && (xVar = this.e) != null && !xVar.e) {
                String string = Arrays.toString(Thread.currentThread().getStackTrace());
                IAlog.a("Firing Event 803 - Stack trace - %s", new Object[]{string});
                com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.IA_AD_DESTROYED_WITHOUT_SHOW;
                x xVar3 = this.e;
                InneractiveAdRequest inneractiveAdRequest = xVar3.a;
                com.fyber.inneractive.sdk.response.e eVarC = xVar3.c();
                C0037m c0037m = this.h;
                C0040p c0040p = this.l;
                com.fyber.inneractive.sdk.config.global.r rVar2 = c0040p != null ? c0040p.c : null;
                if (c0037m != null && (rVar = c0037m.c) != null) {
                    jSONArrayB = rVar.b();
                } else {
                    jSONArrayB = rVar2 != null ? rVar2.b() : null;
                }
                com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVarC);
                wVar.b = tVar;
                wVar.a = inneractiveAdRequest;
                wVar.d = jSONArrayB;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("stack_trace", string);
                } catch (Exception unused) {
                    IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"stack_trace", string});
                }
                wVar.f.put(jSONObject);
                wVar.a(null);
            }
            this.e.a();
            this.e = null;
        }
        this.f = null;
    }

    public final void destroy() {
        IAlog.a("%sInneractiveAdSpotImpl spot destroy: %s", new Object[]{IAlog.a(this), this.a});
        if (Looper.myLooper() != null && Looper.getMainLooper() == Looper.myLooper()) {
            b();
        } else {
            com.fyber.inneractive.sdk.util.r.b.post(new C(this));
        }
    }

    public final void loadAd(String str) {
        IAlog.a("%s : InneractiveAdSpotImpl Start load ad process", new Object[]{IAlog.a(this)});
        if (IAConfigManager.d()) {
            IAlog.a("%sIAB TCF purpose 1 disabled, dropping request", new Object[]{IAlog.a(this)});
            InneractiveAdSpot.RequestListener requestListener = this.b;
            if (requestListener != null) {
                requestListener.onInneractiveFailedAdRequest(this, InneractiveErrorCode.IAB_TCF_PURPOSE_1_DISABLED);
                return;
            }
            return;
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            if (!InneractiveAdManager.wasInitialized()) {
                InneractiveAdSpot.RequestListener requestListener2 = this.b;
                if (requestListener2 != null) {
                    requestListener2.onInneractiveFailedAdRequest(this, InneractiveErrorCode.SDK_NOT_INITIALIZED);
                    return;
                }
                return;
            }
            com.fyber.inneractive.sdk.metrics.d.d.a(this.a).c();
            String str2 = this.a;
            this.l = new C0040p(str2);
            if (this.d == null) {
                this.d = new D(this);
            }
            com.fyber.inneractive.sdk.bidder.adm.y yVar = new com.fyber.inneractive.sdk.bidder.adm.y(str, str2);
            com.fyber.inneractive.sdk.config.global.r rVarA = com.fyber.inneractive.sdk.config.global.r.a();
            B b = new B(this, yVar, rVarA, str);
            IAlog.a("%s initOmidSdkIfNeeded", new Object[]{IAlog.a(this)});
            IAConfigManager iAConfigManager = IAConfigManager.O;
            com.fyber.inneractive.sdk.measurement.e eVar = iAConfigManager.K;
            if (eVar == null || !eVar.a) {
                Application application = com.fyber.inneractive.sdk.util.o.a;
                IAlog.c("initOmidSdk", new Object[0]);
                com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.config.A(iAConfigManager, application));
            }
            iAConfigManager.H.a();
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.bidder.adm.t(yVar, b, rVarA));
            return;
        }
        InneractiveAdSpot.RequestListener requestListener3 = this.b;
        if (requestListener3 != null) {
            requestListener3.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
        }
    }

    public final void requestAd(InneractiveAdRequest inneractiveAdRequest) {
        InneractiveAdRequest inneractiveAdRequest2;
        boolean z;
        if (IAConfigManager.d()) {
            IAlog.a("%sIAB TCF purpose 1 disabled, dropping request", new Object[]{IAlog.a(this)});
            InneractiveAdSpot.RequestListener requestListener = this.b;
            if (requestListener != null) {
                requestListener.onInneractiveFailedAdRequest(this, InneractiveErrorCode.IAB_TCF_PURPOSE_1_DISABLED);
                return;
            }
            return;
        }
        IAlog.a("%srequestAd called with request: %s", new Object[]{IAlog.a(this), inneractiveAdRequest});
        if (inneractiveAdRequest == null && this.c == null) {
            IAlog.b("%srequestAd called with a null request, but no previous request is available! Cannot continue", new Object[]{IAlog.a(this)});
            InneractiveAdSpot.RequestListener requestListener2 = this.b;
            if (requestListener2 != null) {
                requestListener2.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
                return;
            }
            return;
        }
        if (!InneractiveAdManager.wasInitialized()) {
            InneractiveAdSpot.RequestListener requestListener3 = this.b;
            if (requestListener3 != null) {
                requestListener3.onInneractiveFailedAdRequest(this, InneractiveErrorCode.SDK_NOT_INITIALIZED);
                return;
            }
            return;
        }
        if (inneractiveAdRequest != null) {
            inneractiveAdRequest2 = inneractiveAdRequest;
        } else {
            inneractiveAdRequest2 = this.c;
        }
        String str = this.a;
        inneractiveAdRequest2.b = str;
        com.fyber.inneractive.sdk.metrics.d.d.a(str).c();
        if (this.g.isEmpty()) {
            IAlog.b("%srequestAd called but no AdUnitControllers exist! Cannot continue", new Object[]{IAlog.a(this)});
            if (this.b != null) {
                if (inneractiveAdRequest == null) {
                    inneractiveAdRequest = this.c;
                }
                a(inneractiveAdRequest, null);
                this.b.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
                return;
            }
            return;
        }
        IAConfigManager.b();
        C0037m c0037m = this.h;
        if (c0037m != null) {
            if (inneractiveAdRequest == null && this.c != null) {
                z = false;
            } else {
                z = true;
            }
            C0036l c0036l = c0037m.g;
            if (c0036l != null) {
                IAConfigManager.removeListener(c0036l);
            }
            com.fyber.inneractive.sdk.network.m mVar = c0037m.d;
            if (mVar != null) {
                mVar.a();
                c0037m.d = null;
            }
            c0037m.a(z);
            c0037m.b = null;
        }
        if (inneractiveAdRequest != null) {
            InneractiveAdRequest inneractiveAdRequest3 = this.c;
            if (inneractiveAdRequest3 != null) {
                inneractiveAdRequest.setSelectedUnitConfig(inneractiveAdRequest3.getSelectedUnitConfig());
            }
            this.c = inneractiveAdRequest;
            x xVar = this.e;
            if (xVar != null) {
                xVar.a();
                this.j = true;
            }
            Iterator it = this.g.iterator();
            do {
                if (!it.hasNext()) {
                    this.c.a = false;
                    break;
                }
            } while (!(((Q) it.next()) instanceof InneractiveFullscreenUnitController));
        }
        this.h = new C0037m(this.a);
        if (this.d == null) {
            this.d = new D(this);
        }
        IAlog.a("%sFound ad source for request! %s", new Object[]{IAlog.a(this), this.h});
        IAlog.a("%s initOmidSdkIfNeeded", new Object[]{IAlog.a(this)});
        IAConfigManager iAConfigManager = IAConfigManager.O;
        com.fyber.inneractive.sdk.measurement.e eVar = iAConfigManager.K;
        if (eVar == null || !eVar.a) {
            Application application = com.fyber.inneractive.sdk.util.o.a;
            IAlog.c("initOmidSdk", new Object[0]);
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.config.A(iAConfigManager, application));
        }
        iAConfigManager.H.a();
        C0037m c0037m2 = this.h;
        if (c0037m2 != null) {
            InneractiveAdRequest inneractiveAdRequest4 = this.c;
            c0037m2.b = this.d;
            if (IAConfigManager.e()) {
                c0037m2.c(inneractiveAdRequest4);
                return;
            }
            C0036l c0036l2 = new C0036l(c0037m2, inneractiveAdRequest4);
            c0037m2.g = c0036l2;
            IAConfigManager.addListener(c0036l2);
            IAConfigManager.a();
        }
    }

    public final void setMediationVersion(String str) {
        InneractiveAdManager.setMediationVersion(str);
    }

    public final void setRequestListener(InneractiveAdSpot.RequestListener requestListener) {
        IAlog.a("%ssetRequestListener called with: %s", new Object[]{IAlog.a(this), requestListener});
        this.b = requestListener;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033 */
    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
        UnitDisplayType unitDisplayType;
        com.fyber.inneractive.sdk.response.e eVar2;
        if (inneractiveAdRequest == null || inneractiveAdRequest.getSelectedUnitConfig() == null) {
            unitDisplayType = null;
        } else if (((com.fyber.inneractive.sdk.config.S) inneractiveAdRequest.getSelectedUnitConfig()).c != null) {
            unitDisplayType = ((com.fyber.inneractive.sdk.config.S) inneractiveAdRequest.getSelectedUnitConfig()).c.b;
        } else if (((com.fyber.inneractive.sdk.config.S) inneractiveAdRequest.getSelectedUnitConfig()).f != null) {
            unitDisplayType = ((com.fyber.inneractive.sdk.config.S) inneractiveAdRequest.getSelectedUnitConfig()).f.j;
        } else {
            unitDisplayType = null;
        }
        x xVar = this.e;
        com.fyber.inneractive.sdk.response.e eVar3 = (xVar == null || (eVar2 = xVar.b) == null) ? eVar : eVar2;
        String str = this.a;
        if (unitDisplayType == null && eVar3 != null) {
            unitDisplayType = eVar3.p;
        }
        UnitDisplayType unitDisplayType2 = unitDisplayType;
        x xVar2 = this.e;
        new com.fyber.inneractive.sdk.metrics.c(eVar3, inneractiveAdRequest, str, unitDisplayType2, xVar2 != null ? xVar2.c.b() : null).a();
    }
}
