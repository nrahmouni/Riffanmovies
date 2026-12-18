package com.inmobi.media;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g4 {
    public final e4 a;
    public final O9 b;
    public final Fa c;
    public final String d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final LinkedList g;
    public ScheduledExecutorService h;
    public d4 i;

    public final void a(long j, boolean z) {
        if (this.g.contains("default")) {
            return;
        }
        this.g.add("default");
        if (this.h == null) {
            String str = this.d;
            wh.p.f(str, "TAG");
            this.h = Executors.newSingleThreadScheduledExecutor(new p5(str));
        }
        wh.p.f(this.d, "TAG");
        ScheduledExecutorService scheduledExecutorService = this.h;
        if (scheduledExecutorService != null) {
            z6.d5 d5Var = new z6.d5(this, null, z);
            d4 d4Var = this.i;
            e4 e4Var = this.a;
            e4Var.getClass();
            Context contextD = Kb.d();
            long j2 = -1;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6 e6VarA = d6.a(contextD, "batch_processing_info");
                String strConcat = e4Var.a.concat("_last_batch_process");
                wh.p.g(strConcat, com.ironsource.a9.h.W);
                j2 = e6VarA.a.getLong(strConcat, -1L);
            }
            if (((int) j2) == -1) {
                this.a.a(System.currentTimeMillis());
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            scheduledExecutorService.scheduleAtFixedRate(d5Var, Math.max(0L, (timeUnit.toSeconds(j2) + (d4Var != null ? d4Var.c : 0L)) - timeUnit.toSeconds(System.currentTimeMillis())), j, TimeUnit.SECONDS);
        }
    }

    public g4(e4 e4Var, O9 o9, d4 d4Var, Fa fa) {
        wh.p.g(e4Var, "mEventDao");
        wh.p.g(o9, "mPayloadProvider");
        wh.p.g(d4Var, "eventConfig");
        this.a = e4Var;
        this.b = o9;
        this.c = fa;
        this.d = g4.class.getSimpleName();
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new LinkedList();
        this.i = d4Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:34:0x00de */
    public static final void a(g4 g4Var, Kc kc, boolean z) {
        int i;
        long j;
        boolean z2;
        boolean z3;
        f4 f4VarA;
        wh.p.g(g4Var, "this$0");
        d4 d4Var = g4Var.i;
        if (g4Var.f.get() || g4Var.e.get() || d4Var == null) {
            return;
        }
        wh.p.f(g4Var.d, "TAG");
        e4 e4Var = g4Var.a;
        long j2 = d4Var.b;
        e4Var.getClass();
        e4Var.a("ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (j2 * ((long) 1000)))});
        wh.p.f("e4", "TAG");
        e4 e4Var2 = g4Var.a;
        e4Var2.getClass();
        int iA = R1.a((R1) e4Var2);
        int iP = E3.a.p();
        d4 d4Var2 = g4Var.i;
        if (d4Var2 == null) {
            i = 0;
        } else if (iP == 0 || iP != 1) {
            i = d4Var2.g;
        } else {
            i = d4Var2.e;
        }
        if (d4Var2 == null) {
            j = 0;
        } else if (iP == 0 || iP != 1) {
            j = d4Var2.j;
        } else {
            j = d4Var2.i;
        }
        e4 e4Var3 = g4Var.a;
        long j3 = d4Var.d;
        ArrayList arrayListB = e4Var3.b(1);
        if (arrayListB.isEmpty()) {
            z2 = false;
        } else {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = arrayListB.get(0);
            wh.p.d(obj);
            if (timeUnit.toSeconds(jCurrentTimeMillis - ((S1) obj).b) > j3) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        e4 e4Var4 = g4Var.a;
        long j4 = d4Var.c;
        long j5 = d4Var.d;
        e4Var4.getClass();
        wh.p.f("e4", "TAG");
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        long seconds = timeUnit2.toSeconds(System.currentTimeMillis()) + j4;
        ArrayList arrayListB2 = e4Var4.b(1);
        if (arrayListB2.isEmpty()) {
            z3 = false;
        } else {
            Object obj2 = arrayListB2.get(0);
            wh.p.d(obj2);
            if (seconds - timeUnit2.toSeconds(((S1) obj2).b) >= j5) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if ((i <= iA || z2 || z3) && (f4VarA = g4Var.b.a()) != null) {
            g4Var.e.set(true);
            ih.h hVar = i4.a;
            String str = d4Var.k;
            int i2 = 1 + d4Var.a;
            wh.p.g(f4VarA, "payload");
            wh.p.g(g4Var, "listener");
            i4.a(f4VarA, str, i2, i2, j, kc, g4Var, z);
        }
    }

    public final void a(f4 f4Var, boolean z) {
        wh.p.g(f4Var, "eventPayload");
        wh.p.f(this.d, "TAG");
        f4Var.getClass();
        this.a.a(System.currentTimeMillis());
        if (this.c != null) {
            ArrayList arrayList = f4Var.a;
            wh.p.g(arrayList, "eventIds");
            Integer num = nc.c;
            if (num != null && arrayList.contains(Integer.valueOf(num.intValue()))) {
                nc.c = null;
            }
        }
        this.e.set(false);
    }
}
