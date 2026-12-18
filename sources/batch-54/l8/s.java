package l8;

/* JADX INFO: compiled from: ValueOf.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class s {
    public static double a(Object obj) {
        return b(obj, 0);
    }

    public static int c(Object obj) {
        return d(obj, 0);
    }

    public static double b(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        try {
            return Double.parseDouble(obj.toString().trim());
        } catch (Exception unused) {
            return i;
        }
    }

    public static int d(Object obj, int i) {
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

    public static long e(Object obj) {
        return f(obj, 0L);
    }

    public static long f(Object obj, long j4) {
        if (obj == null) {
            return j4;
        }
        try {
            String strTrim = obj.toString().trim();
            return strTrim.contains(".") ? Long.parseLong(strTrim.substring(0, strTrim.lastIndexOf("."))) : Long.parseLong(strTrim);
        } catch (Exception unused) {
            return j4;
        }
    }

    public static String g(Object obj) {
        try {
            return obj.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
