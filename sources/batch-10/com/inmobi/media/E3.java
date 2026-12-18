package com.inmobi.media;

import android.app.NotificationManager;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.WorkerThread;
import com.ironsource.lo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class E3 {
    public static String d;
    public static final String g;
    public static final Pair h;
    public static final String i;
    public static final String j;
    public static final /* synthetic */ di.k[] b = {wh.s.h(new PropertyReference1Impl(E3.class, "maxDeviceVolume", "getMaxDeviceVolume()I", 0)), wh.s.h(new PropertyReference1Impl(E3.class, "curDeviceVolume", "getCurDeviceVolume()I", 0))};
    public static final E3 a = new E3();
    public static long c = -1L;
    public static final v1 e = new v1(15, D3.a, false, 12);
    public static final v1 f = new v1(15, C3.a, true, 8);

    @ChecksSdkIntAtLeast(api = 21)
    public static final boolean G() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 24)
    public static final boolean I() {
        return true;
    }

    public static /* synthetic */ void r() {
    }

    @ChecksSdkIntAtLeast(api = 17)
    public final boolean E() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 20)
    public final boolean F() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 23)
    public final boolean H() {
        return true;
    }

    public final int a(Context context, boolean z) {
        if (context == null || z) {
            return 0;
        }
        int iIntValue = ((Number) f.getValue(this, b[1])).intValue();
        int iM = m();
        if (iM > 0) {
            return (iIntValue * 100) / iM;
        }
        wh.p.f(E3.class.getSimpleName(), "getSimpleName(...)");
        return 0;
    }

    static {
        String str = Build.VERSION.RELEASE;
        wh.p.f(str, "RELEASE");
        g = str;
        h = new Pair("d-api-lev", "" + Build.VERSION.SDK_INT);
        String str2 = Build.MANUFACTURER;
        wh.p.f(str2, "MANUFACTURER");
        i = str2;
        String str3 = Build.MODEL;
        wh.p.f(str3, "MODEL");
        j = str3;
    }

    public static void K() {
        Kb.a(new z6.p());
    }

    public static final void L() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            long availableBytes = statFs.getAvailableBytes();
            long availableBytes2 = statFs2.getAvailableBytes() + availableBytes;
            if (Environment.getExternalStorageState().equals("mounted")) {
                availableBytes = availableBytes2;
            }
            c = availableBytes / ((long) 1048576);
        } catch (Exception e2) {
            d2 d2Var = new d2(e2);
            w5 w5Var = w5.a;
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
    }

    public static void M() {
        Kb.a(new z6.n());
    }

    public static void O() {
        Kb.a(new z6.q());
    }

    public static final void P() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            float blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            float blockCountLong2 = (statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) + blockCountLong;
            if (Environment.getExternalStorageState().equals("mounted")) {
                blockCountLong = blockCountLong2;
            }
            d = "" + (blockCountLong / 1048576);
        } catch (Exception e2) {
            d2 d2Var = new d2(e2);
            w5 w5Var = w5.a;
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
    }

    public static void Q() {
        Kb.a(new z6.o());
    }

    public static final String q() {
        int iP = a.p();
        if (iP != 0) {
            return iP != 1 ? "NIL" : "wifi";
        }
        return "carrier";
    }

    @ChecksSdkIntAtLeast(api = 31)
    public final boolean A() {
        return Build.VERSION.SDK_INT >= 31;
    }

    @ChecksSdkIntAtLeast(api = 33)
    public final boolean B() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public final boolean C() {
        return Build.VERSION.SDK_INT >= 34;
    }

    @ChecksSdkIntAtLeast(api = 35)
    public final boolean D() {
        return Build.VERSION.SDK_INT >= 35;
    }

    @ChecksSdkIntAtLeast(api = 26)
    public final boolean J() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public final Pair<String, String> c() {
        return h;
    }

    public final Pair<String, String> d() {
        if (Build.VERSION.SDK_INT >= 26) {
            M();
        } else {
            K();
        }
        long j2 = c;
        if (j2 != -1) {
            return new Pair<>("d-av-disk", String.valueOf(j2));
        }
        return null;
    }

    public final long e() {
        return c;
    }

    public final Pair<String, String> k() {
        ArrayList arrayList = new ArrayList();
        Context contextD = Kb.d();
        if (contextD == null) {
            return null;
        }
        Object systemService = contextD.getSystemService("input_method");
        wh.p.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
        wh.p.f(enabledInputMethodList, "getEnabledInputMethodList(...)");
        Iterator<InputMethodInfo> it = enabledInputMethodList.iterator();
        while (it.hasNext()) {
            List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true);
            wh.p.f(enabledInputMethodSubtypeList, "getEnabledInputMethodSubtypeList(...)");
            for (InputMethodSubtype inputMethodSubtype : enabledInputMethodSubtypeList) {
                if (wh.p.b(inputMethodSubtype.getMode(), "keyboard")) {
                    String languageTag = inputMethodSubtype.getLanguageTag();
                    wh.p.f(languageTag, "getLanguageTag(...)");
                    String language = languageTag.length() > 0 ? Locale.forLanguageTag(inputMethodSubtype.getLanguageTag()).getLanguage() : new Locale(inputMethodSubtype.getLocale()).getLanguage();
                    wh.p.d(language);
                    if (language.length() > 0) {
                        arrayList.add(language);
                    }
                }
            }
        }
        String string = new JSONArray((Collection) arrayList).toString();
        wh.p.f(string, "toString(...)");
        return new Pair<>("d-key-lang", string);
    }

    public final String l() {
        return i;
    }

    public final int m() {
        return ((Number) e.getValue(this, b[0])).intValue();
    }

    public final String n() {
        return j;
    }

    public final String s() {
        return g;
    }

    public final Pair<String, String> t() {
        if (Build.VERSION.SDK_INT >= 26) {
            Q();
        } else {
            O();
        }
        String str = d;
        if (str != null) {
            return new Pair<>("d-tot-disk", str);
        }
        return null;
    }

    @ChecksSdkIntAtLeast(api = 27)
    public final boolean w() {
        return Build.VERSION.SDK_INT >= 27;
    }

    @ChecksSdkIntAtLeast(api = 28)
    public final boolean x() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @ChecksSdkIntAtLeast(api = 29)
    public final boolean y() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @ChecksSdkIntAtLeast(api = 30)
    public final boolean z() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static final void N() {
        UUID uuidFromString;
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        Object systemService = contextD.getSystemService("storagestats");
        wh.p.e(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManager = (StorageStatsManager) systemService;
        Object systemService2 = contextD.getSystemService("storage");
        wh.p.e(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        wh.p.f(storageVolumes, "getStorageVolumes(...)");
        long freeBytes = 0;
        for (StorageVolume storageVolume : storageVolumes) {
            String uuid = storageVolume.getUuid();
            if (uuid == null) {
                uuidFromString = StorageManager.UUID_DEFAULT;
                wh.p.d(uuidFromString);
            } else {
                try {
                    uuidFromString = UUID.fromString(uuid);
                    wh.p.d(uuidFromString);
                } catch (Exception unused) {
                }
            }
            if (storageVolume.getState().equals("mounted")) {
                try {
                    freeBytes += storageStatsManager.getFreeBytes(uuidFromString);
                } catch (Exception e2) {
                    d2 d2Var = new d2(e2);
                    w5 w5Var = w5.a;
                    wh.p.g(d2Var, "event");
                    w5.d.a(d2Var);
                }
            }
        }
        c = freeBytes / ((long) 1048576);
    }

    public static final void R() {
        UUID uuidFromString;
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        Object systemService = contextD.getSystemService("storagestats");
        wh.p.e(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManager = (StorageStatsManager) systemService;
        Object systemService2 = contextD.getSystemService("storage");
        wh.p.e(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        wh.p.f(storageVolumes, "getStorageVolumes(...)");
        long totalBytes = 0;
        for (StorageVolume storageVolume : storageVolumes) {
            String uuid = storageVolume.getUuid();
            if (uuid == null) {
                uuidFromString = StorageManager.UUID_DEFAULT;
                wh.p.d(uuidFromString);
            } else {
                try {
                    uuidFromString = UUID.fromString(uuid);
                    wh.p.d(uuidFromString);
                } catch (Exception unused) {
                }
            }
            if (storageVolume.getState().equals("mounted")) {
                try {
                    totalBytes += storageStatsManager.getTotalBytes(uuidFromString);
                } catch (Exception e2) {
                    d2 d2Var = new d2(e2);
                    w5 w5Var = w5.a;
                    wh.p.g(d2Var, "event");
                    w5.d.a(d2Var);
                }
            }
        }
        d = "" + (totalBytes / ((long) 1048576));
    }

    public static String o() {
        ConnectivityManager connectivityManager;
        String string;
        Context contextD = Kb.d();
        if (contextD == null || !P9.a(contextD, "android.permission.ACCESS_NETWORK_STATE")) {
            return "";
        }
        Object systemService = contextD.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        } else {
            connectivityManager = null;
        }
        if (connectivityManager == null) {
            return "";
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e2) {
            wh.p.f(E3.class.getSimpleName(), "getSimpleName(...)");
            e2.toString();
        }
        if (activeNetworkInfo == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 28) {
            int type = activeNetworkInfo.getType();
            int subtype = activeNetworkInfo.getSubtype();
            if (type != 0) {
                if (type != 1) {
                    string = String.valueOf(type);
                }
                return "1";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(type);
            sb.append('|');
            sb.append(subtype);
            string = sb.toString();
            return string;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return "";
        }
        if (networkCapabilities.hasTransport(0)) {
            string = "0|" + activeNetworkInfo.getSubtype();
        } else {
            if (!networkCapabilities.hasTransport(1)) {
                if (networkCapabilities.hasTransport(2)) {
                    string = lo.e;
                } else if (networkCapabilities.hasTransport(3)) {
                    string = "9";
                } else if (networkCapabilities.hasTransport(4)) {
                    string = "17";
                } else if (networkCapabilities.hasTransport(5)) {
                    string = "10";
                } else if (networkCapabilities.hasTransport(6)) {
                    string = "11";
                } else {
                    string = "8";
                }
            }
            return "1";
        }
        return string;
    }

    public final Pair<String, String> b() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return null;
        }
        if (Settings.Global.getInt(contextD.getContentResolver(), "airplane_mode_on", 0) != 0) {
            return new Pair<>("d-airplane-m", "1");
        }
        return new Pair<>("d-airplane-m", "0");
    }

    public final Pair<String, String> f() {
        String str;
        Context contextD = Kb.d();
        if (contextD == null) {
            return null;
        }
        Intent intentA = y2.a(contextD, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = -1;
        if (intentA != null) {
            intExtra = intentA.getIntExtra("status", -1);
        }
        if (intExtra == 2) {
            str = "1";
        } else {
            str = "0";
        }
        return new Pair<>("d-bat-chrg", str);
    }

    public final Pair<String, String> g() {
        Context contextD = Kb.d();
        Integer numValueOf = null;
        if (contextD == null) {
            return null;
        }
        Intent intentA = y2.a(contextD, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentA != null) {
            numValueOf = Integer.valueOf((int) ((intentA.getIntExtra("level", -1) * 100) / intentA.getIntExtra("scale", -1)));
        }
        return new Pair<>("d-bat-lev", "" + numValueOf);
    }

    public final Pair<String, String> h() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return null;
        }
        Object systemService = contextD.getSystemService("power");
        wh.p.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        if (((PowerManager) systemService).isPowerSaveMode()) {
            return new Pair<>("d-bat-sav", "1");
        }
        return new Pair<>("d-bat-sav", "0");
    }

    public final Pair<String, String> i() {
        String str;
        int i2 = Resources.getSystem().getConfiguration().uiMode & 48;
        if (i2 != 16) {
            if (i2 != 32) {
                return null;
            }
            str = "1";
        } else {
            str = "0";
        }
        return new Pair<>("d-drk-m", str);
    }

    public final Pair<String, String> j() {
        String str;
        Context contextD = Kb.d();
        if (contextD == null) {
            return null;
        }
        Object systemService = contextD.getSystemService("notification");
        wh.p.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        try {
            int currentInterruptionFilter = ((NotificationManager) systemService).getCurrentInterruptionFilter();
            if (currentInterruptionFilter != 2 && currentInterruptionFilter != 3 && currentInterruptionFilter != 4) {
                str = "0";
            } else {
                str = "1";
            }
            return new Pair<>("d-dnd", str);
        } catch (Exception unused) {
            return null;
        }
    }

    public final int p() {
        String strO = o();
        if (fi.y.O(strO, "0", false, 2, null)) {
            return 0;
        }
        if (!fi.y.O(strO, "1", false, 2, null)) {
            return 2;
        }
        return 1;
    }

    public final Pair<String, String> u() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return null;
        }
        Intent intentA = y2.a(contextD, null, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        if (intentA != null && intentA.getIntExtra("state", 0) == 1) {
            return new Pair<>("d-w-h", "1");
        }
        return new Pair<>("d-w-h", "0");
    }

    @WorkerThread
    public final void v() {
        d();
        t();
        m();
    }

    public final String a(Context context) {
        wh.p.g(context, "context");
        Object systemService = context.getSystemService("phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
        return networkOperatorName == null ? "" : networkOperatorName;
    }

    public final Map<String, String> a(boolean z) {
        HashMap map = new HashMap();
        try {
            map.put("os-v", g);
            String str = Build.BRAND;
            wh.p.f(str, "BRAND");
            map.put("d-brand-name", str);
            map.put("d-manufacturer-name", i);
            map.put("d-model-name", j);
            map.put("d-nettype-raw", o());
            String string = Locale.getDefault().toString();
            wh.p.f(string, "toString(...)");
            map.put("d-localization", string);
            String language = Locale.getDefault().getLanguage();
            wh.p.f(language, "getLanguage(...)");
            map.put("d-language", language);
            map.put("d-media-volume", String.valueOf(a(Kb.d(), z)));
        } catch (Exception unused) {
            wh.p.f(E3.class.getSimpleName(), "getSimpleName(...)");
        }
        return map;
    }

    public final B3 a() {
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        long jFreeMemory = runtime.freeMemory();
        return new B3(jMaxMemory, jFreeMemory, jMaxMemory - jFreeMemory);
    }
}
