package ek;

import hk.k;
import hk.o;
import ik.m;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import org.eclipse.jetty.client.HttpDestination;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.EofException;

/* JADX INFO: compiled from: AbstractHttpConnection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class a extends ik.b implements uk.e {
    public static final vk.c o = vk.b.a(a.class);
    public HttpDestination d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.eclipse.jetty.http.b f52e;
    public k f;
    public boolean g;
    public int h;
    public ik.d i;
    public boolean j;
    public volatile i k;
    public i l;
    public final al.e.a m;
    public AtomicBoolean n;

    /* JADX INFO: compiled from: AbstractHttpConnection.java */
    public class b extends al.e.a {
        public b() {
        }

        public void f() {
            if (a.this.n.compareAndSet(true, false)) {
                a aVar = a.this;
                aVar.d.t(aVar);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractHttpConnection.java */
    public class c extends k.a {
        public c() {
        }

        public void f(ik.d dVar, ik.d dVar2, ik.d dVar3) throws IOException {
        }

        public void a(ik.d dVar) throws IOException {
            i iVar = a.this.k;
            if (iVar != null) {
                iVar.k().g(dVar);
            }
        }

        public void b() {
            i iVar = a.this.k;
            if (iVar == null || iVar.w() || !iVar.Y(9)) {
                return;
            }
            iVar.k().e(new EofException("early EOF"));
        }

        public void c() throws IOException {
            i iVar = a.this.k;
            if (iVar != null) {
                iVar.Y(6);
                if ("CONNECT".equalsIgnoreCase(iVar.l())) {
                    a.this.f.r(true);
                }
            }
        }

        public void d(long j) throws IOException {
            i iVar = a.this.k;
            if (iVar != null) {
                iVar.Y(7);
            }
        }

        public void e(ik.d dVar, ik.d dVar2) throws IOException {
            i iVar = a.this.k;
            if (iVar != null) {
                if (hk.i.d.e(dVar) == 1) {
                    a.this.i = hk.h.d.g(dVar2);
                }
                iVar.k().j(dVar, dVar2);
            }
        }

        public void g(ik.d dVar, int i, ik.d dVar2) throws IOException {
            i iVar = a.this.k;
            if (iVar == null) {
                a.o.g("No exchange for response", new Object[0]);
                ((ik.b) a.this).b.close();
                return;
            }
            if (i == 100 || i == 102) {
                iVar.N(a.this.new d(iVar));
            } else if (i == 200 && "CONNECT".equalsIgnoreCase(iVar.l())) {
                a.this.f.l(true);
            }
            a.this.g = o.d.equals(dVar);
            a.this.h = i;
            iVar.k().a(dVar, i, dVar2);
            iVar.Y(5);
        }
    }

    /* JADX INFO: compiled from: AbstractHttpConnection.java */
    public class d implements g {
        public final i a;
        public final g b;

        public void a(ik.d dVar, int i, ik.d dVar2) throws IOException {
        }

        public void f() throws IOException {
        }

        public void g(ik.d dVar) throws IOException {
        }

        public void i() throws IOException {
        }

        public d(i iVar) {
            this.a = iVar;
            this.b = iVar.k();
        }

        public void b(Throwable th) {
            this.a.N(this.b);
            this.b.b(th);
        }

        public void c() {
            this.a.N(this.b);
            this.b.c();
        }

        public void d() throws IOException {
            this.b.d();
        }

        public void e(Throwable th) {
            this.a.N(this.b);
            this.b.e(th);
        }

        public void h() {
            this.a.N(this.b);
            this.b.h();
        }

        public void j(ik.d dVar, ik.d dVar2) throws IOException {
            this.b.j(dVar, dVar2);
        }

        public void k() throws IOException {
            this.a.N(this.b);
            this.a.Y(4);
            a.this.f.reset();
        }
    }

    public boolean b() {
        return false;
    }

    public boolean k() {
        synchronized (this) {
            if (!this.n.compareAndSet(true, false)) {
                return false;
            }
            this.d.h().z0(this.m);
            return true;
        }
    }

    public void m() throws IOException {
        synchronized (this) {
            this.h = 0;
            if (this.k.s() != 2) {
                throw new IllegalStateException();
            }
            this.k.Y(3);
            this.f52e.setVersion(this.k.v());
            String strL = this.k.l();
            String strQ = this.k.q();
            if (this.d.m()) {
                if (!"CONNECT".equals(strL) && strQ.startsWith("/")) {
                    boolean zN = this.d.n();
                    String strA = this.d.f().a();
                    int iB = this.d.f().b();
                    StringBuilder sb = new StringBuilder();
                    sb.append(zN ? "https" : "http");
                    sb.append("://");
                    sb.append(strA);
                    if ((!zN || iB != 443) && (zN || iB != 80)) {
                        sb.append(":");
                        sb.append(iB);
                    }
                    sb.append(strQ);
                    strQ = sb.toString();
                }
                fk.a aVarK = this.d.k();
                if (aVarK != null) {
                    aVarK.a(this.k);
                }
            }
            this.f52e.n(strL, strQ);
            this.f.l("HEAD".equalsIgnoreCase(strL));
            org.eclipse.jetty.http.a aVarP = this.k.p();
            if (this.k.v() >= 11) {
                ik.d dVar = hk.i.e;
                if (!aVarP.i(dVar)) {
                    aVarP.d(dVar, this.d.g());
                }
            }
            ik.d dVarM = this.k.m();
            if (dVarM != null) {
                aVarP.H("Content-Length", dVarM.length());
                this.f52e.A(aVarP, false);
                this.f52e.w(new m(dVarM), true);
                this.k.Y(4);
            } else if (this.k.o() != null) {
                this.f52e.A(aVarP, false);
            } else {
                aVarP.J("Content-Length");
                this.f52e.A(aVarP, true);
                this.k.Y(4);
            }
        }
    }

    public void n(i iVar) {
        synchronized (this) {
            if (this.k == iVar) {
                try {
                    this.d.s(this, true);
                } catch (IOException e2) {
                    o.h(e2);
                }
            }
        }
    }

    public void onClose() {
    }

    public boolean p() {
        boolean z;
        synchronized (this) {
            z = this.k == null;
        }
        return z;
    }

    public void q() throws IOException {
        this.i = null;
        this.f.reset();
        this.f52e.reset();
        this.g = true;
    }

    public void t() {
        synchronized (this) {
            if (!this.n.compareAndSet(false, true)) {
                throw new IllegalStateException();
            }
            this.d.h().S0(this.m);
        }
    }

    public String toString() {
        Object[] objArr = new Object[4];
        objArr[0] = super.toString();
        HttpDestination httpDestination = this.d;
        objArr[1] = httpDestination == null ? "?.?.?.?:??" : httpDestination.f();
        objArr[2] = this.f52e;
        objArr[3] = this.f;
        return String.format("%s %s g=%s p=%s", objArr);
    }

    public void z(Appendable appendable, String str) throws IOException {
        synchronized (this) {
            appendable.append(String.valueOf(this)).append("\n");
            uk.b.p0(appendable, str, new Collection[]{Collections.singletonList(((ik.b) this).b)});
        }
    }

    public final void j() throws IOException {
        long jT = this.k.t();
        if (jT <= 0) {
            jT = this.d.h().K0();
        }
        long jE = ((ik.b) this).b.e();
        if (jT <= 0 || jT <= jE) {
            return;
        }
        ((ik.b) this).b.r(((int) jT) * 2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0024 */
    /* JADX WARN: Code duplicated, block: B:16:0x0030 */
    /* JADX WARN: Code duplicated, block: B:18:0x0038 */
    /* JADX WARN: Code duplicated, block: B:19:0x003b */
    /* JADX WARN: Code duplicated, block: B:20:0x003e */
    /* JADX WARN: Code duplicated, block: B:23:0x0048 */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x0048, please report this as an issue */
    public void l() throws IOException {
        String string;
        String str;
        i iVar = this.k;
        if (iVar != null && !iVar.w()) {
            switch (iVar.s()) {
                case 6:
                    if (!((ik.b) this).b.z() || !this.f.j(1)) {
                        string = iVar.toString();
                        if (((ik.b) this).b.isOpen()) {
                            str = "closed: ";
                        } else if (((ik.b) this).b.z()) {
                            str = "half closed: ";
                        } else {
                            str = "local close: ";
                        }
                        if (iVar.Y(9)) {
                            iVar.k().e(new EofException(str + string));
                        }
                    }
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    break;
                default:
                    string = iVar.toString();
                    if (((ik.b) this).b.isOpen()) {
                        str = "closed: ";
                    } else if (((ik.b) this).b.z()) {
                        str = "half closed: ";
                    } else {
                        str = "local close: ";
                    }
                    if (iVar.Y(9)) {
                        iVar.k().e(new EofException(str + string));
                    }
                    break;
            }
        }
        if (((ik.b) this).b.isOpen()) {
            ((ik.b) this).b.close();
            this.d.s(this, true);
        }
    }

    public boolean o() {
        return this.j;
    }

    public boolean r(i iVar) throws IOException {
        o.i("Send {} on {}", new Object[]{iVar, this});
        synchronized (this) {
            if (this.k != null) {
                if (this.l == null) {
                    this.l = iVar;
                    return true;
                }
                throw new IllegalStateException(this + " PIPELINED!!!  _exchange=" + this.k);
            }
            this.k = iVar;
            this.k.d(this);
            if (((ik.b) this).b.isOpen()) {
                this.k.Y(2);
                j();
                return true;
            }
            this.k.g();
            this.k = null;
            return false;
        }
    }

    public void s(HttpDestination httpDestination) {
        this.d = httpDestination;
    }

    public void u(boolean z) {
        this.j = z;
    }

    public a(Buffers buffers, Buffers buffers2, ik.k kVar) {
        super(kVar);
        this.g = true;
        this.m = new b();
        this.n = new AtomicBoolean(false);
        this.f52e = new org.eclipse.jetty.http.b(buffers, kVar);
        this.f = new k(buffers2, kVar, new c());
    }
}
