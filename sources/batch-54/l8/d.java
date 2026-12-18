package l8;

import android.annotation.SuppressLint;
import android.content.Context;
import com.luck.picture.lib.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: DateUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d {

    @SuppressLint({"SimpleDateFormat"})
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    @SuppressLint({"SimpleDateFormat"})
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy-MM");

    @SuppressLint({"SimpleDateFormat"})
    public static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static String b(long j4) {
        String str = j4 < 0 ? "-" : "";
        long jAbs = Math.abs(j4) / 1000;
        long j5 = jAbs % 60;
        long j6 = (jAbs / 60) % 60;
        long j8 = jAbs / 3600;
        return j8 > 0 ? String.format(Locale.getDefault(), "%s%d:%02d:%02d", str, Long.valueOf(j8), Long.valueOf(j6), Long.valueOf(j5)) : String.format(Locale.getDefault(), "%s%02d:%02d", str, Long.valueOf(j6), Long.valueOf(j5));
    }

    public static boolean g(long j4) {
        Date date = new Date(j4);
        SimpleDateFormat simpleDateFormat = b;
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(new Date()));
    }

    public static long i(long j4) {
        return (j4 / 1000) * 1000;
    }

    public static int a(long j4) {
        try {
            return (int) Math.abs(d() - j4);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static String c(String str) {
        return str + a.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static long d() {
        String strG = s.g(Long.valueOf(System.currentTimeMillis()));
        if (strG.length() > 10) {
            strG = strG.substring(0, 10);
        }
        return s.e(strG);
    }

    public static String e(Context context, long j4) {
        if (String.valueOf(j4).length() <= 10) {
            j4 *= 1000;
        }
        if (h(j4)) {
            return context.getString(R.string.ps_current_week);
        }
        if (g(j4)) {
            return context.getString(R.string.ps_current_month);
        }
        return b.format(Long.valueOf(j4));
    }

    public static String f(long j4) {
        if (String.valueOf(j4).length() <= 10) {
            j4 *= 1000;
        }
        return c.format(Long.valueOf(j4));
    }

    public static boolean h(long j4) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(3);
        calendar.setTime(new Date(j4));
        if (calendar.get(3) == i) {
            return true;
        }
        return false;
    }
}
