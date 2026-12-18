package com.ironsource;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.WaterfallConfiguration;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class dk {
    public ne a = new ne();

    public class a extends lr {
        public final /* synthetic */ vr a;

        public a(vr vrVar) {
            this.a = vrVar;
        }

        public void a() {
            dk.this.a.a("inm", new JSONArray().put(this.a.b()));
        }
    }

    public void a(int i) {
        this.a.a("asel", Integer.valueOf(i));
    }

    public void a(Context context) {
        this.a.a(context);
    }

    public void a(kg kgVar) {
        try {
            HashMap map = new HashMap();
            map.put("omv", kgVar.a());
            map.put("ompv", kgVar.b());
            map.put("sdkv", kgVar.c());
            this.a.a(map);
        } catch (Exception e) {
            n9.d().a(e);
        }
    }

    public void a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        if (waterfallConfiguration != null) {
            try {
                jSONObjectJsonObjectInit.put("flr", waterfallConfiguration.getFloor());
                jSONObjectJsonObjectInit.put("clng", waterfallConfiguration.getCeiling());
            } catch (JSONException e) {
                n9.d().a(e);
            }
        }
        if (jSONObjectJsonObjectInit.length() == 0) {
            this.a.a("infp", v2.a(ad_unit));
        } else {
            this.a.a("infp", jSONObjectJsonObjectInit, v2.a(ad_unit));
        }
    }

    public void a(vr vrVar) {
        new Thread(new a(vrVar)).start();
    }

    public void a(Boolean bool) {
        this.a.a("fs", bool);
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.a("abt", str);
    }

    public void a(JSONObject jSONObject) {
        this.a.a("md", jSONObject);
    }

    public void a(boolean z) {
        this.a.a("cnst", Boolean.valueOf(z));
    }

    public void b(int i) {
        if (i >= 0) {
            this.a.a("cmpid", Integer.valueOf(i));
        }
    }

    public void b(Context context) {
        rf rfVarF = qm.S().f();
        ActivityManager.MemoryInfo memoryInfoZ = rfVarF.z(context);
        this.a.a("availMem", rfVarF.c(memoryInfoZ));
        this.a.a("lowM", rfVarF.b(memoryInfoZ));
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.a("adq_init_blob", str);
    }

    public void b(JSONObject jSONObject) {
        this.a.a("tkgp", jSONObject);
    }

    public void b(boolean z) {
        this.a.a("gpi", Boolean.valueOf(z));
    }

    public void c(int i) {
        this.a.a("itp", Integer.valueOf(i));
    }

    public void c(String str) {
        this.a.a("apky", str);
    }

    public void d(String str) {
        this.a.a("audt", str);
    }

    public void e(String str) {
        this.a.a("google_water_mark", str);
    }

    public void f(String str) {
        this.a.a("mt", str);
    }

    public void g(String str) {
        this.a.a("medv", str);
    }

    public void h(String str) {
        this.a.a("sid", str);
    }

    public void i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.a("usid", str);
    }
}
