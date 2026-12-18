package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class f0 {
    public static final a c = new a(null);
    private final u1 a;
    private final iw b;

    public static final class a {

        /* JADX INFO: renamed from: com.ironsource.f0$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0004a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[mw.values().length];
                try {
                    iArr[mw.BIDDER_SENSITIVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[mw.DEFAULT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final f0 a(u1 u1Var, iw iwVar) {
            wh.p.g(u1Var, "adUnitData");
            wh.p.g(iwVar, "waterfallInstances");
            int i = C0004a.a[(u1Var.d() ? mw.BIDDER_SENSITIVE : mw.DEFAULT).ordinal()];
            if (i == 1) {
                return new t7(u1Var, iwVar);
            }
            if (i == 2) {
                return u1Var.q() ? new st(u1Var, iwVar) : new ga(u1Var, iwVar);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final class b {
        private final List<z> a = new ArrayList();
        private final List<z> b = new ArrayList();
        private final List<z> c = new ArrayList();
        private boolean d;

        public final List<z> a() {
            return this.a;
        }

        public final void a(boolean z) {
            this.d = z;
        }

        public final List<z> b() {
            return this.b;
        }

        public final List<z> c() {
            return this.c;
        }

        public final boolean d() {
            return this.d;
        }

        public final boolean e() {
            return g() == 0;
        }

        public final boolean f() {
            return this.a.isEmpty() && this.c.isEmpty();
        }

        public final int g() {
            return this.a.size() + this.b.size() + this.c.size();
        }
    }

    public static final class c {
        private final z a;
        private final List<z> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(z zVar, List<? extends z> list) {
            wh.p.g(list, "orderedInstances");
            this.a = zVar;
            this.b = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c a(c cVar, z zVar, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                zVar = cVar.a;
            }
            if ((i & 2) != 0) {
                list = cVar.b;
            }
            return cVar.a(zVar, list);
        }

        public final c a(z zVar, List<? extends z> list) {
            wh.p.g(list, "orderedInstances");
            return new c(zVar, list);
        }

        public final z a() {
            return this.a;
        }

        public final List<z> b() {
            return this.b;
        }

        public final z c() {
            return this.a;
        }

        public final List<z> d() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return wh.p.b(this.a, cVar.a) && wh.p.b(this.b, cVar.b);
        }

        public int hashCode() {
            z zVar = this.a;
            return ((zVar == null ? 0 : zVar.hashCode()) * 31) + this.b.hashCode();
        }

        public String toString() {
            return "ShowSelection(instanceToShow=" + this.a + ", orderedInstances=" + this.b + ')';
        }
    }

    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return lh.a.a(Integer.valueOf(((z) t).h().l()), Integer.valueOf(((z) t2).h().l()));
        }
    }

    public f0(u1 u1Var, iw iwVar) {
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(iwVar, "waterfallInstances");
        this.a = u1Var;
        this.b = iwVar;
    }

    private final List<z> b() {
        return jh.b0.v0(this.b.b(), new d());
    }

    private final boolean b(z zVar, b bVar) {
        IronLog ironLog;
        StringBuilder sb;
        String str;
        List<z> listC;
        if (!zVar.u()) {
            if (!zVar.v()) {
                if (zVar.w()) {
                    IronLog.INTERNAL.verbose(zVar.d().name() + " - Instance " + zVar.p() + " still loading");
                    listC = bVar.c();
                } else if (a(zVar, this.b)) {
                    ironLog = IronLog.INTERNAL;
                    sb = new StringBuilder();
                    sb.append(zVar.d().name());
                    sb.append(" - Instance ");
                    sb.append(zVar.p());
                    str = " is not better than already loaded instances";
                } else {
                    a(zVar, bVar);
                }
                return a(bVar);
            }
            IronLog.INTERNAL.verbose(zVar.d().name() + " - Instance " + zVar.p() + " is already loaded");
            listC = bVar.b();
            listC.add(zVar);
            return a(bVar);
        }
        ironLog = IronLog.INTERNAL;
        sb = new StringBuilder();
        sb.append(zVar.d().name());
        sb.append(" - Instance ");
        sb.append(zVar.p());
        str = " is failed to load";
        sb.append(str);
        ironLog.verbose(sb.toString());
        return a(bVar);
    }

    public abstract void a(z zVar, b bVar);

    public final boolean a() {
        int i;
        List<z> listB = this.b.b();
        if ((listB instanceof Collection) && listB.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = listB.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((z) it.next()).v() && (i = i + 1) < 0) {
                    jh.s.p();
                }
            }
        }
        return i >= this.a.k();
    }

    public boolean a(b bVar) {
        wh.p.g(bVar, "loadSelection");
        return bVar.g() >= this.a.k();
    }

    public final boolean a(z zVar) {
        Object next;
        wh.p.g(zVar, l5.p);
        Iterator<T> it = b().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (!((z) next).u()) {
                return wh.p.b(next, zVar);
            }
        }
        next = null;
        return wh.p.b(next, zVar);
    }

    public boolean a(z zVar, iw iwVar) {
        wh.p.g(zVar, l5.p);
        wh.p.g(iwVar, "waterfallInstances");
        return false;
    }

    public final c c() {
        Object next;
        List<z> listB = b();
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((z) next).v()) {
                return new c((z) next, listB);
            }
        }
        next = null;
        return new c((z) next, listB);
    }

    public final b d() {
        IronLog.INTERNAL.verbose(this.a.b().a().name() + " waterfall size: " + this.b.b().size());
        b bVar = new b();
        Iterator<z> it = this.b.b().iterator();
        while (it.hasNext() && !b(it.next(), bVar)) {
        }
        return bVar;
    }
}
