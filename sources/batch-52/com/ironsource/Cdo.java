package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.do, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Cdo {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final JSONObject f;
    private final Map<String, JSONObject> g;
    private final String h;
    private final String i;
    private final boolean j;
    private Cdo k;
    private final ih.h l;

    /* JADX INFO: renamed from: com.ironsource.do$a */
    public static final class a extends Lambda implements vh.a<NetworkSettings> {
        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final NetworkSettings invoke() {
            String strJ = Cdo.this.j();
            String strL = Cdo.this.l();
            String strH = Cdo.this.h();
            String strK = Cdo.this.k();
            JSONObject jSONObjectC = Cdo.this.c();
            Cdo cdo = Cdo.this.k;
            JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(jSONObjectC, cdo != null ? cdo.c() : null);
            JSONObject jSONObjectM = Cdo.this.m();
            Cdo cdo2 = Cdo.this.k;
            JSONObject jSONObjectMergeJsons2 = IronSourceUtils.mergeJsons(jSONObjectM, cdo2 != null ? cdo2.m() : null);
            JSONObject jSONObjectE = Cdo.this.e();
            Cdo cdo3 = Cdo.this.k;
            JSONObject jSONObjectMergeJsons3 = IronSourceUtils.mergeJsons(jSONObjectE, cdo3 != null ? cdo3.e() : null);
            JSONObject jSONObjectD = Cdo.this.d();
            Cdo cdo4 = Cdo.this.k;
            JSONObject jSONObjectMergeJsons4 = IronSourceUtils.mergeJsons(jSONObjectD, cdo4 != null ? cdo4.d() : null);
            JSONObject jSONObjectG = Cdo.this.g();
            Cdo cdo5 = Cdo.this.k;
            NetworkSettings networkSettings = new NetworkSettings(strJ, strL, strH, strK, jSONObjectMergeJsons, jSONObjectMergeJsons2, jSONObjectMergeJsons3, jSONObjectMergeJsons4, IronSourceUtils.mergeJsons(jSONObjectG, cdo5 != null ? cdo5.g() : null));
            networkSettings.setIsMultipleInstances(Cdo.this.o());
            networkSettings.setSubProviderId(Cdo.this.n());
            networkSettings.setAdSourceNameForEvents(Cdo.this.b());
            return networkSettings;
        }
    }

    public Cdo(String str, JSONObject jSONObject) {
        wh.p.g(str, "providerName");
        wh.p.g(jSONObject, "networkSettings");
        this.a = str;
        this.b = str;
        String strOptString = jSONObject.optString("providerLoadName", str);
        wh.p.f(strOptString, "networkSettings.optStrin…,\n          providerName)");
        this.c = strOptString;
        String strOptString2 = jSONObject.optString("providerDefaultInstance", strOptString);
        wh.p.f(strOptString2, "networkSettings.optStrin…roviderTypeForReflection)");
        this.d = strOptString2;
        Object objOpt = jSONObject.opt("providerNetworkKey");
        this.e = objOpt instanceof String ? (String) objOpt : null;
        this.f = jSONObject.optJSONObject(MimeTypes.BASE_TYPE_APPLICATION);
        LevelPlay.AdFormat[] adFormatArrValues = LevelPlay.AdFormat.values();
        ArrayList arrayList = new ArrayList(adFormatArrValues.length);
        for (LevelPlay.AdFormat adFormat : adFormatArrValues) {
            arrayList.add(au.a(adFormat));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adFormats");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(str2) : null;
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = IronSourceVideoBridge.jsonObjectInit();
            }
            linkedHashMap.put(obj, jSONObjectOptJSONObject2);
        }
        this.g = linkedHashMap;
        String strOptString3 = jSONObject.optString("spId", "0");
        wh.p.f(strOptString3, "networkSettings.optStrin…B_PROVIDER_ID_FIELD, \"0\")");
        this.h = strOptString3;
        String strOptString4 = jSONObject.optString("adSourceName");
        wh.p.f(strOptString4, "networkSettings.optString(AD_SOURCE_NAME_FIELD)");
        this.i = strOptString4;
        this.j = jSONObject.optBoolean("mpis", false);
        this.l = kotlin.b.b(new a());
    }

    public final Map<String, JSONObject> a() {
        return this.g;
    }

    public final String b() {
        return this.i;
    }

    public final void b(Cdo cdo) {
        this.k = cdo;
    }

    public final JSONObject c() {
        return this.f;
    }

    public final JSONObject d() {
        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(this.g.get("banner"), this.f);
        wh.p.f(jSONObjectMergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectMergeJsons;
    }

    public final JSONObject e() {
        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(this.g.get("interstitial"), this.f);
        wh.p.f(jSONObjectMergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectMergeJsons;
    }

    public final NetworkSettings f() {
        return (NetworkSettings) this.l.getValue();
    }

    public final JSONObject g() {
        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(this.g.get("nativeAd"), this.f);
        wh.p.f(jSONObjectMergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectMergeJsons;
    }

    public final String h() {
        return this.d;
    }

    public final String i() {
        return this.b;
    }

    public final String j() {
        return this.a;
    }

    public final String k() {
        return this.e;
    }

    public final String l() {
        return this.c;
    }

    public final JSONObject m() {
        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(this.g.get("rewarded"), this.f);
        wh.p.f(jSONObjectMergeJsons, "mergeJsons(\n            …     applicationSettings)");
        return jSONObjectMergeJsons;
    }

    public final String n() {
        return this.h;
    }

    public final boolean o() {
        return this.j;
    }
}
