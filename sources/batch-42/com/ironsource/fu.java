package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class fu {
    private final SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.unity3d.ad-mediation.testSuite", 0);
        wh.p.f(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    private final String a(String str, String str2, String str3, String str4, String str5, Boolean bool, JSONObject jSONObject, boolean z, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        String string = new JSONObject(kotlin.collections.a.k(new Pair[]{ih.i.a(og.C, "Android"), ih.i.a("appKey", str), ih.i.a("sdkVersion", str2), ih.i.a("bundleId", str3), ih.i.a("appName", str4), ih.i.a(og.J, str5), ih.i.a("initResponse", jSONObject), ih.i.a("isRvManual", Boolean.valueOf(z)), ih.i.a("generalProperties", jSONObject2), ih.i.a("adaptersVersion", jSONObject3), ih.i.a("metaData", jSONObject4), ih.i.a("gdprConsent", bool)})).toString();
        wh.p.f(string, "JSONObject(\n            …ent))\n        .toString()");
        return string;
    }

    private final JSONObject a() throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        for (Map.Entry<String, List<String>> entry : qu.a.d().entrySet()) {
            jSONObjectJsonObjectInit.putOpt(entry.getKey(), new JSONArray((Collection) entry.getValue()));
        }
        return jSONObjectJsonObjectInit;
    }

    private final void a(Context context, String str) {
        SharedPreferences.Editor editorEdit = a(context).edit();
        wh.p.f(editorEdit, "getTestSuitePrefs(context).edit()");
        editorEdit.putString("dataString", str);
        editorEdit.apply();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.supersonicads");
        p0.startActivity(p1);
    }

    public final void a(Context context, String str, JSONObject jSONObject, String str2, String str3, Boolean bool, boolean z) {
        wh.p.g(context, "context");
        wh.p.g(str, "appKey");
        wh.p.g(jSONObject, "initResponse");
        wh.p.g(str2, "sdkVersion");
        wh.p.g(str3, "testSuiteControllerUrl");
        qu quVar = qu.a;
        a(context, a(str, str2, quVar.c(context), quVar.a(context), quVar.b(context), bool, jSONObject, z, quVar.b(), quVar.c(), a()));
        Intent intent = new Intent(context, (Class<?>) TestSuiteActivity.class);
        intent.setFlags(805306368);
        intent.putExtra(gu.a, str3);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    public final String b(Context context) {
        wh.p.g(context, "context");
        return a(context).getString("dataString", VersionInfo.MAVEN_GROUP);
    }
}
