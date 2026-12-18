package nk;

import java.io.IOException;
import java.util.Collection;
import javax.servlet.ServletException;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;

/* JADX INFO: compiled from: Server.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class p extends pk.g implements tk.b {
    public static final vk.c B = vk.b.a(p.class);
    public static final String C;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public al.d f24r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f[] f25s;
    public s t;
    public boolean x;
    public final uk.c p = new uk.c();
    public final tk.c q = new tk.c();
    public boolean u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f26v = false;
    public int w = 0;
    public boolean y = false;
    public boolean z = false;
    public boolean A = false;

    /* JADX INFO: compiled from: Server.java */
    public interface a extends i {
        void t(boolean z);
    }

    static {
        if (p.class.getPackage() == null || !"Eclipse.org - Jetty".equals(p.class.getPackage().getImplementationVendor()) || p.class.getPackage().getImplementationVersion() == null) {
            C = System.getProperty("jetty.version", "8.y.z-SNAPSHOT");
        } else {
            C = p.class.getPackage().getImplementationVersion();
        }
    }

    public static String K0() {
        return C;
    }

    public f[] D0() {
        return this.f25s;
    }

    public uk.c E0() {
        return this.p;
    }

    public boolean F0() {
        return this.f26v;
    }

    public boolean G0() {
        return this.u;
    }

    public s H0() {
        return this.t;
    }

    public boolean I0() {
        return this.x;
    }

    public al.d J0() {
        return this.f24r;
    }

    public boolean N0() {
        return this.y;
    }

    public boolean O0() {
        return this.z;
    }

    public boolean P0() {
        return this.A;
    }

    public void R0(f[] fVarArr) {
        if (fVarArr != null) {
            for (f fVar : fVarArr) {
                fVar.d(this);
            }
        }
        this.p.update(this, this.f25s, fVarArr, "connector");
        this.f25s = fVarArr;
    }

    public void S0(int i) {
        this.w = i;
    }

    public void T0(s sVar) {
        s sVar2 = this.t;
        if (sVar2 != null) {
            w0(sVar2);
        }
        this.p.update(this, this.t, sVar, "sessionIdManager", false);
        this.t = sVar;
        if (sVar != null) {
            m0(sVar);
        }
    }

    public void U0(al.d dVar) {
        al.d dVar2 = this.f24r;
        if (dVar2 != null) {
            w0(dVar2);
        }
        this.p.update(this, this.f24r, dVar, "threadpool", false);
        this.f24r = dVar;
        if (dVar != null) {
            m0(dVar);
        }
    }

    public void a(String str, Object obj) {
        this.q.a(str, obj);
    }

    public Object getAttribute(String str) {
        return this.q.getAttribute(str);
    }

    public void removeAttribute(String str) {
        this.q.removeAttribute(str);
    }

    public String toString() {
        return getClass().getName() + "@" + Integer.toHexString(hashCode());
    }

    public void x() {
        this.q.x();
    }

    public p() {
        d(this);
    }

    public void C0(f fVar) {
        R0((f[]) LazyList.addToArray(D0(), fVar, f.class));
    }

    public void L0(b bVar) throws ServletException, IOException {
        String strL = bVar.w().l();
        n nVarW = bVar.w();
        o oVarB = bVar.B();
        vk.c cVar = B;
        if (cVar.f()) {
            cVar.i("REQUEST " + strL + " on " + bVar, new Object[0]);
            L(strL, nVarW, nVarW, oVarB);
            cVar.i("RESPONSE " + strL + "  " + bVar.B().w() + " handled=" + nVarW.X(), new Object[0]);
            return;
        }
        L(strL, nVarW, nVarW, oVarB);
    }

    public void M0(b bVar) throws ServletException, IOException {
        c cVarY = bVar.w().y();
        c.a aVarJ = cVarY.j();
        n nVarW = bVar.w();
        String strG = aVarJ.g();
        if (strG != null) {
            hk.n nVar = new hk.n(tk.q.a(aVarJ.h().g(), strG));
            nVarW.F0(nVar);
            nVarW.v0(null);
            nVarW.p0(nVarW.v());
            if (nVar.k() != null) {
                nVarW.Z(nVar.k());
            }
        }
        String strL = nVarW.l();
        hh.a aVar = (hh.a) cVarY.l();
        hh.c cVar = (hh.c) cVarY.getResponse();
        vk.c cVar2 = B;
        if (cVar2.f()) {
            cVar2.i("REQUEST " + strL + " on " + bVar, new Object[0]);
            L(strL, nVarW, aVar, cVar);
            cVar2.i("RESPONSE " + strL + "  " + bVar.B().w(), new Object[0]);
            return;
        }
        L(strL, nVarW, aVar, cVar);
    }

    public void Q0(f fVar) {
        R0((f[]) LazyList.removeFromArray(D0(), fVar));
    }

    @Override // pk.g, pk.a
    public void d0() throws Exception {
        int i = 0;
        if (I0()) {
            al.c.e(new uk.f[]{this});
        }
        u.q().r();
        vk.c cVar = B;
        StringBuilder sb = new StringBuilder();
        sb.append("jetty-");
        String str = C;
        sb.append(str);
        cVar.k(sb.toString(), new Object[0]);
        org.eclipse.jetty.http.b.I(str);
        MultiException multiException = new MultiException();
        if (this.f24r == null) {
            U0(new al.b());
        }
        try {
            super.d0();
        } catch (Throwable th) {
            multiException.add(th);
        }
        if (this.f25s != null && multiException.size() == 0) {
            while (true) {
                f[] fVarArr = this.f25s;
                if (i >= fVarArr.length) {
                    break;
                }
                try {
                    fVarArr[i].start();
                } catch (Throwable th2) {
                    multiException.add(th2);
                }
                i++;
            }
        }
        if (N0()) {
            r0();
        }
        multiException.ifExceptionThrow();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0085 */
    /* JADX WARN: Code duplicated, block: B:53:? */
    @Override // pk.g, pk.a
    public void e0() throws Exception {
        if (O0()) {
            r0();
        }
        MultiException multiException = new MultiException();
        if (this.w > 0) {
            f[] fVarArr = this.f25s;
            if (fVarArr != null) {
                int length = fVarArr.length;
                while (true) {
                    int i = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    B.k("Graceful shutdown {}", new Object[]{this.f25s[i]});
                    try {
                        this.f25s[i].close();
                    } catch (Throwable th) {
                        multiException.add(th);
                    }
                    length = i;
                }
            }
            for (i iVar : V(a.class)) {
                a aVar = (a) iVar;
                B.k("Graceful shutdown {}", new Object[]{aVar});
                aVar.t(true);
            }
            Thread.sleep(this.w);
        }
        f[] fVarArr2 = this.f25s;
        try {
            if (fVarArr2 != null) {
                int length2 = fVarArr2.length;
                while (true) {
                    int i2 = length2 - 1;
                    if (length2 <= 0) {
                        break;
                    }
                    try {
                        this.f25s[i2].stop();
                    } catch (Throwable th2) {
                        multiException.add(th2);
                    }
                    length2 = i2;
                }
                super.e0();
                multiException.ifExceptionThrow();
                if (I0()) {
                    al.c.a(this);
                }
            }
            super.e0();
        } catch (Throwable th3) {
            multiException.add(th3);
        }
        multiException.ifExceptionThrow();
        if (I0()) {
            al.c.a(this);
        }
    }

    public boolean m0(Object obj) {
        if (super.m0(obj)) {
            this.p.b(obj);
            return true;
        }
        return false;
    }

    public boolean w0(Object obj) {
        if (super.w0(obj)) {
            this.p.d(obj);
            return true;
        }
        return false;
    }

    @Override // pk.b
    public void z(Appendable appendable, String str) throws IOException {
        s0(appendable);
        uk.b.p0(appendable, str, new Collection[]{tk.p.a(P()), u0(), tk.p.a(this.f25s)});
    }
}
