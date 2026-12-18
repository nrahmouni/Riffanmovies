package com.ironsource;

import android.app.Activity;
import com.ironsource.sdk.IronSourceNetwork;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class th implements xh {
    public static final a j = new a(null);
    private final String a;
    private final zm b;
    private final lh c;
    private vh d;
    private String e;
    private String f;
    private Long g;
    private xh.a h;
    private yh i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final th a() {
            String string = UUID.randomUUID().toString();
            wh.p.f(string, "randomUUID().toString()");
            com.ironsource.sdk.controller.e controllerManager = IronSourceNetwork.getControllerManager();
            wh.p.f(controllerManager, "controllerManager");
            return new th(string, new ym(string, controllerManager, null, null, 12, null), new mh());
        }
    }

    public static final class b implements zm.a {
        public b() {
        }

        public void a() {
            xh.a aVarA = th.this.a();
            if (aVarA != null) {
                aVarA.onNativeAdShown();
            }
        }

        public void a(vh vhVar) {
            wh.p.g(vhVar, l5.q);
            th.this.d = vhVar;
            lh lhVar = th.this.c;
            ir.a aVar = ir.l;
            wh.p.f(aVar, "loadAdSuccess");
            HashMap<String, Object> mapA = th.this.c().a();
            wh.p.f(mapA, "baseEventParams().data");
            lhVar.a(aVar, mapA);
            xh.a aVarA = th.this.a();
            if (aVarA != null) {
                aVarA.onNativeAdLoadSuccess(vhVar);
            }
        }

        public void a(String str) {
            wh.p.g(str, com.ironsource.sdk.controller.f.b.f);
            kh khVarA = th.this.c().a("callfailreason", str);
            lh lhVar = th.this.c;
            ir.a aVar = ir.g;
            wh.p.f(aVar, "loadAdFailed");
            HashMap<String, Object> mapA = khVarA.a();
            wh.p.f(mapA, "eventParams.data");
            lhVar.a(aVar, mapA);
            xh.a aVarA = th.this.a();
            if (aVarA != null) {
                aVarA.onNativeAdLoadFailed(str);
            }
        }

        public void c() {
            xh.a aVarA = th.this.a();
            if (aVarA != null) {
                aVarA.onNativeAdClicked();
            }
        }
    }

    public static final class c implements yh.a {

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[yh.b.values().length];
                try {
                    iArr[yh.b.h.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        public c() {
        }

        public void a(yh.b bVar) throws JSONException {
            wh.p.g(bVar, "viewName");
            if (a.a[bVar.ordinal()] == 1) {
                th.this.b.b();
                return;
            }
            JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit().put("viewName", bVar.b());
            zm zmVar = th.this.b;
            wh.p.f(jSONObjectPut, "clickParams");
            zmVar.a(jSONObjectPut);
        }

        public void a(yv yvVar) {
            wh.p.g(yvVar, "viewVisibilityParams");
            th.this.b.a(yvVar);
        }
    }

    public th(String str, zm zmVar, lh lhVar) {
        wh.p.g(str, og.d);
        wh.p.g(zmVar, "controller");
        wh.p.g(lhVar, "eventTracker");
        this.a = str;
        this.b = zmVar;
        this.c = lhVar;
        zmVar.a(e());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ th(String str, zm zmVar, lh lhVar, int i, wh.i iVar) {
        if ((i & 1) != 0) {
            str = UUID.randomUUID().toString();
            wh.p.f(str, "randomUUID().toString()");
        }
        this(str, zmVar, lhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kh c() {
        kh khVarA = new kh().a("isbiddinginstance", this.f).a("demandsourcename", this.e).a("producttype", ih.e.NativeAd.toString()).a("custom_c", Long.valueOf(i()));
        wh.p.f(khVarA, "ISNEventParams()\n       …CUSTOM_C, loadDuration())");
        return khVarA;
    }

    public static final th d() {
        return j.a();
    }

    private final b e() {
        return new b();
    }

    private final c f() {
        return new c();
    }

    private final long i() {
        Long l = this.g;
        if (l == null) {
            return -1L;
        }
        return Calendar.getInstance().getTimeInMillis() - l.longValue();
    }

    public xh.a a() {
        return this.h;
    }

    public void a(Activity activity, JSONObject jSONObject) throws JSONException {
        wh.p.g(activity, "activity");
        wh.p.g(jSONObject, "loadParams");
        this.g = Long.valueOf(Calendar.getInstance().getTimeInMillis());
        this.e = jSONObject.optString("demandSourceName");
        this.f = jSONObject.optString("inAppBidding");
        lh lhVar = this.c;
        ir.a aVar = ir.f;
        wh.p.f(aVar, "loadAd");
        HashMap<String, Object> mapA = c().a();
        wh.p.f(mapA, "baseEventParams().data");
        lhVar.a(aVar, mapA);
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(jSONObject.toString());
        jSONObjectJsonObjectInit.put("loadStartTime", String.valueOf(this.g));
        this.b.a(activity, jSONObjectJsonObjectInit);
    }

    public void a(xh.a aVar) {
        this.h = aVar;
    }

    public void a(yh yhVar) {
        wh.p.g(yhVar, "viewHolder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, Object> mapA = c().a();
        wh.p.f(mapA, "baseEventParams().data");
        linkedHashMap.putAll(mapA);
        String string = yhVar.t().toString();
        wh.p.f(string, "viewHolder.viewsStatus().toString()");
        linkedHashMap.put("generalmessage", string);
        lh lhVar = this.c;
        ir.a aVar = ir.n;
        wh.p.f(aVar, "registerAd");
        lhVar.a(aVar, linkedHashMap);
        this.i = yhVar;
        yhVar.a(f());
        this.b.a(yhVar);
    }

    public vh b() {
        return this.d;
    }

    public void destroy() {
        yh yhVar = this.i;
        if (yhVar != null) {
            yhVar.a(null);
        }
        this.b.destroy();
    }

    public final String g() {
        return this.e;
    }

    public final String h() {
        return this.f;
    }
}
