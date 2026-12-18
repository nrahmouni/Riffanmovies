package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class he implements Runnable {
    public static final String M = "sdkVersion";
    public static final String N = "AdvIdOptOutReason";
    private static final int O = 15;
    private static final int P = 840;
    private static final int Q = -720;
    private Context K;
    private final String a = getClass().getSimpleName();
    private final String b = "bundleId";
    private final String c = og.L;
    private final String d = og.I;
    private final String e = "appKey";
    private final String f = og.C;
    private final String g = "osVersion";
    private final String h = og.G;
    private final String i = "rawConnectionType";
    private final String j = "language";
    private final String k = og.A;
    private final String l = og.B;
    private final String m = "mobileCarrier";
    private final String n = "externalFreeMemory";
    private final String o = "internalFreeMemory";
    private final String p = "battery";
    private final String q = "gmtMinutesOffset";
    private final String r = og.J;
    private final String s = "sessionId";
    private final String t = "pluginType";
    private final String u = "pluginVersion";
    private final String v = "plugin_fw_v";
    private final String w = "jb";
    private final String x = "advertisingIdType";
    private final String y = je.Y0;
    private final String z = "firstSession";
    private final String A = je.Z0;
    private final String B = je.a1;
    private final String C = je.V0;
    private final String D = je.e1;
    private final String E = je.L0;
    private final String F = "userLat";
    private final String G = "publisherAPI";
    private final String H = "missingDependencies";
    private final String I = "missingManifest";
    private final String J = w4.d;
    private final rf L = qm.S().f();

    private he() {
    }

    public he(Context context) {
        this.K = context.getApplicationContext();
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "missingDependencies";
        }
        if (!ua.a.b()) {
            return "publisherAPI";
        }
        if (this.L.v(this.K)) {
            return Boolean.parseBoolean(str) ? "userLat" : w4.d;
        }
        return "missingManifest";
    }

    private Map<String, Object> a() {
        String str;
        boolean z;
        HashMap map = new HashMap();
        map.put("sessionId", IronSourceUtils.getSessionId());
        String strE = e();
        if (!TextUtils.isEmpty(strE)) {
            map.put("bundleId", strE);
            String strB = a4.b(this.K, strE);
            if (!TextUtils.isEmpty(strB)) {
                map.put(og.J, strB);
            }
        }
        map.put("appKey", c());
        String strP = this.L.p(this.K);
        String strA = this.L.a(this.K);
        boolean z2 = false;
        if (TextUtils.isEmpty(strP)) {
            String strM = this.L.M(this.K);
            str = !TextUtils.isEmpty(strM) ? "UUID" : VersionInfo.MAVEN_GROUP;
            z = true;
            strP = strM;
        } else {
            str = "GAID";
            z = false;
        }
        if (!TextUtils.isEmpty(strP)) {
            map.put(og.L, strP);
            map.put("advertisingIdType", str);
        }
        if (!TextUtils.isEmpty(strA)) {
            z2 = Boolean.parseBoolean(strA);
            map.put(og.I, Boolean.valueOf(z2));
        }
        if (z || z2) {
            map.put(N, a(strA));
        }
        map.put(og.C, h());
        if (!TextUtils.isEmpty(b())) {
            map.put("osVersion", b());
        }
        String connectionType = IronSourceUtils.getConnectionType(this.K);
        if (!TextUtils.isEmpty(connectionType)) {
            map.put(og.G, connectionType);
        }
        String strD = x8.d(this.K);
        if (!TextUtils.isEmpty(strD)) {
            map.put("rawConnectionType", strD);
        }
        map.put("sdkVersion", r());
        String strL = l();
        if (!TextUtils.isEmpty(strL)) {
            map.put("language", strL);
        }
        String strG = g();
        if (!TextUtils.isEmpty(strG)) {
            map.put(og.A, strG);
        }
        String strF = f();
        if (!TextUtils.isEmpty(strF)) {
            map.put(og.B, strF);
        }
        String strN = n();
        if (!TextUtils.isEmpty(strN)) {
            map.put("mobileCarrier", strN);
        }
        map.put("internalFreeMemory", Long.valueOf(k()));
        map.put("externalFreeMemory", Long.valueOf(i()));
        map.put("battery", Integer.valueOf(d()));
        int iJ = j();
        if (a(iJ)) {
            map.put("gmtMinutesOffset", Integer.valueOf(iJ));
        }
        String strP2 = p();
        if (!TextUtils.isEmpty(strP2)) {
            map.put("pluginType", strP2);
        }
        String strQ = q();
        if (!TextUtils.isEmpty(strQ)) {
            map.put("pluginVersion", strQ);
        }
        String strO = o();
        if (!TextUtils.isEmpty(strO)) {
            map.put("plugin_fw_v", strO);
        }
        String strValueOf = String.valueOf(this.L.f());
        if (!TextUtils.isEmpty(strValueOf)) {
            map.put("jb", strValueOf);
        }
        String strM2 = m();
        if (!TextUtils.isEmpty(strM2)) {
            map.put(je.Y0, strM2);
        }
        String strValueOf2 = String.valueOf(IronSourceUtils.getFirstSession(this.K));
        if (!TextUtils.isEmpty(strValueOf2)) {
            map.put("firstSession", strValueOf2);
        }
        String strT = this.L.t(this.K);
        if (!TextUtils.isEmpty(strT)) {
            map.put(je.L0, strT);
        }
        map.put(je.Z0, Integer.valueOf(w8.b(this.K)));
        map.put(je.a1, Integer.valueOf(w8.c(this.K)));
        String strN2 = this.L.n(this.K);
        if (!TextUtils.isEmpty(strN2)) {
            map.put(je.V0, strN2);
        }
        String strB2 = this.L.b();
        if (!TextUtils.isEmpty(strB2)) {
            map.put(je.e1, strB2);
        }
        IronLog.INTERNAL.verbose("collecting data for events: " + map);
        return map;
    }

    private boolean a(int i) {
        return i <= P && i >= Q && i % O == 0;
    }

    private String b() {
        try {
            String str = Build.VERSION.RELEASE;
            return VersionInfo.MAVEN_GROUP + Build.VERSION.SDK_INT + "(" + str + ")";
        } catch (Exception e) {
            n9.d().a(e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String c() {
        return com.ironsource.mediationsdk.p.j().k();
    }

    private int d() {
        try {
            Intent intentRegisterReceiver = this.K.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : 0;
            int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : 0;
            if (intExtra == -1 || intExtra2 == -1) {
                return -1;
            }
            return (int) ((intExtra / intExtra2) * 100.0f);
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.a + ":getBatteryLevel()", e);
            return -1;
        }
    }

    private String e() {
        try {
            return this.K.getPackageName();
        } catch (Exception e) {
            n9.d().a(e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String f() {
        try {
            return Build.MODEL;
        } catch (Exception e) {
            n9.d().a(e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String g() {
        try {
            return Build.MANUFACTURER;
        } catch (Exception e) {
            n9.d().a(e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String h() {
        return "Android";
    }

    private long i() {
        if (!s()) {
            return -1L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return (((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())) / 1048576;
    }

    private int j() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return Math.round(((timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis()) / y0.a.b) / 60) / O) * O;
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.a + ":getGmtMinutesOffset()", e);
            return 0;
        }
    }

    private long k() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())) / 1048576;
        } catch (Exception e) {
            n9.d().a(e);
            return -1L;
        }
    }

    private String l() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e) {
            n9.d().a(e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String m() {
        return com.ironsource.mediationsdk.p.j().n();
    }

    private String n() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.K.getSystemService("phone");
            if (telephonyManager == null) {
                return VersionInfo.MAVEN_GROUP;
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            return !networkOperatorName.equals(VersionInfo.MAVEN_GROUP) ? networkOperatorName : VersionInfo.MAVEN_GROUP;
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.a + ":getMobileCarrier()", e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String o() {
        try {
            return ConfigFile.getConfigFile().getPluginFrameworkVersion();
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginFrameworkVersion()", e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String p() {
        try {
            return ConfigFile.getConfigFile().getPluginType();
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginType()", e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String q() {
        try {
            return ConfigFile.getConfigFile().getPluginVersion();
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginVersion()", e);
            return VersionInfo.MAVEN_GROUP;
        }
    }

    private String r() {
        return IronSourceUtils.getSDKVersion();
    }

    private boolean s() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            n9.d().a(e);
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ge.a().a(a());
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "Thread name = " + getClass().getSimpleName(), e);
        }
    }
}
