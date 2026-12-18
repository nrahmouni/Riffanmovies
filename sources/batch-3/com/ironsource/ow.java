package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.p7;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ow<Smash extends p7<?>> {
    private final t0 a;

    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return lh.a.a(Integer.valueOf(((p7) t).i().l()), Integer.valueOf(((p7) t2).i().l()));
        }
    }

    public ow(t0 t0Var) {
        wh.p.g(t0Var, "managerData");
        this.a = t0Var;
    }

    public final boolean a(p7<?> p7Var, List<? extends Smash> list) {
        Object next;
        wh.p.g(p7Var, "smash");
        wh.p.g(list, "waterfall");
        Iterator<T> it = b(list).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (!((p7) next).x()) {
                return wh.p.b(next, p7Var);
            }
        }
        next = null;
        return wh.p.b(next, p7Var);
    }

    public final boolean a(List<? extends Smash> list) {
        int i;
        wh.p.g(list, "waterfall");
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((p7) it.next()).y() && (i = i + 1) < 0) {
                    jh.s.p();
                }
            }
        }
        return i >= this.a.i();
    }

    public final List<Smash> b(List<? extends Smash> list) {
        wh.p.g(list, "waterfall");
        return jh.b0.v0(list, new a());
    }

    public final Smash c(List<? extends Smash> list) {
        Object next;
        wh.p.g(list, "waterfall");
        Iterator<T> it = b(list).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((p7) next).B()) {
                return (Smash) next;
            }
        }
        next = null;
        return (Smash) next;
    }

    public final pw<Smash> d(List<? extends Smash> list) {
        wh.p.g(list, "waterfall");
        IronLog.INTERNAL.verbose(this.a.b().name() + " waterfall size: " + list.size());
        qw qwVarA = qw.g.a(this.a.c() ? mw.b : mw.a, this.a.i(), this.a.m(), list);
        Iterator<? extends Smash> it = list.iterator();
        while (it.hasNext()) {
            qwVarA.d(it.next());
            if (qwVarA.e()) {
                return new pw<>(qwVarA);
            }
        }
        return new pw<>(qwVarA);
    }
}
