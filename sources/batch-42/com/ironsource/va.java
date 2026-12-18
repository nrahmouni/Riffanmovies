package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class va {
    private static final String a = "va";

    public static JSONObject a(Context context) {
        SDKUtils.loadGoogleAdvertiserInfo(context);
        String advertiserId = SDKUtils.getAdvertiserId();
        String limitAdTracking = SDKUtils.getLimitAdTracking();
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.i(a, "add AID");
                jSONObjectJsonObjectInit.put("deviceIds[AID]", SDKUtils.encodeString(advertiserId));
            }
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.i(a, "add LAT");
                jSONObjectJsonObjectInit.put(og.I, Boolean.parseBoolean(limitAdTracking));
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jSONObjectJsonObjectInit;
    }

    private static void a(Context context, JSONObject jSONObject) {
        rf rfVarF = qm.S().f();
        try {
            if (a("airplaneMode")) {
                jSONObject.put(SDKUtils.encodeString("airplaneMode"), rfVarF.c(context));
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void a(JSONObject jSONObject) {
        rf rfVarF = qm.S().f();
        try {
            a(jSONObject, "displaySizeWidth", String.valueOf(rfVarF.d()));
            a(jSONObject, "displaySizeHeight", String.valueOf(rfVarF.k()));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void a(JSONObject jSONObject, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            jSONObject.put(str, SDKUtils.encodeString(str2));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static boolean a(String str) {
        return SDKUtils.getControllerConfigAsJSONObject().optBoolean(str);
    }

    public static JSONObject b(Context context) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        a(jSONObjectJsonObjectInit);
        d(context, jSONObjectJsonObjectInit);
        c(jSONObjectJsonObjectInit);
        b(context, jSONObjectJsonObjectInit);
        g(context, jSONObjectJsonObjectInit);
        e(context, jSONObjectJsonObjectInit);
        b(jSONObjectJsonObjectInit);
        f(context, jSONObjectJsonObjectInit);
        c(context, jSONObjectJsonObjectInit);
        a(context, jSONObjectJsonObjectInit);
        h(context, jSONObjectJsonObjectInit);
        return jSONObjectJsonObjectInit;
    }

    private static void b(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString("batteryLevel"), qm.S().f().y(context));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void b(JSONObject jSONObject) {
        rf rfVarF = qm.S().f();
        try {
            if (a("sdCardAvailable")) {
                jSONObject.put(SDKUtils.encodeString("sdCardAvailable"), rfVarF.c());
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public static JSONObject c(Context context) {
        rf rfVarF = qm.S().f();
        wa waVarB = wa.b(context);
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            String strD = waVarB.d();
            if (strD != null) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString(og.A), SDKUtils.encodeString(strD));
            }
            String strC = waVarB.c();
            if (strC != null) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString(og.B), SDKUtils.encodeString(strC));
            }
            String strE = waVarB.e();
            if (strE != null) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceOs"), SDKUtils.encodeString(strE));
            }
            String strF = waVarB.f();
            if (strF != null) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString(og.D), strF.replaceAll("[^0-9/.]", VersionInfo.MAVEN_GROUP));
            }
            String strF2 = waVarB.f();
            if (strF2 != null) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceOSVersionFull"), SDKUtils.encodeString(strF2));
            }
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString(og.E), String.valueOf(waVarB.a()));
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString("SDKVersion"), SDKUtils.encodeString(SDKUtils.getSDKVersion()));
            if (waVarB.b() != null && waVarB.b().length() > 0) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("mobileCarrier"), SDKUtils.encodeString(waVarB.b()));
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString(og.H), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
            }
            if (a("totalDeviceRAM")) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("totalDeviceRAM"), SDKUtils.encodeString(String.valueOf(rfVarF.h(context))));
            }
            String strG = a4.g(context);
            if (!TextUtils.isEmpty(strG)) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(strG));
            }
            String strValueOf = String.valueOf(rfVarF.h());
            if (!TextUtils.isEmpty(strValueOf)) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceScreenScale"), SDKUtils.encodeString(strValueOf));
            }
            String strValueOf2 = String.valueOf(rfVarF.f());
            if (!TextUtils.isEmpty(strValueOf2)) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("unLocked"), SDKUtils.encodeString(strValueOf2));
            }
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString(je.U0), hp.d(context));
            jSONObjectJsonObjectInit.put(je.Z0, w8.b(context));
            jSONObjectJsonObjectInit.put(je.a1, w8.c(context));
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString("phoneType"), w8.f(context));
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString("simOperator"), SDKUtils.encodeString(w8.g(context)));
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString("lastUpdateTime"), a4.f(context));
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString("firstInstallTime"), a4.d(context));
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString(og.J), SDKUtils.encodeString(a4.b(context)));
            jSONObjectJsonObjectInit.put(SDKUtils.encodeString(je.c1), hp.c(context));
            String strE2 = a4.e(context);
            if (!TextUtils.isEmpty(strE2)) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("installerPackageName"), SDKUtils.encodeString(strE2));
            }
            jSONObjectJsonObjectInit.put("localTime", SDKUtils.encodeString(String.valueOf(rfVarF.j())));
            jSONObjectJsonObjectInit.put("timezoneOffset", SDKUtils.encodeString(String.valueOf(rfVarF.q())));
            String strN = rfVarF.n(context);
            if (!TextUtils.isEmpty(strN)) {
                jSONObjectJsonObjectInit.put(je.V0, strN);
            }
            String strB = rfVarF.b();
            if (!TextUtils.isEmpty(strB)) {
                jSONObjectJsonObjectInit.put(je.e1, SDKUtils.encodeString(strB));
            }
            jSONObjectJsonObjectInit.put(je.o1, IronSourceStorageUtils.isUxt());
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jSONObjectJsonObjectInit;
    }

    private static void c(Context context, JSONObject jSONObject) {
        rf rfVarF = qm.S().f();
        try {
            if (a("chargingType")) {
                jSONObject.put(SDKUtils.encodeString("chargingType"), rfVarF.l(context));
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void c(JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString("diskFreeSize"), SDKUtils.encodeString(String.valueOf(qm.S().f().o())));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void d(Context context, JSONObject jSONObject) {
        try {
            String strB = x8.b(context);
            String strD = x8.d(context);
            if (!TextUtils.isEmpty(strD)) {
                jSONObject.put(SDKUtils.encodeString("rawConnectionType"), SDKUtils.encodeString(strD));
            }
            if (!TextUtils.isEmpty(strB) && !strB.equals("none")) {
                jSONObject.put(SDKUtils.encodeString(og.G), SDKUtils.encodeString(strB));
            }
            jSONObject.put(SDKUtils.encodeString(v8.d), x8.e(context));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void e(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString("deviceVolume"), wa.b(context).a(context));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void f(Context context, JSONObject jSONObject) {
        rf rfVarF = qm.S().f();
        try {
            if (a("isCharging")) {
                jSONObject.put(SDKUtils.encodeString("isCharging"), rfVarF.J(context));
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void g(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(je.X0), qm.S().f().q(context));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private static void h(Context context, JSONObject jSONObject) {
        rf rfVarF = qm.S().f();
        try {
            if (a("stayOnWhenPluggedIn")) {
                jSONObject.put(SDKUtils.encodeString("stayOnWhenPluggedIn"), rfVarF.d(context));
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }
}
