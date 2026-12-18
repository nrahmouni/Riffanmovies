package com.ironsource;

import android.app.Activity;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ym implements zm {
    private final String a;
    private final com.ironsource.sdk.controller.e b;
    private final mi c;
    private final z2 d;
    private final String e;
    private zm.a f;

    public static final class a {
        public static final a a = new a();
        public static final String b = "nativeAd.load";
        public static final String c = "nativeAd.loadReport";
        public static final String d = "nativeAd.register";
        public static final String e = "nativeAd.click";
        public static final String f = "nativeAd.privacyClick";
        public static final String g = "nativeAd.visibilityChanged";
        public static final String h = "nativeAd.destroy";

        private a() {
        }
    }

    public ym(String str, com.ironsource.sdk.controller.e eVar, mi miVar, z2 z2Var) {
        wh.p.g(str, "id");
        wh.p.g(eVar, "controllerManager");
        wh.p.g(miVar, "imageLoader");
        wh.p.g(z2Var, "adViewManagement");
        this.a = str;
        this.b = eVar;
        this.c = miVar;
        this.d = z2Var;
        this.e = ym.class.getSimpleName();
        eVar.a(str, c());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ym(String str, com.ironsource.sdk.controller.e eVar, mi miVar, z2 z2Var, int i, wh.i iVar) {
        miVar = (i & 4) != 0 ? new li(null, 1, null) : miVar;
        if ((i & 8) != 0) {
            z2Var = fh.a();
            wh.p.f(z2Var, "getInstance()");
        }
        this(str, eVar, miVar, z2Var);
    }

    private final void a(Activity activity, com.ironsource.sdk.controller.f.a aVar) {
        if (aVar.d() == null) {
            zm.a aVarA = a();
            if (aVarA != null) {
                aVarA.a("failed to load native ad: missing params");
                return;
            }
            return;
        }
        if (aVar.d().optBoolean("success", false)) {
            vh.b bVarA = new vh.a(this.c, this.d).a(activity, aVar.d());
            a(bVarA, bVarA.a().h());
            return;
        }
        String strOptString = aVar.d().optString("reason", "failed to load native ad: unexpected error");
        zm.a aVarA2 = a();
        if (aVarA2 != null) {
            wh.p.f(strOptString, "reason");
            aVarA2.a(strOptString);
        }
    }

    private final void a(com.ironsource.sdk.controller.f.a aVar) {
        if (aVar.d() == null) {
            Logger.i(this.e, "failed to handle click on native ad: missing params");
            return;
        }
        if (aVar.d().optBoolean("success", false)) {
            zm.a aVarA = a();
            if (aVarA != null) {
                aVarA.c();
                return;
            }
            return;
        }
        String strOptString = aVar.d().optString("reason", "unexpected error");
        Logger.i(this.e, "failed to handle click on native ad: " + strOptString);
    }

    private final void a(sm smVar) {
        if (smVar.f() == null) {
            Logger.i(this.e, "failed to handle click on native ad: missing params");
            return;
        }
        if (smVar.f().optBoolean("success", false)) {
            zm.a aVarA = a();
            if (aVarA != null) {
                aVarA.c();
                return;
            }
            return;
        }
        String strOptString = smVar.f().optString("reason", "unexpected error");
        Logger.i(this.e, "failed to handle click on native ad: " + strOptString);
    }

    private final void a(vh.b bVar, vh vhVar) {
        this.b.a(new com.ironsource.sdk.controller.f.c(this.a, "nativeAd.loadReport." + this.a, bVar.b()), new y20(this, vhVar));
    }

    private final void a(vh vhVar, com.ironsource.sdk.controller.f.a aVar) {
        if (aVar.d() == null) {
            zm.a aVarA = a();
            if (aVarA != null) {
                aVarA.a("failed to load native ad: missing report params");
                return;
            }
            return;
        }
        if (aVar.d().optBoolean("success", false)) {
            zm.a aVarA2 = a();
            if (aVarA2 != null) {
                aVarA2.a(vhVar);
                return;
            }
            return;
        }
        String strOptString = aVar.d().optString("reason", "failed to load native ad: unexpected error");
        zm.a aVarA3 = a();
        if (aVarA3 != null) {
            wh.p.f(strOptString, "reason");
            aVarA3.a(strOptString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ym ymVar, Activity activity, com.ironsource.sdk.controller.f.a aVar) {
        wh.p.g(ymVar, "this$0");
        wh.p.g(activity, "$activity");
        wh.p.g(aVar, "it");
        ymVar.a(activity, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ym ymVar, com.ironsource.sdk.controller.f.a aVar) {
        wh.p.g(ymVar, "this$0");
        wh.p.g(aVar, "it");
        ymVar.a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ym ymVar, sm smVar) {
        wh.p.g(ymVar, "this$0");
        wh.p.g(smVar, "msg");
        if (wh.p.b(smVar.e(), a.e)) {
            ymVar.a(smVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ym ymVar, vh vhVar, com.ironsource.sdk.controller.f.a aVar) {
        wh.p.g(ymVar, "this$0");
        wh.p.g(vhVar, "$adData");
        wh.p.g(aVar, "it");
        ymVar.a(vhVar, aVar);
    }

    private final void b(com.ironsource.sdk.controller.f.a aVar) {
        if (aVar.d() == null) {
            Logger.i(this.e, "failed to handle show on native ad: missing params");
            return;
        }
        if (aVar.d().optBoolean("success", false)) {
            zm.a aVarA = a();
            if (aVarA != null) {
                aVarA.a();
                return;
            }
            return;
        }
        String strOptString = aVar.d().optString("reason", "unexpected error");
        Logger.i(this.e, "failed to handle show on native ad: " + strOptString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(ym ymVar, com.ironsource.sdk.controller.f.a aVar) {
        wh.p.g(ymVar, "this$0");
        wh.p.g(aVar, "it");
        ymVar.b(aVar);
    }

    private final com.ironsource.sdk.controller.l.b c() {
        return new b30(this);
    }

    private final JSONObject d() throws JSONException {
        JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit().put("command", a.e).put("sdkCallback", "onReceivedMessage");
        wh.p.f(jSONObjectPut, "JSONObject()\n        .pu…hods.ON_RECEIVED_MESSAGE)");
        return jSONObjectPut;
    }

    public zm.a a() {
        return this.f;
    }

    public void a(Activity activity, JSONObject jSONObject) {
        wh.p.g(activity, "activity");
        wh.p.g(jSONObject, "loadParams");
        this.b.a(activity);
        this.b.a(new com.ironsource.sdk.controller.f.c(this.a, a.b, jSONObject), new a30(this, activity));
    }

    public void a(yh yhVar) throws JSONException {
        wh.p.g(yhVar, "viewHolder");
        JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit().put("assetViews", yhVar.t()).put("adViewClickCommand", d());
        String str = this.a;
        wh.p.f(jSONObjectPut, "params");
        this.b.a(new com.ironsource.sdk.controller.f.c(str, a.d, jSONObjectPut), null);
    }

    public void a(yv yvVar) {
        wh.p.g(yvVar, "viewVisibilityParams");
        this.b.a(new com.ironsource.sdk.controller.f.c(this.a, a.g, yvVar.g()), new com.ironsource.sdk.controller.l.a() { // from class: com.ironsource.x20
            public final void a(com.ironsource.sdk.controller.f.a aVar) {
                ym.b(this.a, aVar);
            }
        });
    }

    public void a(zm.a aVar) {
        this.f = aVar;
    }

    public void a(JSONObject jSONObject) {
        wh.p.g(jSONObject, "clickParams");
        this.b.a(new com.ironsource.sdk.controller.f.c(this.a, a.e, jSONObject), new z20(this));
    }

    public void b() {
        this.b.a(new com.ironsource.sdk.controller.f.c(this.a, a.f, IronSourceVideoBridge.jsonObjectInit()), null);
    }

    public void destroy() {
        this.b.a(new com.ironsource.sdk.controller.f.c(this.a, a.h, IronSourceVideoBridge.jsonObjectInit()), null);
    }
}
