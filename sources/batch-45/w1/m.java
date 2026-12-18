package w1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.x;
import com.facebook.internal.a0;
import java.util.Arrays;
import java.util.Locale;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: SessionLogger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m {
    public static final m a = new m();
    public static final String b = m.class.getCanonicalName();
    public static final long[] c = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    public static final void e(String str, l lVar, String str2) {
        long jLongValue;
        String string;
        if (g2.a.d(m.class)) {
            return;
        }
        try {
            p.g(str, "activityName");
            if (lVar == null) {
                return;
            }
            Long lB = lVar.b();
            long jLongValue2 = 0;
            if (lB == null) {
                Long lE = lVar.e();
                jLongValue = 0 - (lE == null ? 0L : lE.longValue());
            } else {
                jLongValue = lB.longValue();
            }
            if (jLongValue < 0) {
                a.d();
                jLongValue = 0;
            }
            long jF = lVar.f();
            if (jF < 0) {
                a.d();
                jF = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", lVar.c());
            v vVar = v.a;
            String str3 = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(b(jLongValue))}, 1));
            p.f(str3, "java.lang.String.format(locale, format, *args)");
            bundle.putString("fb_mobile_time_between_sessions", str3);
            n nVarG = lVar.g();
            String str4 = "Unclassified";
            if (nVarG != null && (string = nVarG.toString()) != null) {
                str4 = string;
            }
            bundle.putString("fb_mobile_launch_source", str4);
            Long lE2 = lVar.e();
            if (lE2 != null) {
                jLongValue2 = lE2.longValue();
            }
            bundle.putLong("_logTime", jLongValue2 / ((long) 1000));
            x.b.a(str, str2, null).c("fb_mobile_deactivate_app", jF / 1000, bundle);
        } catch (Throwable th) {
            g2.a.b(th, m.class);
        }
    }

    public static final int b(long j) {
        if (g2.a.d(m.class)) {
            return 0;
        }
        int i = 0;
        while (true) {
            try {
                long[] jArr = c;
                if (i >= jArr.length || jArr[i] >= j) {
                    break;
                }
                i++;
            } catch (Throwable th) {
                g2.a.b(th, m.class);
                return 0;
            }
        }
        return i;
    }

    public static final void c(String str, n nVar, String str2, Context context) {
        String string;
        if (g2.a.d(m.class)) {
            return;
        }
        try {
            p.g(str, "activityName");
            p.g(context, "context");
            String str3 = "Unclassified";
            if (nVar != null && (string = nVar.toString()) != null) {
                str3 = string;
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", str3);
            bundle.putString("fb_mobile_pckg_fp", a.a(context));
            bundle.putString("fb_mobile_app_cert_hash", k2.a.a(context));
            x.a aVar = x.b;
            x xVarA = aVar.a(str, str2, null);
            xVarA.d("fb_mobile_activate_app", bundle);
            if (aVar.c() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) {
                xVarA.a();
            }
        } catch (Throwable th) {
            g2.a.b(th, m.class);
        }
    }

    public final String a(Context context) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String strP = p.p("PCKGCHKSUM;", packageManager.getPackageInfo(context.getPackageName(), 0).versionName);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            String string = sharedPreferences.getString(strP, null);
            if (string != null && string.length() == 32) {
                return string;
            }
            String strC = k.c(context, null);
            if (strC == null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
                p.f(applicationInfo, "pm.getApplicationInfo(context.packageName, 0)");
                strC = k.b(applicationInfo.sourceDir);
            }
            sharedPreferences.edit().putString(strP, strC).apply();
            return strC;
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final void d() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            a0.a aVar = a0.e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = b;
            p.d(str);
            aVar.b(loggingBehavior, str, "Clock skew detected");
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
