package sg.bigo.ads.common.m;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import io.bidmachine.z3;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b {
    private static String a = "";
    private static int b = 0;
    private static String c = "";
    private static String d = "";
    private static boolean e = true;
    private static SharedPreferences.OnSharedPreferenceChangeListener f = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: sg.bigo.ads.common.m.b.1
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (q.a(str)) {
                return;
            }
            byte b2 = 0;
            sg.bigo.ads.common.t.a.a(0, 3, "GdprManager", "Listener SharedPreferenceChanged, key: ".concat(String.valueOf(str)));
            str.hashCode();
            switch (str.hashCode()) {
                case -2004976699:
                    if (!str.equals("IABTCF_PurposeConsents")) {
                        b2 = -1;
                    }
                    break;
                case -464306296:
                    b2 = !str.equals("IABTCF_PurposeLegitimateInterests") ? (byte) -1 : (byte) 1;
                    break;
                case 83641339:
                    b2 = !str.equals(z3.IAB_TCF_GDPR_APPLIES) ? (byte) -1 : (byte) 2;
                    break;
                case 1218895378:
                    b2 = !str.equals(z3.IAB_TCF_TC_STRING) ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    b.a(sharedPreferences);
                    break;
                case 1:
                    b.c(sharedPreferences);
                    break;
                case 2:
                    b.b(sharedPreferences);
                    break;
                case 3:
                    b.d(sharedPreferences);
                    b.h();
                    return;
                default:
                    return;
            }
            b.h();
        }
    };
    private static Context g;

    public static void a(@NonNull Context context) {
        g = context;
        sg.bigo.ads.common.x.a.a(context.getPackageName(), f);
    }

    public static void a(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return;
        }
        try {
            a = sharedPreferences.getString("IABTCF_PurposeConsents", kf.b.ANONYMOUS_REGION_ID);
        } catch (Exception unused) {
            a = kf.b.ANONYMOUS_REGION_ID;
        }
    }

    public static boolean a() {
        return g != null;
    }

    public static String b() {
        if (q.a(a) && a()) {
            a = sg.bigo.ads.common.x.a.e(g.getPackageName());
        }
        return a;
    }

    public static String b(Context context) {
        return (context == null || !sg.bigo.ads.common.x.b.a()) ? a : sg.bigo.ads.common.x.a.e(context.getPackageName());
    }

    public static void b(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null || sharedPreferences.getAll() == null) {
            return;
        }
        Object obj = sharedPreferences.getAll().get(z3.IAB_TCF_GDPR_APPLIES);
        if (obj instanceof Integer) {
            b = ((Integer) obj).intValue();
        } else if (obj instanceof String) {
            try {
                b = Integer.parseInt((String) obj);
            } catch (Exception unused) {
                b = 0;
            }
        }
    }

    public static int c() {
        if (g == null || !sg.bigo.ads.common.x.b.a()) {
            return b;
        }
        b = e(g) ? sg.bigo.ads.common.x.a.g(g.getPackageName()) : -1;
        return b;
    }

    public static int c(Context context) {
        return (context == null || !sg.bigo.ads.common.x.b.a()) ? b : sg.bigo.ads.common.x.a.g(context.getPackageName());
    }

    public static void c(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return;
        }
        try {
            c = sharedPreferences.getString("IABTCF_PurposeLegitimateInterests", kf.b.ANONYMOUS_REGION_ID);
        } catch (Exception unused) {
            c = kf.b.ANONYMOUS_REGION_ID;
        }
    }

    public static String d() {
        if (q.a(c) && a()) {
            c = sg.bigo.ads.common.x.a.h(g.getPackageName());
        }
        return c;
    }

    public static String d(Context context) {
        return (context == null || !sg.bigo.ads.common.x.b.a()) ? c : sg.bigo.ads.common.x.a.h(context.getPackageName());
    }

    public static void d(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return;
        }
        try {
            d = sharedPreferences.getString(z3.IAB_TCF_TC_STRING, kf.b.ANONYMOUS_REGION_ID);
        } catch (Exception unused) {
            d = kf.b.ANONYMOUS_REGION_ID;
        }
    }

    public static String e() {
        if (q.a(d) && a()) {
            d = sg.bigo.ads.common.x.a.f(g.getPackageName());
        }
        return d;
    }

    public static boolean e(Context context) {
        if (context == null || !sg.bigo.ads.common.x.b.a()) {
            return false;
        }
        return sg.bigo.ads.common.x.a.a(context.getPackageName() + "_preferences", z3.IAB_TCF_GDPR_APPLIES);
    }

    public static boolean f() {
        return e;
    }

    public static void g() {
        e = false;
    }

    public static /* synthetic */ boolean h() {
        e = true;
        return true;
    }
}
