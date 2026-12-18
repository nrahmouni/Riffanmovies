package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.ih;
import com.ironsource.lg;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.n9;
import com.ironsource.s9;
import com.ironsource.sa;
import com.ironsource.t9;
import com.ironsource.u9;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class n implements l {
    private final lg a;
    private final String b;

    public class a implements Runnable {
        public final /* synthetic */ l.a a;
        public final /* synthetic */ com.ironsource.sdk.controller.f.c b;

        public a(l.a aVar, com.ironsource.sdk.controller.f.c cVar) {
            this.a = aVar;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.a == null) {
                    return;
                }
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
                jSONObjectJsonObjectInit.put(com.ironsource.sdk.controller.f.b.e, false);
                jSONObjectJsonObjectInit.put(com.ironsource.sdk.controller.f.b.f, n.this.b);
                this.a.a(new com.ironsource.sdk.controller.f.a(this.b.f(), jSONObjectJsonObjectInit));
            } catch (JSONException e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ u9 a;
        public final /* synthetic */ sa b;

        public b(u9 u9Var, sa saVar) {
            this.a = u9Var;
            this.b = saVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(ih.e.RewardedVideo, this.b.h(), n.this.b);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ u9 a;
        public final /* synthetic */ JSONObject b;

        public c(u9 u9Var, JSONObject jSONObject) {
            this.a = u9Var;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.d(this.b.optString("demandSourceName"), n.this.b);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ t9 a;
        public final /* synthetic */ sa b;

        public d(t9 t9Var, sa saVar) {
            this.a = t9Var;
            this.b = saVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(ih.e.Interstitial, this.b.h(), n.this.b);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ t9 a;
        public final /* synthetic */ String b;

        public e(t9 t9Var, String str) {
            this.a = t9Var;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c(this.b, n.this.b);
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ t9 a;
        public final /* synthetic */ sa b;

        public f(t9 t9Var, sa saVar) {
            this.a = t9Var;
            this.b = saVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c(this.b.h(), n.this.b);
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ t9 a;
        public final /* synthetic */ JSONObject b;

        public g(t9 t9Var, JSONObject jSONObject) {
            this.a = t9Var;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b.optString("demandSourceName"), n.this.b);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ t9 a;
        public final /* synthetic */ sa b;

        public h(t9 t9Var, sa saVar) {
            this.a = t9Var;
            this.b = saVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b.h(), n.this.b);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ s9 a;
        public final /* synthetic */ Map b;

        public i(s9 s9Var, Map map) {
            this.a = s9Var;
            this.b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a((String) this.b.get("demandSourceName"), n.this.b);
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ s9 a;
        public final /* synthetic */ JSONObject b;

        public j(s9 s9Var, JSONObject jSONObject) {
            this.a = s9Var;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b.optString("demandSourceName"), n.this.b);
        }
    }

    public n(String str, lg lgVar) {
        this.a = lgVar;
        this.b = str;
    }

    public void a() {
    }

    public void a(Activity activity) {
    }

    public void a(Context context) {
    }

    public void a(sa saVar) {
    }

    public void a(sa saVar, Map<String, String> map, s9 s9Var) {
        if (s9Var != null) {
            a(new i(s9Var, map));
        }
    }

    public void a(sa saVar, Map<String, String> map, t9 t9Var) {
        if (t9Var != null) {
            a(new h(t9Var, saVar));
        }
    }

    public void a(com.ironsource.sdk.controller.f.c cVar, l.a aVar) {
        a(new a(aVar, cVar));
    }

    public void a(Runnable runnable) {
        lg lgVar = this.a;
        if (lgVar != null) {
            lgVar.c(runnable);
        }
    }

    public void a(String str, t9 t9Var) {
        if (t9Var != null) {
            a(new e(t9Var, str));
        }
    }

    public void a(String str, String str2, sa saVar, s9 s9Var) {
        if (s9Var != null) {
            s9Var.a(ih.e.Banner, saVar.h(), this.b);
        }
    }

    public void a(String str, String str2, sa saVar, t9 t9Var) {
        if (t9Var != null) {
            a(new d(t9Var, saVar));
        }
    }

    public void a(String str, String str2, sa saVar, u9 u9Var) {
        if (u9Var != null) {
            a(new b(u9Var, saVar));
        }
    }

    public void a(JSONObject jSONObject) {
    }

    public void a(JSONObject jSONObject, s9 s9Var) {
        if (s9Var != null) {
            a(new j(s9Var, jSONObject));
        }
    }

    public void a(JSONObject jSONObject, t9 t9Var) {
        if (t9Var != null) {
            a(new g(t9Var, jSONObject));
        }
    }

    public void a(JSONObject jSONObject, u9 u9Var) {
        if (u9Var != null) {
            a(new c(u9Var, jSONObject));
        }
    }

    public boolean a(String str) {
        return false;
    }

    public void b(Context context) {
    }

    public void b(sa saVar) {
    }

    public void b(sa saVar, Map<String, String> map, t9 t9Var) {
        if (t9Var != null) {
            a(new f(t9Var, saVar));
        }
    }

    public void b(JSONObject jSONObject) {
    }

    public void d() {
    }

    public void destroy() {
    }

    public void e() {
    }

    public void f() {
    }

    public ih.c g() {
        return ih.c.Native;
    }
}
