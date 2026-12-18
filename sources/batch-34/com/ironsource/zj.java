package com.ironsource;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zj implements kr, u9, t9, r9, s9, ek, so {
    private static final String m = "IronSourceAdsPublisherAgent";
    private static zj n;
    private com.ironsource.sdk.controller.e a;
    private String b;
    private String c;
    private ta d;
    private tn e;
    private d9 g;
    private boolean f = false;
    private FeaturesManager h = FeaturesManager.getInstance();
    private fi.a i = qm.M().g();
    private o0.a j = qm.M().E();
    private o0 k = qm.S().F();
    private gh l = qm.S().z();

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ sa c;

        public a(String str, String str2, sa saVar) {
            this.a = str;
            this.b = str2;
            this.c = saVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            zj.this.a.a(this.a, this.b, this.c, zj.this);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ JSONObject a;

        public b(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            zj.this.a.a(this.a, zj.this);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ sa c;

        public c(String str, String str2, sa saVar) {
            this.a = str;
            this.b = str2;
            this.c = saVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            zj.this.a.a(this.a, this.b, this.c, zj.this);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            zj.this.a.a(this.a, zj.this);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ JSONObject a;

        public e(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            zj.this.a.a(this.a, zj.this);
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ vj a;
        public final /* synthetic */ Map b;

        public f(vj vjVar, Map map) {
            this.a = vjVar;
            this.b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            ih.e eVar = this.a.i() ? ih.e.a : ih.e.b;
            sa saVarA = zj.this.d.a(eVar, this.a);
            kh khVar = new kh();
            khVar.a(zb.x, Boolean.valueOf(this.a.j())).a(zb.G, Boolean.valueOf(this.a.m())).a(zb.v, this.a.g()).a(zb.w, fk.a(this.a)).a(zb.I, Long.valueOf(l0.a.b(this.a.e())));
            ph.a(ir.h, khVar.a());
            if (eVar == ih.e.a) {
                zj.this.a.a(zj.this.b, zj.this.c, saVarA, zj.this);
                zj.this.a.a(saVarA, this.b, zj.this);
            } else {
                zj.this.a.a(zj.this.b, zj.this.c, saVarA, zj.this);
                zj.this.a.b(saVarA, this.b, zj.this);
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ sa a;
        public final /* synthetic */ Map b;

        public g(sa saVar, Map map) {
            this.a = saVar;
            this.b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            zj.this.a.a(this.a, this.b, zj.this);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ vj a;

        public h(vj vjVar) {
            this.a = vjVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ih.e eVar = this.a.i() ? ih.e.a : ih.e.b;
            sa saVarA = zj.this.d.a(eVar, this.a);
            kh khVar = new kh();
            khVar.a(zb.x, Boolean.valueOf(this.a.j())).a(zb.v, this.a.g()).a(zb.w, fk.a(this.a)).a("isMultipleAdObjects", Boolean.valueOf(this.a.l()));
            ph.a(ir.m, khVar.a());
            if (eVar == ih.e.a) {
                zj.this.a.a(saVarA);
            } else {
                saVarA.a(false);
                zj.this.a.b(saVarA);
            }
        }
    }

    private zj(Context context, int i) {
        c(context);
    }

    public zj(String str, String str2, Context context) {
        this.b = str;
        this.c = str2;
        c(context);
    }

    public static ek a(Context context, String str, String str2) {
        return a(str, str2, context);
    }

    public static synchronized ek a(String str, String str2, Context context) {
        if (n == null) {
            ph.a(ir.a);
            n = new zj(str, str2, context);
        }
        return n;
    }

    private no a(sa saVar) {
        if (saVar == null) {
            return null;
        }
        return (no) saVar.i();
    }

    public static synchronized zj a(Context context, int i) throws Exception {
        Logger.i(m, "getInstance()");
        if (n == null) {
            n = new zj(context, i);
        }
        return n;
    }

    private Map<String, String> a(Map<String, String> map) {
        map.put(a9.h.m0, SDKUtils.decodeString(map.get(a9.h.m0)));
        return map;
    }

    private po b(sa saVar) {
        if (saVar == null) {
            return null;
        }
        return (po) saVar.i();
    }

    public static synchronized zj b(Context context) throws Exception {
        return a(context, 0);
    }

    private void b(vj vjVar, Map<String, String> map) {
        Logger.d(m, "loadOnNewInstance " + vjVar.e());
        this.a.a(new f(vjVar, map));
    }

    private uo c(sa saVar) {
        if (saVar == null) {
            return null;
        }
        return (uo) saVar.i();
    }

    private void c(Context context) {
        try {
            SDKUtils.getNetworkConfiguration();
            lk.a(context);
            IronSourceStorageUtils.initializeCacheDirectory(context, new wt(SDKUtils.getNetworkConfiguration().optJSONObject(a9.a.k)));
            lk.e().d(SDKUtils.getSDKVersion());
            this.d = new ta();
            d9 d9Var = new d9();
            this.g = d9Var;
            if (context instanceof Activity) {
                d9Var.a((Activity) context);
            }
            int debugMode = this.h.getDebugMode();
            this.e = new tn();
            this.a = new com.ironsource.sdk.controller.e(context, this.g, this.d, lg.a, debugMode, this.h.getDataManagerConfig(), this.b, this.c, this.e);
            Logger.enableLogging(debugMode);
            Logger.i(m, "C'tor");
            a(context);
            this.e.d();
            this.e.e();
            this.e.a(context);
            this.e.b();
            this.e.a();
            this.e.b(context);
            this.e.c();
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    private void c(vj vjVar, Map<String, String> map) {
        try {
            map = a(map);
        } catch (Exception e2) {
            n9.d().a(e2);
            kh khVarA = new kh().a(zb.A, e2.getMessage()).a(zb.x, Boolean.valueOf(vjVar.j())).a(zb.G, Boolean.valueOf(vjVar.m())).a(zb.v, vjVar.g()).a(zb.w, fk.a(vjVar)).a(zb.I, Long.valueOf(l0.a.b(vjVar.e())));
            l0.a.a(vjVar.e());
            ph.a(ir.k, khVarA.a());
            IronLog.INTERNAL.error(e2.toString());
            Logger.d(m, "loadInAppBiddingAd failed decoding  ADM " + e2.getMessage());
        }
        b(vjVar, map);
    }

    private sa d(ih.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.d.a(eVar, str);
    }

    public com.ironsource.sdk.controller.e a() {
        return this.a;
    }

    public void a(Activity activity) {
        try {
            Logger.i(m, "release()");
            wa.g();
            this.g.b();
            this.a.a(activity);
            this.a.destroy();
            this.a = null;
        } catch (Exception e2) {
            n9.d().a(e2);
        }
        n = null;
    }

    public void a(Activity activity, vj vjVar, Map<String, String> map) {
        this.g.a(activity);
        Logger.i(m, "showAd " + vjVar.e());
        sa saVarA = this.d.a(ih.e.b, vjVar.e());
        if (saVarA == null) {
            return;
        }
        this.a.a(new g(saVarA, map));
    }

    public void a(Context context) {
        this.f = false;
        Boolean boolC = this.l.c(a9.a.g);
        if (boolC == null) {
            boolC = Boolean.FALSE;
        }
        boolean zBooleanValue = boolC.booleanValue();
        this.f = zBooleanValue;
        if (zBooleanValue) {
            try {
                ((Application) context).registerActivityLifecycleCallbacks(new i(this));
            } catch (Throwable th) {
                n9.d().a(th);
                kh khVar = new kh();
                khVar.a(zb.y, th.getMessage());
                ph.a(ir.u, khVar.a());
            }
        }
    }

    public void a(ih.e eVar, String str) {
        po poVarB;
        sa saVarD = d(eVar, str);
        if (saVarD != null) {
            if (eVar == ih.e.c) {
                uo uoVarC = c(saVarD);
                if (uoVarC != null) {
                    uoVarC.c();
                    return;
                }
                return;
            }
            if (eVar != ih.e.b || (poVarB = b(saVarD)) == null) {
                return;
            }
            poVarB.onInterstitialClose();
        }
    }

    public void a(ih.e eVar, String str, x2 x2Var) {
        no noVarA;
        sa saVarD = d(eVar, str);
        if (saVarD != null) {
            saVarD.b(2);
            if (eVar == ih.e.c) {
                uo uoVarC = c(saVarD);
                if (uoVarC != null) {
                    uoVarC.a(x2Var);
                    return;
                }
                return;
            }
            if (eVar == ih.e.b) {
                po poVarB = b(saVarD);
                if (poVarB != null) {
                    poVarB.onInterstitialInitSuccess();
                    return;
                }
                return;
            }
            if (eVar != ih.e.a || (noVarA = a(saVarD)) == null) {
                return;
            }
            noVarA.onBannerInitSuccess();
        }
    }

    public void a(ih.e eVar, String str, String str2) {
        no noVarA;
        sa saVarD = d(eVar, str);
        kh khVarA = new kh().a(zb.v, str).a(zb.w, eVar).a(zb.A, str2);
        if (saVarD != null) {
            l0 l0Var = l0.a;
            khVarA.a(zb.I, Long.valueOf(l0Var.b(saVarD.h())));
            khVarA.a(zb.x, Boolean.valueOf(qh.a(saVarD)));
            l0Var.a(saVarD.h());
            saVarD.b(3);
            if (eVar == ih.e.c) {
                uo uoVarC = c(saVarD);
                if (uoVarC != null) {
                    uoVarC.b(str2);
                }
            } else if (eVar == ih.e.b) {
                po poVarB = b(saVarD);
                if (poVarB != null) {
                    poVarB.onInterstitialInitFailed(str2);
                }
            } else if (eVar == ih.e.a && (noVarA = a(saVarD)) != null) {
                noVarA.onBannerLoadFail(str2);
            }
        }
        ph.a(ir.i, khVarA.a());
    }

    public void a(ih.e eVar, String str, String str2, JSONObject jSONObject) {
        no noVarA;
        sa saVarD = d(eVar, str);
        if (saVarD == null || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            Logger.i(m, "Received Event Notification: " + str2 + " for demand source: " + saVarD.f());
            if (eVar == ih.e.b) {
                po poVarB = b(saVarD);
                if (poVarB != null) {
                    jSONObject.put("demandSourceName", str);
                    poVarB.onInterstitialEventNotificationReceived(str2, jSONObject);
                }
            } else if (eVar == ih.e.c) {
                uo uoVarC = c(saVarD);
                if (uoVarC != null) {
                    jSONObject.put("demandSourceName", str);
                    uoVarC.a(str2, jSONObject);
                }
            } else if (eVar == ih.e.a && (noVarA = a(saVarD)) != null) {
                jSONObject.put("demandSourceName", str);
                if (str2.equalsIgnoreCase("impressions")) {
                    noVarA.onBannerShowSuccess();
                }
            }
        } catch (JSONException e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public void a(vj vjVar, Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put(a9.h.y0, String.valueOf(jCurrentTimeMillis));
        l0.a.a(vjVar.e(), jCurrentTimeMillis);
        kh khVar = new kh();
        khVar.a(zb.x, Boolean.valueOf(vjVar.j())).a(zb.G, Boolean.valueOf(vjVar.m())).a(zb.v, vjVar.g()).a(zb.w, fk.a(vjVar)).a(zb.I, Long.valueOf(jCurrentTimeMillis));
        ph.a(ir.f, khVar.a());
        Logger.d(m, "loadAd " + vjVar.e());
        n0 n0Var = new n0(vjVar);
        this.j.a(n0Var);
        this.j.a(new JSONObject(map), l1.a, n0Var.c());
        if (c(vjVar)) {
            this.i.a(new ct(n0Var));
        }
        if (vjVar.k()) {
            c(vjVar, map);
        } else {
            b(vjVar, map);
        }
    }

    public void a(String str, int i) {
        uo uoVarC;
        sa saVarD = d(ih.e.c, str);
        if (saVarD == null || (uoVarC = c(saVarD)) == null) {
            return;
        }
        uoVarC.a(i);
    }

    public void a(String str, zg zgVar) {
        no noVarA;
        sa saVarD = d(ih.e.a, str);
        if (saVarD == null || (noVarA = a(saVarD)) == null) {
            return;
        }
        noVarA.onBannerLoadSuccess(saVarD.c(), zgVar);
    }

    public void a(String str, String str2) {
        no noVarA;
        sa saVarD = d(ih.e.a, str);
        if (saVarD == null || (noVarA = a(saVarD)) == null) {
            return;
        }
        noVarA.onBannerLoadFail(str2);
    }

    public void a(String str, String str2, int i) {
        ih.e productType;
        sa saVarA;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (productType = SDKUtils.getProductType(str)) == null || (saVarA = this.d.a(productType, str2)) == null) {
            return;
        }
        saVarA.c(i);
    }

    public void a(String str, String str2, String str3, Map<String, String> map, po poVar) {
        this.b = str;
        this.c = str2;
        this.a.a(new c(str, str2, this.d.a(ih.e.b, str3, map, poVar)));
    }

    public void a(String str, String str2, String str3, Map<String, String> map, uo uoVar) {
        this.b = str;
        this.c = str2;
        this.a.a(new a(str, str2, this.d.a(ih.e.c, str3, map, uoVar)));
    }

    public void a(String str, JSONObject jSONObject) {
        ih.e eVar = ih.e.b;
        sa saVarD = d(eVar, str);
        kh khVarA = new kh().a(zb.v, str);
        if (saVarD != null) {
            vj vjVarC = saVarD.c();
            this.j.a(jSONObject, l1.b, vjVarC.e());
            if (c(vjVarC)) {
                this.i.a(new dt(this.k.a(vjVarC.e())));
            }
            kh khVarA2 = khVarA.a(zb.w, qh.a(saVarD, eVar)).a(zb.x, Boolean.valueOf(qh.a(saVarD)));
            l0 l0Var = l0.a;
            khVarA2.a(zb.I, Long.valueOf(l0Var.b(saVarD.h())));
            l0Var.a(saVarD.h());
            po poVarB = b(saVarD);
            if (poVarB != null) {
                poVarB.onInterstitialLoadSuccess(saVarD.c());
            }
        }
        ph.a(ir.l, khVarA.a());
    }

    public void a(JSONObject jSONObject) {
        this.a.a(new b(jSONObject));
    }

    public boolean a(vj vjVar) {
        Logger.d(m, "isAdAvailable " + vjVar.e());
        sa saVarA = this.d.a(ih.e.b, vjVar.e());
        if (saVarA == null) {
            return false;
        }
        return saVarA.d();
    }

    public boolean a(String str) {
        return this.a.a(str);
    }

    public void b(Activity activity) {
        try {
            this.a.d();
            this.a.a(activity);
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public void b(Activity activity, vj vjVar, Map<String, String> map) {
        if (qm.S().d().f()) {
            this.g.a(activity);
        }
        a(vjVar, map);
    }

    public void b(ih.e eVar, String str) {
        uo uoVarC;
        sa saVarD = d(eVar, str);
        if (saVarD != null) {
            if (eVar == ih.e.b) {
                po poVarB = b(saVarD);
                if (poVarB != null) {
                    poVarB.onInterstitialOpen();
                    return;
                }
                return;
            }
            if (eVar != ih.e.c || (uoVarC = c(saVarD)) == null) {
                return;
            }
            uoVarC.a();
        }
    }

    public void b(vj vjVar) {
        Logger.d(m, "destroyInstance " + vjVar.e());
        if (c(vjVar)) {
            this.j.a(l1.e, vjVar.e());
            this.i.a(new bt(this.k.a(vjVar.e())));
        }
        this.a.a(new h(vjVar));
    }

    public void b(String str) {
        sa saVarD = d(ih.e.b, str);
        if (saVarD != null) {
            vj vjVarC = saVarD.c();
            this.j.a(l1.c, vjVarC.e());
            if (c(vjVarC)) {
                this.i.a(new ft(this.k.a(vjVarC.e())));
            }
            po poVarB = b(saVarD);
            if (poVarB != null) {
                poVarB.onInterstitialShowSuccess();
            }
        }
    }

    public void b(String str, String str2) {
        sa saVarD = d(ih.e.b, str);
        if (saVarD != null) {
            vj vjVarC = saVarD.c();
            this.j.a(l1.d, vjVarC.e());
            if (c(vjVarC)) {
                this.i.a(new et(this.k.a(vjVarC.e())));
            }
            po poVarB = b(saVarD);
            if (poVarB != null) {
                poVarB.onInterstitialShowFailed(str2);
            }
        }
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("demandSourceName");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        this.a.a(new d(strOptString));
    }

    public void c(Activity activity) {
        this.g.a(activity);
        this.a.f();
        this.a.b(activity);
    }

    public void c(ih.e eVar, String str) {
        no noVarA;
        sa saVarD = d(eVar, str);
        if (saVarD != null) {
            if (eVar == ih.e.c) {
                uo uoVarC = c(saVarD);
                if (uoVarC != null) {
                    uoVarC.d();
                    return;
                }
                return;
            }
            if (eVar == ih.e.b) {
                po poVarB = b(saVarD);
                if (poVarB != null) {
                    poVarB.onInterstitialClick();
                    return;
                }
                return;
            }
            if (eVar != ih.e.a || (noVarA = a(saVarD)) == null) {
                return;
            }
            noVarA.onBannerClick();
        }
    }

    public void c(String str) {
        uo uoVarC;
        sa saVarD = d(ih.e.c, str);
        if (saVarD == null || (uoVarC = c(saVarD)) == null) {
            return;
        }
        uoVarC.b();
    }

    public void c(String str, String str2) {
        ih.e eVar = ih.e.b;
        sa saVarD = d(eVar, str);
        kh khVar = new kh();
        khVar.a(zb.A, str2).a(zb.v, str);
        if (saVarD != null) {
            kh khVarA = khVar.a(zb.w, qh.a(saVarD, eVar)).a(zb.y, saVarD.e() == 2 ? zb.E : zb.F).a(zb.x, Boolean.valueOf(qh.a(saVarD)));
            l0 l0Var = l0.a;
            khVarA.a(zb.I, Long.valueOf(l0Var.b(saVarD.h())));
            l0Var.a(saVarD.h());
            po poVarB = b(saVarD);
            if (poVarB != null) {
                poVarB.onInterstitialLoadFailed(str2);
            }
        }
        ph.a(ir.g, khVar.a());
    }

    public void c(JSONObject jSONObject) {
        this.a.a(new e(jSONObject));
    }

    public boolean c(vj vjVar) {
        return vjVar.l() && !vjVar.i() && a(vjVar);
    }

    public void d(String str, String str2) {
        uo uoVarC;
        sa saVarD = d(ih.e.c, str);
        if (saVarD == null || (uoVarC = c(saVarD)) == null) {
            return;
        }
        uoVarC.a(str2);
    }

    public void onInterstitialAdRewarded(String str, int i) {
        sa saVarD = d(ih.e.b, str);
        po poVarB = b(saVarD);
        if (saVarD == null || poVarB == null) {
            return;
        }
        poVarB.onInterstitialAdRewarded(str, i);
    }

    public void onPause(Activity activity) {
        if (this.f) {
            return;
        }
        b(activity);
    }

    public void onResume(Activity activity) {
        if (this.f) {
            return;
        }
        c(activity);
    }
}
