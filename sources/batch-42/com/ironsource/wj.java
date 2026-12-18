package com.ironsource;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class wj {
    private String a;
    private String e;
    private Map<String, String> f;
    private final mo g;
    private boolean h;
    private boolean b = false;
    private boolean c = false;
    private xg d = null;
    public boolean i = false;
    public String j = null;

    public wj(String str, mo moVar) throws NullPointerException {
        this.a = SDKUtils.requireNonEmptyOrNull(str, "Instance name can't be null");
        this.g = (mo) SDKUtils.requireNonNull(moVar, "AdListener name can't be null");
    }

    public vj a() {
        return new vj(b(), this.a, this.b, this.c, this.h, this.i, this.j, this.f, this.g, this.d);
    }

    public wj a(xg xgVar) {
        this.d = xgVar;
        return this;
    }

    public wj a(String str) {
        this.e = str;
        return this;
    }

    public wj a(Map<String, String> map) {
        this.f = map;
        return this;
    }

    public wj a(boolean z) {
        this.c = z;
        return this;
    }

    public wj b(@Nullable String str) {
        this.j = str;
        return this;
    }

    public wj b(boolean z) {
        this.i = z;
        return this;
    }

    public String b() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit.put(sh.a, this.a);
            jSONObjectJsonObjectInit.put("rewarded", this.b);
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return (this.c || this.h) ? fk.a() : fk.a(jSONObjectJsonObjectInit);
    }

    public wj c() {
        this.b = true;
        return this;
    }

    public wj c(boolean z) {
        this.h = z;
        return this;
    }
}
