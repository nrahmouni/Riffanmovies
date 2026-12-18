package com.ironsource.adapters.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class LoadAdData {
    private final JSONObject localAdData;

    public LoadAdData() {
        this(null, 1, null);
    }

    public LoadAdData(JSONObject jSONObject) {
        this.localAdData = jSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObject;
    }

    public /* synthetic */ LoadAdData(JSONObject jSONObject, int i, i iVar) {
        this((i & 1) != 0 ? null : jSONObject);
    }

    public final String adUnitId() {
        String strOptString = this.localAdData.optString("adUnitId");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final boolean isMultipleAdObjectsFlow() {
        return this.localAdData.optBoolean("isMultipleAdUnits", false);
    }
}
