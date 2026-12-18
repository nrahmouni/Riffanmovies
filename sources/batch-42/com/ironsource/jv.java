package com.ironsource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jv implements lp {
    private final m1 a;
    private final Runnable b;
    private final long c;
    private final List<kp> d;
    private final yt e;

    /* JADX WARN: Multi-variable type inference failed */
    public jv(m1 m1Var, Runnable runnable, long j, List<? extends kp> list) {
        wh.p.g(m1Var, "adTools");
        wh.p.g(runnable, "task");
        wh.p.g(list, "pauseTriggers");
        this.a = m1Var;
        this.b = runnable;
        this.c = j;
        this.d = list;
        this.e = new yt(m1Var.a(), new e00(this), j);
        for (kp kpVar : list) {
            kpVar.a(this);
            if (kpVar.d()) {
                a(kpVar.b());
            }
        }
        if (a()) {
            yt.a aVarB = this.e.b();
            List<kp> list2 = this.d;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((kp) obj).d()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                long jC = ((kp) next).c();
                do {
                    Object next2 = it.next();
                    long jC2 = ((kp) next2).c();
                    if (jC > jC2) {
                        next = next2;
                        jC = jC2;
                    }
                } while (it.hasNext());
            }
            a(((kp) next).b(), aVarB);
        }
    }

    public /* synthetic */ jv(m1 m1Var, Runnable runnable, long j, List list, int i, wh.i iVar) {
        this(m1Var, runnable, j, (i & 8) != 0 ? new ArrayList() : list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jv jvVar) {
        wh.p.g(jvVar, "this$0");
        Iterator<kp> it = jvVar.d.iterator();
        while (it.hasNext()) {
            it.next().a((lp) null);
        }
        jvVar.e.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jv jvVar, kp kpVar) {
        wh.p.g(jvVar, "this$0");
        wh.p.g(kpVar, "$pauseableTrigger");
        jvVar.a(kpVar.b());
        if (!jvVar.a() || jvVar.e.e()) {
            return;
        }
        jvVar.a(kpVar.b(), jvVar.e.b());
    }

    private final void a(String str) {
        this.a.e().h().d(str);
    }

    private final void a(String str, yt.a aVar) {
        this.a.e().h().a(str, this.c, aVar.c(), aVar.d());
    }

    private final boolean a() {
        List<kp> list = this.d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((kp) it.next()).d()) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void b() {
        c();
        this.b.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(jv jvVar) {
        wh.p.g(jvVar, "this$0");
        jvVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(jv jvVar, kp kpVar) {
        wh.p.g(jvVar, "this$0");
        wh.p.g(kpVar, "$pauseableTrigger");
        jvVar.b(kpVar.b());
        if (jvVar.a() || !jvVar.e.e()) {
            return;
        }
        jvVar.b(kpVar.b(), jvVar.e.a());
    }

    private final void b(String str) {
        this.a.e().h().e(str);
    }

    private final void b(String str, yt.a aVar) {
        this.a.e().h().b(str, this.c, aVar.c(), aVar.d());
    }

    @Override // com.ironsource.lp
    public void a(kp kpVar) {
        wh.p.g(kpVar, "pauseableTrigger");
        this.a.d(new d00(this, kpVar));
    }

    @Override // com.ironsource.lp
    public void b(kp kpVar) {
        wh.p.g(kpVar, "pauseableTrigger");
        this.a.d(new f00(this, kpVar));
    }

    public final void c() {
        this.a.d(new c00(this));
    }
}
