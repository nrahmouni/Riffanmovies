package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import com.google.protobuf.ByteString;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c1 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final HashMap e = new HashMap();
    public static final byte f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    static {
        byte b2 = 2;
        f = (byte) 2;
        Context contextD = Kb.d();
        String strValueOf = null;
        try {
            PackageManager packageManager = contextD != null ? contextD.getPackageManager() : null;
            ApplicationInfo applicationInfo = packageManager != null ? packageManager.getApplicationInfo(contextD.getPackageName(), ByteString.CONCATENATE_BY_COPY_SIZE) : null;
            if (applicationInfo != null) {
                String str = applicationInfo.packageName;
                a = str;
                d = applicationInfo.loadLabel(packageManager).toString();
                wh.p.d(str);
                b = packageManager.getInstallerPackageName(str);
            }
            PackageInfo packageInfo = packageManager != null ? packageManager.getPackageInfo(contextD.getPackageName(), ByteString.CONCATENATE_BY_COPY_SIZE) : null;
            if (packageInfo != null && ((strValueOf = packageInfo.versionName) == null || strValueOf.length() == 0)) {
                strValueOf = Build.VERSION.SDK_INT < 28 ? String.valueOf(packageInfo.versionCode) : String.valueOf(androidx.core.content.pm.a.a(packageInfo));
            }
            if (y2.a(strValueOf)) {
                c = strValueOf;
            }
        } catch (Exception unused) {
        }
        try {
            b2 = E3.a.H() ? !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() : 0;
        } catch (Error | Exception unused2) {
        }
        f = b2;
        String str2 = a;
        if (str2 != null) {
            e.put("u-appbid", str2);
        }
        String str3 = d;
        if (str3 != null) {
            e.put("u-appdnm", str3);
        }
        String str4 = c;
        if (str4 != null) {
            e.put("u-appver", str4);
        }
        e.put("u-appsecure", String.valueOf((int) b2));
    }
}
