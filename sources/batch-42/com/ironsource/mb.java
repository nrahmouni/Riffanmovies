package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class mb implements tf, tf.a {
    private JSONObject a = IronSourceVideoBridge.jsonObjectInit();

    private final JSONObject h() {
        JSONObject jSONObjectOptJSONObject = this.a.optJSONObject(nb.a);
        return jSONObjectOptJSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject;
    }

    @Override // com.ironsource.tf.a
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = this.a;
        }
        this.a = jSONObject;
        IronLog.INTERNAL.verbose("setEpConfig: " + this.a);
    }

    @Override // com.ironsource.ob
    public boolean a() {
        return h().optBoolean(pb.f, true);
    }

    @Override // com.ironsource.ob
    public long b() {
        String strOptString = h().optString(pb.d);
        wh.p.f(strOptString, "traits.optString(LPM_DEL…_TIME_AFTER_INIT_PROCESS)");
        Long lS = fi.x.s(strOptString);
        if (lS != null) {
            return lS.longValue();
        }
        return 2000L;
    }

    @Override // com.ironsource.ob
    public int c() {
        String strOptString = h().optString(pb.b);
        wh.p.f(strOptString, "traits.optString(ISN_CTRL_INIT_DELAY)");
        Integer numQ = fi.x.q(strOptString);
        if (numQ != null) {
            return numQ.intValue();
        }
        return 0;
    }

    @Override // com.ironsource.tf
    public JSONObject config() {
        return this.a;
    }

    @Override // com.ironsource.ob
    public boolean d() {
        return h().optBoolean(pb.e, true);
    }

    @Override // com.ironsource.ob
    public long e() {
        String strOptString = h().optString(pb.c);
        wh.p.f(strOptString, "traits.optString(LPM_BN_…FRESH_ANIMATION_DURATION)");
        Long lS = fi.x.s(strOptString);
        if (lS != null) {
            return lS.longValue();
        }
        return 0L;
    }

    @Override // com.ironsource.ob
    public boolean f() {
        return h().optBoolean(pb.g, true);
    }

    @Override // com.ironsource.ob
    public boolean g() {
        String strOptString = h().optString(pb.a);
        wh.p.f(strOptString, "traits.optString(IS_EP_CONFIG_ENABLED)");
        String lowerCase = strOptString.toLowerCase(Locale.ROOT);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return wh.p.b(lowerCase, com.ironsource.mediationsdk.metadata.a.g);
    }
}
