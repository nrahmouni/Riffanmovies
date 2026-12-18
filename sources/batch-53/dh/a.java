package dh;

import fg.s;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    public static final s a = bh.a.h(new h());
    public static final s b = bh.a.e(new b());
    public static final s c = bh.a.f(new c());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f73d = xg.g.f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f74e = bh.a.g(new f());

    /* JADX INFO: renamed from: dh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class C0002a {
        public static final s a = new xg.a();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class b implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return C0002a.a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class c implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return d.a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class d {
        public static final s a = new xg.c();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class e {
        public static final s a = new xg.d();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class f implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return e.a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class g {
        public static final s a = new io.reactivex.internal.schedulers.b();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class h implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return g.a;
        }
    }

    public static s a() {
        return bh.a.r(b);
    }

    public static s b() {
        return bh.a.t(c);
    }

    public static s c() {
        return f73d;
    }
}
