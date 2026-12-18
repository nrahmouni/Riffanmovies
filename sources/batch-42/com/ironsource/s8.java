package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import com.unity3d.mediation.LevelPlay;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class s8 {
    private final s a;
    private final s b;
    private final s6 c;
    private final wm d;
    private final x3 e;
    private final Map<LevelPlay.AdFormat, s> f;

    public s8(JSONObject jSONObject) {
        wh.p.g(jSONObject, com.ironsource.mediationsdk.d.j);
        s sVar = new s(a(jSONObject, "rewarded"));
        this.a = sVar;
        s sVar2 = new s(a(jSONObject, je.D0));
        this.b = sVar2;
        this.c = new s6(a(jSONObject, je.F0));
        this.d = new wm(a(jSONObject, je.G0));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("application");
        this.e = new x3(jSONObjectOptJSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject);
        this.f = kotlin.collections.a.k(new Pair[]{ih.i.a(LevelPlay.AdFormat.INTERSTITIAL, sVar2), ih.i.a(LevelPlay.AdFormat.REWARDED, sVar)});
    }

    private final JSONObject a(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(eo.g);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(str) : null;
        return jSONObjectOptJSONObject2 == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject2;
    }

    public final Map<LevelPlay.AdFormat, s> a() {
        return this.f;
    }

    public final x3 b() {
        return this.e;
    }

    public final s6 c() {
        return this.c;
    }

    public final wm d() {
        return this.d;
    }
}
