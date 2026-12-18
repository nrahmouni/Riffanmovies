package qc;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Pattern;
import okio.Segment;

/* JADX INFO: compiled from: RomUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c {
    public static final String[] a = {"samsung"};
    public static Integer b;

    public static String d() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.code").getInputStream()), Segment.SHARE_MINIMUM);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return line;
            } catch (IOException unused) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            bufferedReader = null;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    public static boolean e() {
        return true;
    }

    public static int i(Object obj) {
        return j(obj, 0);
    }

    public static int a() {
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.contains("Flyme")) {
            return 0;
        }
        return h(str.replaceAll("Flyme", "").replaceAll("OS", "").replaceAll(" ", "").substring(0, 1));
    }

    public static int b() {
        Integer num = b;
        if (num != null) {
            return num.intValue();
        }
        if (g()) {
            Integer num2 = 1;
            b = num2;
            return num2.intValue();
        }
        if (f()) {
            Integer num3 = 2;
            b = num3;
            return num3.intValue();
        }
        if (e()) {
            Integer num4 = 3;
            b = num4;
            return num4.intValue();
        }
        Integer num5 = 4;
        b = num5;
        return num5.intValue();
    }

    public static int h(String str) {
        if (Pattern.compile("^[-\\+]?[\\d]+$").matcher(str).matches()) {
            return i(str);
        }
        return 0;
    }

    public static int j(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        try {
            String strTrim = obj.toString().trim();
            return strTrim.contains(".") ? Integer.parseInt(strTrim.substring(0, strTrim.lastIndexOf("."))) : Integer.parseInt(strTrim);
        } catch (Exception unused) {
            return i;
        }
    }

    public static int c() throws Throwable {
        String strD = d();
        if (!TextUtils.isEmpty(strD)) {
            try {
                return i(strD);
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    public static boolean f() {
        if (a() >= 4) {
            return true;
        }
        return false;
    }

    public static boolean g() throws Throwable {
        String strD = d();
        if (!TextUtils.isEmpty(strD)) {
            try {
                if (i(strD) >= 4) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }
}
