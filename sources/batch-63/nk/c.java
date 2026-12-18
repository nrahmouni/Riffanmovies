package nk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.eclipse.jetty.continuation.ContinuationThrowable;

/* JADX INFO: compiled from: AsyncContinuation.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c implements gh.a, gk.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final vk.c f18n = vk.b.a(c.class);
    public static final ContinuationThrowable o = new ContinuationThrowable();
    public nk.b a;
    public List<gh.c> b;
    public List<gh.c> c;
    public List<gk.b> d;
    public boolean g;
    public boolean h;
    public volatile boolean i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f20k;
    public volatile long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f21m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f19j = 30000L;
    public int e = 0;
    public boolean f = true;

    /* JADX INFO: compiled from: AsyncContinuation.java */
    public class a extends gh.b {
        public final gh.k e;
        public gh.k f;
        public String g;
        public al.e.a h;

        public a(gh.k kVar, gh.p pVar, gh.t tVar) {
            super(c.this, pVar, tVar);
            this.h = c.this.new b();
            this.e = kVar;
            n nVarW = c.this.a.w();
            if (nVarW.getAttribute("javax.servlet.async.request_uri") == null) {
                String str = (String) nVarW.getAttribute("javax.servlet.forward.request_uri");
                if (str != null) {
                    nVarW.a("javax.servlet.async.request_uri", str);
                    nVarW.a("javax.servlet.async.context_path", nVarW.getAttribute("javax.servlet.forward.context_path"));
                    nVarW.a("javax.servlet.async.servlet_path", nVarW.getAttribute("javax.servlet.forward.servlet_path"));
                    nVarW.a("javax.servlet.async.path_info", nVarW.getAttribute("javax.servlet.forward.path_info"));
                    nVarW.a("javax.servlet.async.query_string", nVarW.getAttribute("javax.servlet.forward.query_string"));
                    return;
                }
                nVarW.a("javax.servlet.async.request_uri", nVarW.v());
                nVarW.a("javax.servlet.async.context_path", nVarW.g());
                nVarW.a("javax.servlet.async.servlet_path", nVarW.t());
                nVarW.a("javax.servlet.async.path_info", nVarW.l());
                nVarW.a("javax.servlet.async.query_string", nVarW.e());
            }
        }

        public String g() {
            return this.g;
        }

        public gh.k h() {
            gh.k kVar = this.f;
            return kVar == null ? this.e : kVar;
        }

        public void i(String str) {
            this.g = str;
        }
    }

    /* JADX INFO: compiled from: AsyncContinuation.java */
    public class b extends al.e.a implements Runnable {
        public b() {
        }

        public void f() {
            c.this.i();
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.i();
        }
    }

    public boolean A() {
        synchronized (this) {
            int i = this.e;
            if (i == 0) {
                throw new IllegalStateException(m());
            }
            if (i != 1) {
                if (i == 2) {
                    this.f = false;
                    this.e = 4;
                    x();
                    int i2 = this.e;
                    if (i2 == 4) {
                        return true;
                    }
                    if (i2 == 7) {
                        this.e = 8;
                        return true;
                    }
                    this.f = false;
                    this.e = 6;
                    return false;
                }
                if (i == 3) {
                    this.f = false;
                    this.e = 6;
                    return false;
                }
                if (i != 6) {
                    if (i != 7) {
                        throw new IllegalStateException(m());
                    }
                    this.f = false;
                    this.e = 8;
                    return true;
                }
            }
            this.e = 8;
            return true;
        }
    }

    public void a(long j2) {
        synchronized (this) {
            this.f19j = j2;
        }
    }

    public void b(gh.c cVar) {
        synchronized (this) {
            if (this.c == null) {
                this.c = new ArrayList();
            }
            this.c.add(cVar);
        }
    }

    public void c() {
        synchronized (this) {
            d();
            this.d = null;
        }
    }

    public void complete() {
        synchronized (this) {
            int i = this.e;
            if (i != 1) {
                if (i == 2) {
                    this.e = 7;
                    return;
                }
                if (i == 4) {
                    this.e = 7;
                    boolean z = !this.h;
                    if (z) {
                        d();
                        w();
                        return;
                    }
                    return;
                }
                if (i != 6) {
                    throw new IllegalStateException(m());
                }
            }
            throw new IllegalStateException(m());
        }
    }

    public void e() {
        synchronized (this) {
            int i = this.e;
            if (i == 2) {
                this.e = 3;
                this.g = true;
                return;
            }
            if (i != 4) {
                if (i != 5) {
                    throw new IllegalStateException(m());
                }
                return;
            }
            boolean z = !this.h;
            this.e = 5;
            this.g = true;
            if (z) {
                d();
                w();
            }
        }
    }

    public void f(Throwable th) {
        List<gk.b> list;
        List<gh.c> list2;
        synchronized (this) {
            if (this.e != 8) {
                throw new IllegalStateException(m());
            }
            this.e = 9;
            list = this.d;
            list2 = this.c;
        }
        if (list2 != null) {
            for (gh.c cVar : list2) {
                try {
                    if (th != null) {
                        this.f20k.a().a("javax.servlet.error.exception", th);
                        this.f20k.a().a("javax.servlet.error.message", th.getMessage());
                        cVar.d(this.f20k);
                    } else {
                        cVar.n(this.f20k);
                    }
                } catch (Exception e) {
                    f18n.e(e);
                }
            }
        }
        if (list != null) {
            Iterator<gk.b> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().y(this);
                } catch (Exception e2) {
                    f18n.e(e2);
                }
            }
        }
    }

    public final void g(gh.k kVar, gh.p pVar, gh.t tVar) {
        synchronized (this) {
            int i = this.e;
            if (i != 1 && i != 6) {
                throw new IllegalStateException(m());
            }
            this.g = false;
            this.h = false;
            a aVar = this.f20k;
            if (aVar != null && pVar == aVar.a() && tVar == this.f20k.b() && kVar == this.f20k.h()) {
                this.f20k.f = null;
                this.f20k.g = null;
            } else {
                this.f20k = new a(kVar, pVar, tVar);
            }
            this.e = 2;
            List<gh.c> list = this.b;
            this.b = this.c;
            this.c = list;
            if (list != null) {
                list.clear();
            }
        }
        List<gh.c> list2 = this.b;
        if (list2 != null) {
            Iterator<gh.c> it = list2.iterator();
            while (it.hasNext()) {
                try {
                    it.next().w(this.f20k);
                } catch (Exception e) {
                    f18n.e(e);
                }
            }
        }
    }

    public void h() {
        synchronized (this) {
            int i = this.e;
            if (i == 2 || i == 3) {
                this.e = 7;
                this.g = false;
            } else if (i != 7) {
                throw new IllegalStateException(m());
            }
        }
    }

    public void i() {
        synchronized (this) {
            int i = this.e;
            if (i == 2 || i == 4) {
                List<gk.b> list = this.d;
                List<gh.c> list2 = this.c;
                this.h = true;
                if (list2 != null) {
                    Iterator<gh.c> it = list2.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().x(this.f20k);
                        } catch (Exception e) {
                            f18n.a(e);
                            this.a.w().a("javax.servlet.error.exception", e);
                        }
                    }
                }
                if (list != null) {
                    Iterator<gk.b> it2 = list.iterator();
                    while (it2.hasNext()) {
                        try {
                            it2.next().F(this);
                        } catch (Exception e2) {
                            f18n.e(e2);
                        }
                    }
                }
                synchronized (this) {
                    int i2 = this.e;
                    if (i2 == 2 || i2 == 4) {
                        e();
                    } else if (!this.f21m) {
                        this.h = false;
                    }
                }
                w();
            }
        }
    }

    public a j() {
        a aVar;
        synchronized (this) {
            aVar = this.f20k;
        }
        return aVar;
    }

    public String m() {
        String str;
        String string;
        synchronized (this) {
            StringBuilder sb = new StringBuilder();
            int i = this.e;
            if (i == 0) {
                str = "IDLE";
            } else if (i == 1) {
                str = "DISPATCHED";
            } else if (i == 2) {
                str = "ASYNCSTARTED";
            } else if (i == 4) {
                str = "ASYNCWAIT";
            } else if (i == 3) {
                str = "REDISPATCHING";
            } else if (i == 5) {
                str = "REDISPATCH";
            } else if (i == 6) {
                str = "REDISPATCHED";
            } else if (i == 7) {
                str = "COMPLETING";
            } else if (i == 8) {
                str = "UNCOMPLETED";
            } else if (i == 9) {
                str = "COMPLETE";
            } else {
                str = "UNKNOWN?" + this.e;
            }
            sb.append(str);
            sb.append(this.f ? ",initial" : kf.b.ANONYMOUS_REGION_ID);
            sb.append(this.g ? ",resumed" : kf.b.ANONYMOUS_REGION_ID);
            sb.append(this.h ? ",expired" : kf.b.ANONYMOUS_REGION_ID);
            string = sb.toString();
        }
        return string;
    }

    public boolean n() {
        synchronized (this) {
            this.f21m = false;
            int i = this.e;
            if (i != 0) {
                if (i == 7) {
                    this.e = 8;
                    return false;
                }
                if (i == 4) {
                    return false;
                }
                if (i != 5) {
                    throw new IllegalStateException(m());
                }
                this.e = 6;
                return true;
            }
            this.f = true;
            this.e = 1;
            List<gh.c> list = this.b;
            if (list != null) {
                list.clear();
            }
            List<gh.c> list2 = this.c;
            if (list2 != null) {
                list2.clear();
            } else {
                this.c = this.b;
                this.b = null;
            }
            return true;
        }
    }

    public boolean o() {
        synchronized (this) {
            int i = this.e;
            return (i == 0 || i == 1 || i == 8 || i == 9) ? false : true;
        }
    }

    public boolean p() {
        synchronized (this) {
            int i = this.e;
            return i == 2 || i == 3 || i == 4 || i == 5;
        }
    }

    public boolean r() {
        boolean z;
        synchronized (this) {
            z = this.h;
        }
        return z;
    }

    public boolean s() {
        boolean z;
        synchronized (this) {
            z = this.f;
        }
        return z;
    }

    public boolean t() {
        synchronized (this) {
            int i = this.e;
            return i == 2 || i == 3 || i == 4 || i == 7;
        }
    }

    public String toString() {
        String str;
        synchronized (this) {
            str = super.toString() + "@" + m();
        }
        return str;
    }

    public boolean u() {
        boolean z;
        synchronized (this) {
            z = this.e == 8;
        }
        return z;
    }

    public void v() {
        synchronized (this) {
            int i = this.e;
            if (i == 1 || i == 6) {
                throw new IllegalStateException(m());
            }
            this.e = 0;
            this.f = true;
            this.g = false;
            this.h = false;
            this.i = false;
            d();
            this.f19j = 30000L;
            this.d = null;
        }
    }

    public void y(nk.b bVar) {
        synchronized (this) {
            this.a = bVar;
        }
    }

    public void z() {
        this.i = false;
        this.f21m = false;
        g(this.a.w().getServletContext(), this.a.w(), this.a.B());
    }

    public void d() {
        ik.k kVarF = this.a.f();
        if (kVarF.g()) {
            synchronized (this) {
                this.l = 0L;
                notifyAll();
            }
        } else {
            a aVar = this.f20k;
            if (aVar != null) {
                ((ik.c) kVarF).x(aVar.h);
            }
        }
    }

    public gh.t getResponse() {
        a aVar;
        return (!this.i || (aVar = this.f20k) == null || aVar.b() == null) ? this.a.B() : this.f20k.b();
    }

    public pk.c k() {
        a aVar = this.f20k;
        if (aVar != null) {
            return ((pk.c.d) aVar.h()).b();
        }
        return null;
    }

    public gh.p l() {
        a aVar = this.f20k;
        return aVar != null ? aVar.a() : this.a.w();
    }

    public boolean q() {
        return this.f21m;
    }

    public void w() {
        ik.k kVarF = this.a.f();
        if (kVarF.g()) {
            return;
        }
        ((ik.c) kVarF).y();
    }

    public void x() {
        ik.k kVarF = this.a.f();
        if (this.f19j > 0) {
            if (!kVarF.g()) {
                ((ik.c) kVarF).d(this.f20k.h, this.f19j);
                return;
            }
            synchronized (this) {
                this.l = System.currentTimeMillis() + this.f19j;
                long jCurrentTimeMillis = this.f19j;
                while (this.l > 0 && jCurrentTimeMillis > 0 && this.a.D().isRunning()) {
                    try {
                        wait(jCurrentTimeMillis);
                    } catch (InterruptedException e) {
                        f18n.h(e);
                    }
                    jCurrentTimeMillis = this.l - System.currentTimeMillis();
                }
                if (this.l > 0 && jCurrentTimeMillis <= 0 && this.a.D().isRunning()) {
                    i();
                }
            }
        }
    }
}
