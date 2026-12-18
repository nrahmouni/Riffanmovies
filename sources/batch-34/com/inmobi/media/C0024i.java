package com.inmobi.media;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.inmobi.media.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0024i {
    public int b;
    public String c;
    public String d;
    public long g;
    public long h;
    public final int a = new Random().nextInt() & Integer.MAX_VALUE;
    public final long e = System.currentTimeMillis();
    public final long f = System.currentTimeMillis();

    public final C0024i a(String str, String str2, m9 m9Var, int i, long j) {
        List list;
        boolean z;
        long j2;
        boolean z2;
        long j3;
        long j4;
        long j5;
        int i2;
        String[] strArr;
        int i3;
        wh.p.g(str, com.ironsource.a9.h.H);
        wh.p.g(str2, "locationOnDisk");
        wh.p.g(m9Var, "response");
        Map map = m9Var.e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list2 = map != null ? (List) map.get("Date") : null;
        int i4 = 0;
        long jA = (list2 == null || list2.isEmpty()) ? 0L : a((String) list2.get(0));
        List list3 = map != null ? (List) map.get("Cache-Control") : null;
        int i5 = 1;
        if (list3 == null || list3.isEmpty()) {
            list = null;
            z = false;
            j2 = 0;
            z2 = false;
            j3 = 0;
        } else {
            String[] strArr2 = (String[]) fi.b0.K0((String) list3.get(0), new String[]{","}, false, 0, 6, null).toArray(new String[0]);
            int length = strArr2.length;
            int i6 = 0;
            z2 = false;
            j2 = 0;
            j3 = 0;
            while (i6 < length) {
                String str3 = strArr2[i6];
                int length2 = str3.length() - i5;
                int i7 = i4;
                int i9 = i7;
                while (true) {
                    if (i7 > length2) {
                        i2 = i5;
                        break;
                    }
                    boolean z3 = wh.p.i(str3.charAt(i9 == 0 ? i7 : length2), 32) <= 0;
                    if (i9 == 0) {
                        if (z3) {
                            i7++;
                        } else {
                            i5 = 1;
                            i9 = 1;
                        }
                    } else {
                        if (!z3) {
                            i2 = 1;
                            break;
                        }
                        length2--;
                    }
                    i5 = 1;
                }
                String strA = i7.a(length2, i2, str3, i7);
                if (wh.p.b("no-cache", strA) || wh.p.b("no-store", strA)) {
                    strArr = strArr2;
                    i3 = length;
                } else if (fi.y.O(strA, "max-age=", false, 2, null)) {
                    try {
                        String strSubstring = strA.substring(8);
                        wh.p.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                        j2 = Long.parseLong(strSubstring);
                    } catch (Exception unused) {
                        wh.p.f("j", "access$getTAG$cp(...)");
                    }
                    strArr = strArr2;
                    i3 = length;
                } else {
                    strArr = strArr2;
                    i3 = length;
                    if (fi.y.O(strA, "stale-while-revalidate=", false, 2, null)) {
                        try {
                            String strSubstring2 = strA.substring(23);
                            wh.p.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                            j3 = Long.parseLong(strSubstring2);
                        } catch (Exception unused2) {
                            wh.p.f("j", "access$getTAG$cp(...)");
                        }
                    } else if (wh.p.b("must-revalidate", strA) || wh.p.b("proxy-revalidate", strA)) {
                        z2 = true;
                    }
                }
                i6++;
                length = i3;
                strArr2 = strArr;
                i4 = 0;
                i5 = 1;
            }
            list = null;
            z = true;
        }
        List list4 = map != null ? (List) map.get("Expires") : list;
        long jA2 = (list4 == null || list4.isEmpty()) ? 0L : a((String) list4.get(0));
        if (z) {
            long j6 = 1000;
            j5 = (j2 * j6) + jCurrentTimeMillis;
            if (z2) {
                j4 = j5;
            } else {
                long j7 = (j3 * j6) + j5;
                j4 = j5;
                j5 = j7;
            }
        } else if (1 > jA || jA > jA2) {
            j4 = 0;
            j5 = 0;
        } else {
            j5 = (jA2 - jA) + jCurrentTimeMillis;
            j4 = j5;
        }
        this.c = str;
        this.d = str2;
        this.b = i;
        long j8 = (((long) 1000) * j) + jCurrentTimeMillis;
        this.g = j8;
        this.h = j4;
        this.g = Math.min(j8, j5);
        return this;
    }

    public static long a(String str) {
        try {
            Date date = new SimpleDateFormat("EEE,dd MMM yyyy HH:mm:ss z", Locale.ENGLISH).parse(str);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (ParseException e) {
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return 0L;
        }
    }
}
