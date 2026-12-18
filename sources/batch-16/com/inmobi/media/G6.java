package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class G6 {
    public final String a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final WeakReference f;
    public final AtomicBoolean g;

    public final void a() {
        Context context = (Context) this.f.get();
        if (context != null) {
            ScheduledExecutorService scheduledExecutorService = M6.a;
            z6.c0 c0Var = new z6.c0(this, context);
            wh.p.g(c0Var, "runnable");
            M6.a.submit(c0Var);
        }
    }

    public G6(Context context, String str, long j, long j2, int i, int i2) {
        wh.p.g(context, "context");
        wh.p.g(str, "url");
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
        this.f = new WeakReference(context);
        this.g = new AtomicBoolean(false);
        a();
    }

    public static final void a(G6 g6, Context context) {
        wh.p.g(g6, "this$0");
        wh.p.g(context, "$context");
        if (g6.g.get()) {
            return;
        }
        wh.p.g(context, "context");
        if (!g6.g.get()) {
            int iA = R1.a(Db.d());
            A6 a6D = Db.d();
            a6D.getClass();
            ArrayList arrayListA = R1.a(a6D, "hasLoggerFinished=1", null, null, null, null, Integer.valueOf(iA), 30);
            F6 f6 = new F6(g6, context);
            wh.p.g(arrayListA, "<this>");
            wh.p.g(f6, "action");
            Iterator it = jh.b0.T(arrayListA).iterator();
            while (it.hasNext()) {
                f6.invoke(it.next());
            }
        }
        ScheduledExecutorService scheduledExecutorService = M6.a;
        L6.a(Db.d(), Calendar.getInstance().getTimeInMillis() - g6.c, g6.e);
    }

    public final void a(Context context, String str, z6 z6Var) {
        List<String> listH;
        String[] list;
        int i;
        if (this.g.get()) {
            return;
        }
        if (z6Var.d == 0 || System.currentTimeMillis() - z6Var.d >= this.b) {
            m9 m9VarB = new H6(str, z6Var).b();
            if (m9VarB.b() && (i = z6Var.c + 1) < this.d) {
                i9 i9Var = m9VarB.c;
                if ((i9Var != null ? i9Var.a : null) != c4.s) {
                    z6 z6Var2 = new z6(z6Var.a, z6Var.b, i, System.currentTimeMillis(), false, 0, 48);
                    Db.d().b(z6Var2);
                    ScheduledExecutorService scheduledExecutorService = M6.a;
                    long j = this.b;
                    z6.b0 b0Var = new z6.b0(this, context, str, z6Var2);
                    wh.p.g(b0Var, "runnable");
                    M6.a.schedule(b0Var, j, TimeUnit.MILLISECONDS);
                    return;
                }
            }
            N6.a(z6Var.a);
            Db.d().a(z6Var);
            Context context2 = (Context) this.f.get();
            if (context2 != null) {
                ScheduledExecutorService scheduledExecutorService2 = M6.a;
                wh.p.g(context2, "context");
                String str2 = context2.getFilesDir() + "/logging";
                wh.p.g(str2, "directoryPath");
                File file = new File(str2);
                if (!file.exists() || !file.isDirectory() || (list = file.list()) == null || (listH = jh.n.X(list)) == null) {
                    listH = jh.s.h();
                }
                for (String str3 : listH) {
                    A6 a6D = Db.d();
                    a6D.getClass();
                    wh.p.g(str3, "fileName");
                    if (R1.a(a6D, "filename=\"" + str3 + '\"', null, null, null, null, null, 62).isEmpty()) {
                        N6.a(str3);
                    }
                }
            }
        }
    }

    public static final void a(G6 g6, Context context, String str, z6 z6Var) {
        wh.p.g(g6, "this$0");
        wh.p.g(context, "$context");
        wh.p.g(str, "$url");
        wh.p.g(z6Var, "$updatedData");
        g6.a(context, str, z6Var);
    }
}
