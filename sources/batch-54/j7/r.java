package j7;

import android.app.Application;

/* JADX INFO: compiled from: FileDownloader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class r {
    public static final Object c = new Object();
    public static final Object d = new Object();
    public x a;
    public w b;

    /* JADX INFO: compiled from: FileDownloader.java */
    public static final class a {
        public static final r a = new r();
    }

    public void bindService() {
        if (f()) {
            return;
        }
        n.f().o(t7.c.a());
    }

    public j7.a b(String str) {
        return new c(str);
    }

    public w d() {
        if (this.b == null) {
            synchronized (d) {
                if (this.b == null) {
                    a0 a0Var = new a0();
                    this.b = a0Var;
                    a(a0Var);
                }
            }
        }
        return this.b;
    }

    public x e() {
        if (this.a == null) {
            synchronized (c) {
                if (this.a == null) {
                    this.a = new d0();
                }
            }
        }
        return this.a;
    }

    public static r c() {
        return a.a;
    }

    public static r7.c.a g(Application application) {
        t7.c.b(application.getApplicationContext());
        r7.c.a aVar = new r7.c.a();
        m7.a.j().o(aVar);
        return aVar;
    }

    public void a(e eVar) {
        f.e().a("event.service.connect.changed", eVar);
    }

    public boolean f() {
        return n.f().isConnected();
    }

    public void h(boolean z) {
        n.f().b(z);
    }

    public void bindService(Runnable runnable) {
        if (f()) {
            runnable.run();
        } else {
            n.f().n(t7.c.a(), runnable);
        }
    }
}
