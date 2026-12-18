package com.inmobi.media;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Pa implements c2 {
    public final /* synthetic */ Ya a;

    public final void a(String str, String str2, t6 t6Var) {
        wh.p.g(str, "url");
        wh.p.g(str2, "api");
        this.a.getLandingPageHandler().a(str, str2, t6Var);
    }

    public Pa(Ya ya) {
        this.a = ya;
    }

    public final void a(h6 h6Var, t6 t6Var, Integer num) {
        wh.p.g(h6Var, "landingPageFunnelState");
        o6 landingPageHandler = this.a.getLandingPageHandler();
        landingPageHandler.getClass();
        wh.p.g(h6Var, "funnelState");
        l6.a(h6Var, t6Var, num, new n6(landingPageHandler));
    }

    public final void b() throws JSONException {
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str, "onCCTScreenDisplayed");
        }
        this.a.getListener().e(this.a);
        Ya.a(this.a, null, null, null);
        Ya ya = this.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", "customTabOpen");
        ya.a(jSONObject);
    }

    public final void c() {
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str, "onCCTPageLoadedSuccessfully");
        }
        this.a.m();
    }

    public final void a() throws JSONException {
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str, "onCCTScreenDismissed");
        }
        this.a.w();
        Ya ya = this.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", "customTabClose");
        ya.a(jSONObject);
    }

    public final void a(int i, int i2, int i3, int i4, int i5) throws JSONException {
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str, "onCCTLayout");
        }
        Ya ya = this.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", "customTabLayout");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("left", y2.a(i));
        jSONObject2.put("top", y2.a(i2));
        jSONObject2.put("right", y2.a(i3));
        jSONObject2.put("bottom", y2.a(i4));
        jSONObject2.put("state", i5);
        ih.s sVar = ih.s.a;
        jSONObject.put("layout", jSONObject2);
        ya.a(jSONObject);
    }
}
