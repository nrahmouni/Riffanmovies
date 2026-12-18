package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class tn {
    private final rf b = qm.S().f();
    public ne a = new ne();

    public void a() {
        JSONObject jSONObject = new JSONObject(IronSourceQaProperties.getInstance().getParameters());
        if (jSONObject.length() > 0) {
            this.a.a(je.l1, jSONObject);
        }
    }

    public void a(Context context) {
        if (context instanceof Activity) {
            this.a.a(je.n, Boolean.valueOf(this.b.a((Activity) context)));
        }
    }

    public void a(ih.c cVar) {
        this.a.a(je.w1, Integer.valueOf(cVar.ordinal()));
    }

    public void a(List<String> list) {
        this.a.a(je.z1, list);
    }

    public void a(Map<String, JSONObject> map) {
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            this.a.a(entry.getKey(), (Object) entry.getValue());
        }
    }

    public void a(JSONObject jSONObject) {
        this.a.a(je.l, jSONObject);
    }

    public void a(boolean z) {
        this.a.a(je.Q0, Boolean.valueOf(z));
    }

    public void b() {
        String controllerConfig = SDKUtils.getControllerConfig();
        if (TextUtils.isEmpty(controllerConfig)) {
            return;
        }
        try {
            this.a.a(je.i, IronSourceVideoBridge.jsonObjectInit(controllerConfig).opt("chinaCDN"));
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public void b(Context context) {
        this.a.a(je.U0, Boolean.valueOf(hp.d(context)));
    }

    public void c() {
        this.a.a(je.o1, Boolean.valueOf(IronSourceStorageUtils.isUxt()));
    }

    public void d() {
        this.a.a(je.U, VersionInfo.VERSION);
    }

    public void e() {
        HashMap map = new HashMap();
        map.put(je.D, lo.f);
        map.put(je.C, "7");
        this.a.a(map);
    }
}
