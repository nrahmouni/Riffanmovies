package w1;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.internal.j0;
import fi.b0;
import fi.y;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o1.t;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: AppEventUtility.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g {
    public static final g a = new g();

    public static final void a() {
    }

    public static final void b() {
    }

    public static final String c(byte[] bArr) {
        p.g(bArr, "bytes");
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            byte b = bArr[i];
            i++;
            v vVar = v.a;
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            p.f(str, "java.lang.String.format(format, *args)");
            stringBuffer.append(str);
        }
        String string = stringBuffer.toString();
        p.f(string, "sb.toString()");
        return string;
    }

    public static final View e(Activity activity) {
        if (g2.a.d(g.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            g2.a.b(th, g.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006b */
    /* JADX WARN: Code duplicated, block: B:22:? */
    public static final boolean f() {
        String str = Build.FINGERPRINT;
        p.f(str, "FINGERPRINT");
        if (!y.O(str, "generic", false, 2, null)) {
            p.f(str, "FINGERPRINT");
            if (!y.O(str, "unknown", false, 2, null)) {
                String str2 = Build.MODEL;
                p.f(str2, "MODEL");
                if (!b0.U(str2, "google_sdk", false, 2, null)) {
                    p.f(str2, "MODEL");
                    if (!b0.U(str2, "Emulator", false, 2, null)) {
                        p.f(str2, "MODEL");
                        if (!b0.U(str2, "Android SDK built for x86", false, 2, null)) {
                            String str3 = Build.MANUFACTURER;
                            p.f(str3, "MANUFACTURER");
                            if (!b0.U(str3, "Genymotion", false, 2, null)) {
                                String str4 = Build.BRAND;
                                p.f(str4, "BRAND");
                                if (y.O(str4, "generic", false, 2, null)) {
                                    String str5 = Build.DEVICE;
                                    p.f(str5, "DEVICE");
                                    if (!y.O(str5, "generic", false, 2, null)) {
                                        if (p.b("google_sdk", Build.PRODUCT)) {
                                            return false;
                                        }
                                    }
                                } else if (p.b("google_sdk", Build.PRODUCT)) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static final double g(String str) {
        try {
            Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(str);
            if (!matcher.find()) {
                return 0.0d;
            }
            return NumberFormat.getNumberInstance(j0.y()).parse(matcher.group(0)).doubleValue();
        } catch (ParseException unused) {
            return 0.0d;
        }
    }

    public static final String d() {
        Context contextL = t.l();
        try {
            String str = contextL.getPackageManager().getPackageInfo(contextL.getPackageName(), 0).versionName;
            p.f(str, "{\n      val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)\n      packageInfo.versionName\n    }");
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }
}
