package com.fyber.inneractive.sdk.util;

import android.os.Build;
import android.telephony.TelephonyManager;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class AbstractC0018k extends AbstractC0022o {
    public static String j() {
        try {
            return ((TelephonyManager) AbstractC0022o.f237a.getSystemService("phone")).getNetworkCountryIso();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String k() {
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static int l() {
        try {
            if (AbstractC0022o.a("android.permission.READ_PHONE_STATE")) {
                return ((TelephonyManager) AbstractC0022o.f237a.getSystemService("phone")).getDataNetworkType();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String m() {
        try {
            return AbstractC0022o.f237a.getPackageManager().getPackageInfo(AbstractC0022o.f237a.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean n() {
        boolean z = (AbstractC0022o.f237a.getResources().getConfiguration().screenLayout & 15) == 4;
        IAlog.e("This device has a tablet resolution? %s", new Object[]{Boolean.valueOf(z)});
        return z;
    }

    public static boolean o() {
        TelephonyManager telephonyManager = (TelephonyManager) AbstractC0022o.f237a.getSystemService("phone");
        return telephonyManager != null && telephonyManager.getSimState() == 5;
    }
}
