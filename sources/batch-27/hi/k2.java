package hi;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class k2 {
    public static final k2 a = new k2();
    public static final ThreadLocal<a1> b = mi.h0.a(new mi.d0("ThreadLocalEventLoop"));

    public final a1 a() {
        return b.get();
    }

    public final a1 b() {
        ThreadLocal<a1> threadLocal = b;
        a1 a1Var = threadLocal.get();
        if (a1Var != null) {
            return a1Var;
        }
        a1 a1VarA = b1.a();
        threadLocal.set(a1VarA);
        return a1VarA;
    }

    public final void c() {
        b.set(null);
    }

    public final void d(a1 a1Var) {
        b.set(a1Var);
    }
}
