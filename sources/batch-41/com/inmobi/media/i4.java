package com.inmobi.media;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class i4 {
    public static final ih.h a = kotlin.b.b(h4.a);

    public static final void a(l9 l9Var, g4 g4Var, f4 f4Var, int i, String str, int i2, long j, Kc kc, boolean z) {
        wh.p.g(l9Var, "$request");
        wh.p.g(g4Var, "$listener");
        wh.p.g(f4Var, "$eventPayload");
        wh.p.g(l9Var, "mRequest");
        m9 m9VarB = l9Var.b();
        if (m9VarB.b()) {
            boolean z2 = p9.a;
            i9 i9Var = m9VarB.c;
            c4 c4Var = i9Var != null ? i9Var.a : null;
            if (p9.a && (c4Var == c4.q || c4Var == c4.p || c4Var == c4.o || c4Var == c4.n || c4Var == c4.r)) {
                g4Var.a(f4Var, false);
                return;
            } else {
                if (i <= 1) {
                    g4Var.a(f4Var, true);
                    return;
                }
                wh.p.f("i4", "TAG");
                m9VarB.a();
                a(f4Var, str, i2, i - 1, j, kc, g4Var, z);
                return;
            }
        }
        g4Var.getClass();
        wh.p.g(f4Var, "eventPayload");
        wh.p.f(g4Var.d, "TAG");
        g4Var.a.a(f4Var.a);
        g4Var.a.a(System.currentTimeMillis());
        if (g4Var.c != null) {
            ArrayList arrayList = f4Var.a;
            wh.p.g(arrayList, "eventIds");
            Integer num = nc.c;
            if (num != null && arrayList.contains(Integer.valueOf(num.intValue()))) {
                nc.b = 0;
                e6 e6Var = nc.a;
                if (e6Var != null) {
                    e6.a(e6Var, "count", 0, false, 4, (Object) null);
                }
                nc.c = null;
            }
        }
        g4Var.e.set(false);
    }

    public static void a(f4 f4Var, String str, int i, int i2, long j, Kc kc, g4 g4Var, boolean z) {
        long j2;
        HashMap mapJ;
        HashMap map;
        wh.p.f("i4", "TAG");
        if (p9.a(false) == null && Kb.m()) {
            l9 l9Var = new l9("POST", str, kc, false, (f5) null, (String) null, 104);
            HashMap mapJ2 = kotlin.collections.a.j(new Pair[]{ih.i.a("payload", f4Var.b)});
            if (mapJ2 != null && (map = l9Var.k) != null) {
                map.putAll(mapJ2);
            }
            int i3 = i - i2;
            if (i3 > 0 && (mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("X-im-retry-count", String.valueOf(i3))})) != null) {
                l9Var.i.putAll(mapJ);
            }
            l9Var.x = false;
            l9Var.t = false;
            l9Var.u = false;
            if (z) {
                long jPow = i2 != i ? ((long) Math.pow(2.0d, i3)) * j : 0L;
                j2 = jPow;
                Object value = a.getValue();
                wh.p.f(value, "getValue(...)");
                ((ScheduledExecutorService) value).schedule(new z6.l5(l9Var, g4Var, f4Var, i2, str, i, j, kc, z), j2, TimeUnit.SECONDS);
                return;
            }
            if (i2 != i) {
                j2 = j;
            }
            Object value2 = a.getValue();
            wh.p.f(value2, "getValue(...)");
            ((ScheduledExecutorService) value2).schedule(new z6.l5(l9Var, g4Var, f4Var, i2, str, i, j, kc, z), j2, TimeUnit.SECONDS);
            return;
            j2 = jPow;
            Object value3 = a.getValue();
            wh.p.f(value3, "getValue(...)");
            ((ScheduledExecutorService) value3).schedule(new z6.l5(l9Var, g4Var, f4Var, i2, str, i, j, kc, z), j2, TimeUnit.SECONDS);
            return;
        }
        wh.p.f("i4", "TAG");
        g4Var.a(f4Var, false);
    }
}
