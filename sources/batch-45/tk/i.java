package tk;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: DateCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class i {
    public static long o = 3600;
    public String a;
    public String b;
    public SimpleDateFormat c;
    public String d;
    public SimpleDateFormat e;
    public String f;
    public String g;
    public String h;
    public long i;
    public long j;
    public int k;
    public String l;
    public Locale m;
    public DateFormatSymbols n;

    public i(String str) {
        this.i = -1L;
        this.j = -1L;
        this.k = -1;
        this.l = null;
        this.m = null;
        this.n = null;
        this.a = str;
        e(TimeZone.getDefault());
    }

    public synchronized String a(long j) {
        long j2 = j / 1000;
        long j3 = this.j;
        if (j2 >= j3 && (j3 <= 0 || j2 <= o + j3)) {
            if (j3 == j2) {
                return this.l;
            }
            Date date = new Date(j);
            long j4 = j2 / 60;
            if (this.i != j4) {
                this.i = j4;
                String str = this.e.format(date);
                this.f = str;
                int iIndexOf = str.indexOf("ss");
                this.g = this.f.substring(0, iIndexOf);
                this.h = this.f.substring(iIndexOf + 2);
            }
            this.j = j2;
            StringBuilder sb = new StringBuilder(this.f.length());
            sb.append(this.g);
            int i = (int) (j2 % 60);
            if (i < 10) {
                sb.append('0');
            }
            sb.append(i);
            sb.append(this.h);
            String string = sb.toString();
            this.l = string;
            return string;
        }
        return this.c.format(new Date(j));
    }

    public synchronized void e(TimeZone timeZone) {
        f(timeZone);
        if (this.m != null) {
            this.c = new SimpleDateFormat(this.b, this.m);
            this.e = new SimpleDateFormat(this.d, this.m);
        } else if (this.n != null) {
            this.c = new SimpleDateFormat(this.b, this.n);
            this.e = new SimpleDateFormat(this.d, this.n);
        } else {
            this.c = new SimpleDateFormat(this.b);
            this.e = new SimpleDateFormat(this.d);
        }
        this.c.setTimeZone(timeZone);
        this.e.setTimeZone(timeZone);
        this.j = -1L;
        this.i = -1L;
    }

    public final synchronized void f(TimeZone timeZone) {
        int iIndexOf = this.a.indexOf("ZZZ");
        if (iIndexOf >= 0) {
            String strSubstring = this.a.substring(0, iIndexOf);
            String strSubstring2 = this.a.substring(iIndexOf + 3);
            int rawOffset = timeZone.getRawOffset();
            StringBuilder sb = new StringBuilder(this.a.length() + 10);
            sb.append(strSubstring);
            sb.append("'");
            if (rawOffset >= 0) {
                sb.append('+');
            } else {
                rawOffset = -rawOffset;
                sb.append('-');
            }
            int i = rawOffset / 60000;
            int i2 = i / 60;
            int i3 = i % 60;
            if (i2 < 10) {
                sb.append('0');
            }
            sb.append(i2);
            if (i3 < 10) {
                sb.append('0');
            }
            sb.append(i3);
            sb.append('\'');
            sb.append(strSubstring2);
            this.b = sb.toString();
        } else {
            this.b = this.a;
        }
        d();
    }

    public int b() {
        return this.k;
    }

    public final void d() {
        if (this.b.indexOf("ss.SSS") >= 0) {
            throw new IllegalStateException("ms not supported");
        }
        int iIndexOf = this.b.indexOf("ss");
        this.d = this.b.substring(0, iIndexOf) + "'ss'" + this.b.substring(iIndexOf + 2);
    }

    public String c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.k = (int) (jCurrentTimeMillis % 1000);
        return a(jCurrentTimeMillis);
    }

    public i(String str, Locale locale) {
        this.i = -1L;
        this.j = -1L;
        this.k = -1;
        this.l = null;
        this.n = null;
        this.a = str;
        this.m = locale;
        e(TimeZone.getDefault());
    }
}
