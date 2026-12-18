package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class yd {
    public final WeakHashMap a;
    public final sd b;
    public final Handler c;
    public final byte d;
    public final f5 e;
    public final int f;
    public final ArrayList g;
    public long h;
    public final AtomicBoolean i;
    public ud j;
    public final ih.h k;
    public final ih.h l;
    public boolean m;

    public final void a(View view, Object obj, int i) {
        wh.p.g(view, "view");
        wh.p.g(view, "rootView");
        wh.p.g(view, "view");
        f5 f5Var = this.e;
        if (f5Var != null) {
            ((g5) f5Var).c("VisibilityTracker", "add view to tracker - minPercent - " + i + "  " + this);
        }
        vd vdVar = (vd) this.a.get(view);
        if (vdVar == null) {
            vdVar = new vd();
            this.a.put(view, vdVar);
            this.h++;
        }
        vdVar.a = i;
        long j = this.h;
        vdVar.b = j;
        vdVar.c = view;
        vdVar.d = obj;
        long j2 = this.f;
        if (j % j2 == 0) {
            long j3 = j - j2;
            for (Map.Entry entry : this.a.entrySet()) {
                View view2 = (View) entry.getKey();
                if (((vd) entry.getValue()).b < j3) {
                    this.g.add(view2);
                }
            }
            for (View view3 : this.g) {
                wh.p.d(view3);
                a(view3);
            }
            this.g.clear();
        }
        if (this.a.size() == 1) {
            f();
        }
    }

    public abstract int c();

    public abstract void d();

    public yd(sd sdVar, byte b, f5 f5Var) {
        wh.p.g(sdVar, "visibilityChecker");
        WeakHashMap weakHashMap = new WeakHashMap(10);
        Handler handler = new Handler(Looper.getMainLooper());
        this.a = weakHashMap;
        this.b = sdVar;
        this.c = handler;
        this.d = b;
        this.e = f5Var;
        this.f = 50;
        this.g = new ArrayList(50);
        this.i = new AtomicBoolean(true);
        this.k = kotlin.b.b(new wd(this));
        this.l = kotlin.b.b(new xd(this));
    }

    public void b() {
        f5 f5Var = this.e;
        if (f5Var != null) {
            ((g5) f5Var).c("VisibilityTracker", "destroy " + this);
        }
        a();
        this.j = null;
        this.i.set(true);
    }

    public void e() {
        f5 f5Var = this.e;
        if (f5Var != null) {
            ((g5) f5Var).c("VisibilityTracker", "pause " + this);
        }
        ((td) this.k.getValue()).run();
        this.c.removeCallbacksAndMessages(null);
        this.m = false;
        this.i.set(true);
    }

    public void f() {
        f5 f5Var = this.e;
        if (f5Var != null) {
            ((g5) f5Var).c("VisibilityTracker", "resume " + this);
        }
        this.i.set(false);
        g();
    }

    public final void g() {
        if (this.m || this.i.get()) {
            return;
        }
        this.m = true;
        ((ScheduledThreadPoolExecutor) m4.c.getValue()).schedule((Runnable) this.l.getValue(), c(), TimeUnit.MILLISECONDS);
    }

    public final void a(View view) {
        wh.p.g(view, "view");
        f5 f5Var = this.e;
        if (f5Var != null) {
            ((g5) f5Var).c("VisibilityTracker", "removed view from tracker " + this);
        }
        if (((vd) this.a.remove(view)) != null) {
            this.h--;
            if (this.a.isEmpty()) {
                e();
            }
        }
    }

    public final void a() {
        f5 f5Var = this.e;
        if (f5Var != null) {
            ((g5) f5Var).c("VisibilityTracker", "clear " + this);
        }
        this.a.clear();
        this.c.removeMessages(0);
        this.m = false;
    }
}
