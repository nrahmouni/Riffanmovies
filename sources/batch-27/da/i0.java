package da;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: TimeUtil.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class i0 {
    public static final i0 a = new i0();
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    public static final ThreadLocal<SimpleDateFormat> c = new a();

    /* JADX INFO: compiled from: TimeUtil.kt */
    public static final class a extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
    }

    public static final String d(long j, long j2) {
        int i = (int) ((j * 100.0f) / j2);
        StringBuilder sb = new StringBuilder();
        wh.v vVar = wh.v.a;
        String str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        wh.p.f(str, "format(...)");
        sb.append(str);
        sb.append('%');
        return sb.toString();
    }

    public static final long a(String str, String str2) {
        try {
            ThreadLocal<SimpleDateFormat> threadLocal = c;
            return threadLocal.get().parse(str2).getTime() - threadLocal.get().parse(str).getTime();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static final String b(long j) {
        int i = (int) (j / ((long) 1000));
        int i2 = i % 60;
        int i3 = (i / 60) % 60;
        int i5 = i / 3600;
        if (i5 > 0) {
            wh.v vVar = wh.v.a;
            String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i3), Integer.valueOf(i2)}, 3));
            wh.p.f(str, "format(...)");
            return str;
        }
        wh.v vVar2 = wh.v.a;
        String str2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i2)}, 2));
        wh.p.f(str2, "format(...)");
        return str2;
    }

    public static final String c() {
        String str = c.get().format(Calendar.getInstance().getTime());
        wh.p.f(str, "format(...)");
        return str;
    }
}
