package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
abstract class e {
    private final String a = "eventId";
    private final String b = "timestamp";
    private final String c = "InterstitialEvents";
    private final String d = "events";
    private final String e = "events";
    public JSONObject f;
    public int g;
    private String h;

    private String a(int i) {
        return i != 2 ? "events" : "InterstitialEvents";
    }

    public abstract String a();

    public abstract String a(ArrayList<wb> arrayList, JSONObject jSONObject);

    public String a(JSONArray jSONArray) {
        try {
            if (this.f != null) {
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(this.f.toString());
                jSONObjectJsonObjectInit.put("timestamp", IronSourceUtils.getTimestamp());
                jSONObjectJsonObjectInit.put(a(this.g), jSONArray);
                return jSONObjectJsonObjectInit.toString();
            }
        } catch (Exception e) {
            n9.d().a(e);
        }
        return "";
    }

    public JSONObject a(wb wbVar) {
        try {
            String strA = wbVar.a();
            JSONObject jSONObjectJsonObjectInit = !TextUtils.isEmpty(strA) ? IronSourceVideoBridge.jsonObjectInit(strA) : IronSourceVideoBridge.jsonObjectInit();
            jSONObjectJsonObjectInit.put("eventId", wbVar.c());
            jSONObjectJsonObjectInit.put("timestamp", wbVar.d());
            return jSONObjectJsonObjectInit;
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            return null;
        }
    }

    public void a(String str) {
        this.h = str;
    }

    public String b() {
        return TextUtils.isEmpty(this.h) ? a() : this.h;
    }

    public abstract String c();
}
