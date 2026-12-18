package nk;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.Writer;
import javax.servlet.DispatcherType;
import org.eclipse.jetty.continuation.ContinuationThrowable;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.EofException;
import org.eclipse.jetty.io.RuntimeIOException;

/* JADX INFO: compiled from: AbstractHttpConnection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class b extends ik.b {
    public static final vk.c B = vk.b.a(b.class);
    public static final ThreadLocal<b> C = new ThreadLocal<>();
    public boolean A;
    public int d;
    public final f e;
    public final p f;
    public final hk.n g;
    public final hk.q h;
    public final org.eclipse.jetty.http.a i;
    public final n j;
    public volatile gh.m k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final hk.c f13l;
    public final org.eclipse.jetty.http.a m;
    public final o n;
    public volatile C0008b o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile c f14p;
    public volatile PrintWriter q;
    public int r;
    public int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f15t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX INFO: compiled from: AbstractHttpConnection.java */
    public class a extends PrintWriter {
        public a(Writer writer) {
            super(writer);
        }

        @Override // java.io.PrintWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            synchronized (((PrintWriter) this).lock) {
                try {
                    ((PrintWriter) this).out.close();
                } catch (IOException unused) {
                    setError();
                }
            }
        }
    }

    /* JADX INFO: renamed from: nk.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractHttpConnection.java */
    public class C0008b extends l {
        public void j(Object obj) throws IOException {
            boolean z;
            if (isClosed()) {
                throw new IOException("Closed");
            }
            if (((l) this).c.l()) {
                throw new IllegalStateException("!empty");
            }
            wk.e eVar = null;
            if (obj instanceof hk.f) {
                hk.f fVar = (hk.f) obj;
                ik.d contentType = fVar.getContentType();
                if (contentType != null) {
                    org.eclipse.jetty.http.a aVar = b.this.m;
                    ik.d dVar = hk.i.z;
                    if (!aVar.i(dVar)) {
                        String strV = b.this.n.v();
                        if (strV == null) {
                            b.this.m.d(dVar, contentType);
                        } else if (contentType instanceof ik.e.a) {
                            ik.e.a aVarD = ((ik.e.a) contentType).d(strV);
                            if (aVarD != null) {
                                b.this.m.B(dVar, aVarD);
                            } else {
                                b.this.m.C(dVar, contentType + ";charset=" + tk.m.c(strV, ";= "));
                            }
                        } else {
                            b.this.m.C(dVar, contentType + ";charset=" + tk.m.c(strV, ";= "));
                        }
                    }
                }
                if (fVar.c() > 0) {
                    b.this.m.G(hk.i.j, fVar.c());
                }
                ik.d lastModified = fVar.getLastModified();
                long jD = fVar.getResource().d();
                if (lastModified != null) {
                    b.this.m.B(hk.i.B, lastModified);
                } else if (fVar.getResource() != null && jD != -1) {
                    b.this.m.E(hk.i.B, jD);
                }
                ik.d dVarD = fVar.d();
                if (dVarD != null) {
                    b.this.m.B(hk.i.Z, dVarD);
                }
                f fVar2 = b.this.e;
                if ((fVar2 instanceof qk.a) && ((qk.a) fVar2).a()) {
                    f fVar3 = b.this.e;
                    z = true;
                } else {
                    z = false;
                }
                ik.d dVarE = z ? fVar.e() : fVar.a();
                obj = dVarE == null ? fVar.b() : dVarE;
            } else if (obj instanceof wk.e) {
                eVar = (wk.e) obj;
                b.this.m.E(hk.i.B, eVar.d());
                obj = eVar.c();
            }
            if (obj instanceof ik.d) {
                ((l) this).c.w((ik.d) obj, true);
                b.this.i(true);
                return;
            }
            if (!(obj instanceof InputStream)) {
                throw new IllegalArgumentException("unknown content type?");
            }
            InputStream inputStream = (InputStream) obj;
            try {
                int iG = ((l) this).c.g().G(inputStream, ((l) this).c.m());
                while (iG >= 0 && !((ik.b) b.this).b.w()) {
                    ((l) this).c.d();
                    b.this.o.flush();
                    iG = ((l) this).c.g().G(inputStream, ((l) this).c.m());
                }
                ((l) this).c.d();
                b.this.o.flush();
            } finally {
                if (eVar != null) {
                    eVar.i();
                } else {
                    inputStream.close();
                }
            }
        }

        public C0008b() {
            super(b.this);
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            if (!((l) this).c.a()) {
                b.this.i(false);
            }
            super.flush();
        }

        public void k(ik.d dVar) throws IOException {
            ((org.eclipse.jetty.http.b) ((l) this).c).H(dVar);
        }

        public void b(String str) throws IOException {
            if (!isClosed()) {
                b.this.v(null).print(str);
                return;
            }
            throw new IOException("Closed");
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (isClosed()) {
                return;
            }
            if (!b.this.J() && !((l) this).c.a()) {
                b.this.i(true);
            } else {
                b.this.m();
            }
            super.close();
        }
    }

    /* JADX INFO: compiled from: AbstractHttpConnection.java */
    public class c extends m {
        public c() {
            super(b.this.o);
        }
    }

    /* JADX INFO: compiled from: AbstractHttpConnection.java */
    public class d extends hk.k.a {
        public d() {
        }

        public /* synthetic */ d(b bVar, a aVar) {
            this();
        }

        public void a(ik.d dVar) throws Throwable {
            b.this.k(dVar);
        }

        public void b() {
            b.this.l();
        }

        public void c() throws Throwable {
            b.this.F();
        }

        public void d(long j) throws Throwable {
            b.this.L(j);
        }

        public void e(ik.d dVar, ik.d dVar2) throws IOException {
            b.this.O(dVar, dVar2);
        }

        public void f(ik.d dVar, ik.d dVar2, ik.d dVar3) throws IOException {
            b.this.R(dVar, dVar2, dVar3);
        }

        public void g(ik.d dVar, int i, ik.d dVar2) {
            if (b.B.f()) {
                b.B.i("Bad request!: " + dVar + " " + i + " " + dVar2, new Object[0]);
            }
        }
    }

    public void l() {
        this.A = true;
    }

    public void m() throws IOException {
        try {
            i(false);
            this.f13l.z();
        } catch (IOException e) {
            if (!(e instanceof EofException)) {
                throw new EofException(e);
            }
        }
    }

    public String toString() {
        return String.format("%s,g=%s,p=%s,r=%d", super.toString(), this.f13l, this.h, Integer.valueOf(this.d));
    }

    public static void Q(b bVar) {
        C.set(bVar);
    }

    public static b o() {
        return C.get();
    }

    public boolean A() {
        return this.e.n();
    }

    public o B() {
        return this.n;
    }

    public org.eclipse.jetty.http.a C() {
        return this.m;
    }

    public p D() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:201:0x034a */
    /* JADX WARN: Code duplicated, block: B:206:0x036c */
    /* JADX WARN: Code duplicated, block: B:246:0x041a */
    /* JADX WARN: Code duplicated, block: B:249:0x042b */
    /* JADX WARN: Code duplicated, block: B:251:0x0436 */
    /* JADX WARN: Code duplicated, block: B:253:0x0447 */
    /* JADX WARN: Code duplicated, block: B:256:0x0454 */
    /* JADX WARN: Code duplicated, block: B:257:0x0456 */
    /* JADX WARN: Code duplicated, block: B:259:0x0468 */
    /* JADX WARN: Code duplicated, block: B:260:0x046e */
    /* JADX WARN: Code duplicated, block: B:262:0x0476 */
    /* JADX WARN: Code duplicated, block: B:267:0x0492 */
    /* JADX WARN: Code duplicated, block: B:268:0x049a */
    /* JADX WARN: Code duplicated, block: B:313:? */
    /* JADX WARN: Code duplicated, block: B:316:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v54 */
    /* JADX WARN: Type inference failed for: r11v55 */
    /* JADX WARN: Type inference failed for: r11v56 */
    /* JADX WARN: Type inference failed for: r11v57 */
    /* JADX WARN: Type inference failed for: r11v58 */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r3v11, types: [nk.c] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v62, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v103 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [vk.c] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v6, types: [nk.c] */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v29, types: [vk.c] */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public void E() throws Throwable {
        Throwable th2;
        ?? r4;
        ?? r11;
        ?? r5;
        ?? r12;
        ?? Q;
        Throwable th3;
        ?? r7;
        Throwable th4;
        ?? r9;
        boolean z;
        ?? r13;
        boolean z3;
        ?? r14;
        HttpException httpException;
        ContinuationThrowable continuationThrowable;
        String strB;
        ?? r15;
        ?? r16;
        ?? r17;
        String strF;
        ?? r18;
        String strA;
        ?? r19;
        boolean z4 = false;
        try {
            ?? F = B.f();
            try {
                if (F != 0) {
                    try {
                        String name = Thread.currentThread().getName();
                        Thread.currentThread().setName(name + " - " + this.g);
                        F = name;
                    } catch (Throwable th5) {
                        th2 = th5;
                        r5 = 0;
                        r11 = 0;
                        r4 = r5;
                        if (r4 != 0) {
                            Thread.currentThread().setName(r4);
                        }
                        if (!this.j.a.u()) {
                            throw th2;
                        }
                        this.j.a.f(r11);
                        if (this.v) {
                            B.i("100 continues not sent", new Object[0]);
                            this.v = false;
                            if (!this.n.a()) {
                                this.f13l.r(false);
                            }
                        }
                        if (!((ik.b) this).b.isOpen()) {
                            this.n.r();
                        } else if (z4) {
                            ((ik.b) this).b.o();
                            this.f13l.r(false);
                            if (!this.f13l.isComplete()) {
                                this.n.r();
                            }
                        } else {
                            if (!this.n.a()) {
                                this.n.o(404);
                            }
                            this.n.r();
                            if (this.f13l.s()) {
                                this.e.r(((ik.b) this).b);
                            }
                        }
                        this.j.m0(true);
                        throw th2;
                    }
                } else {
                    F = 0;
                }
                try {
                    p pVar = this.f;
                    boolean zQ = this.j.a.q();
                    boolean z5 = this.j.a.n() && pVar != null && pVar.isRunning();
                    z4 = false;
                    ?? r110 = 0;
                    ?? r10 = zQ;
                    while (z5) {
                        try {
                            this.j.m0(false);
                            int i = 400;
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                this.g.j();
                                                                try {
                                                                    strF = this.g.e();
                                                                } catch (Exception e) {
                                                                    vk.c cVar = B;
                                                                    cVar.g("Failed UTF-8 decode for request path, trying ISO-8859-1", new Object[0]);
                                                                    cVar.h(e);
                                                                    strF = this.g.f("ISO-8859-1");
                                                                }
                                                                strB = tk.q.b(strF);
                                                                try {
                                                                    if (strB == null && !this.j.getMethod().equals("CONNECT")) {
                                                                        if (strF != null || this.g.m() == null || this.g.g() == null) {
                                                                            throw new HttpException(400);
                                                                        }
                                                                        strB = "/";
                                                                        this.j.v0("");
                                                                    }
                                                                    this.j.p0(strB);
                                                                    if (this.o != null) {
                                                                        this.o.h();
                                                                    }
                                                                    if (this.j.a.s()) {
                                                                        this.j.l0(DispatcherType.REQUEST);
                                                                        this.e.h(((ik.b) this).b, this.j);
                                                                        pVar.L0(this);
                                                                        r19 = r110;
                                                                    } else {
                                                                        if (this.j.a.r() && r10 == 0) {
                                                                            Throwable th6 = (Throwable) this.j.getAttribute("javax.servlet.error.exception");
                                                                            try {
                                                                                this.n.C(500, th6 == null ? "Async Timeout" : "Async Exception");
                                                                                this.j.a("javax.servlet.error.status_code", new Integer(500));
                                                                                this.j.a("javax.servlet.error.message", this.n.u());
                                                                                this.j.l0(DispatcherType.ERROR);
                                                                                uk.f fVarX0 = this.j.a.k().X0();
                                                                                if ((fVarX0 instanceof pk.e.a) && (strA = ((pk.e.a) fVarX0).a((hh.a) this.j.a.l())) != null) {
                                                                                    this.j.a.j().i(strA);
                                                                                }
                                                                                r18 = th6;
                                                                            } catch (ContinuationThrowable e2) {
                                                                                continuationThrowable = e2;
                                                                                r17 = th6;
                                                                                r14 = r17;
                                                                                B.h(continuationThrowable);
                                                                                if (z4 && this.j.h()) {
                                                                                    this.j.y().h();
                                                                                }
                                                                                Q = this.j.a.q();
                                                                                z5 = (this.j.a.A() || !pVar.isRunning() || this.f == null) ? false : true;
                                                                                r10 = Q;
                                                                                r110 = r14;
                                                                            } catch (HttpException e3) {
                                                                                httpException = e3;
                                                                                r110 = th6;
                                                                                B.a(httpException);
                                                                                try {
                                                                                    this.j.m0(true);
                                                                                    this.n.m(httpException.getStatus(), httpException.getReason());
                                                                                    try {
                                                                                        if (this.j.h()) {
                                                                                            this.j.y().h();
                                                                                        }
                                                                                        boolean zQ2 = this.j.a.q();
                                                                                        z5 = (this.j.a.A() || !pVar.isRunning() || this.f == null) ? false : true;
                                                                                        z4 = true;
                                                                                        Q = zQ2;
                                                                                        r14 = r110;
                                                                                    } catch (Throwable th7) {
                                                                                        th2 = th7;
                                                                                        r15 = r110;
                                                                                        z4 = true;
                                                                                        r12 = r15;
                                                                                        r4 = F;
                                                                                        r11 = r12;
                                                                                        if (r4 != 0) {
                                                                                            Thread.currentThread().setName(r4);
                                                                                        }
                                                                                        if (!this.j.a.u()) {
                                                                                            throw th2;
                                                                                        }
                                                                                        this.j.a.f(r11);
                                                                                        if (this.v) {
                                                                                            B.i("100 continues not sent", new Object[0]);
                                                                                            this.v = false;
                                                                                            if (!this.n.a()) {
                                                                                                this.f13l.r(false);
                                                                                            }
                                                                                        }
                                                                                        if (!((ik.b) this).b.isOpen()) {
                                                                                            this.n.r();
                                                                                        } else if (z4) {
                                                                                            ((ik.b) this).b.o();
                                                                                            this.f13l.r(false);
                                                                                            if (!this.f13l.isComplete()) {
                                                                                                this.n.r();
                                                                                            }
                                                                                        } else {
                                                                                            if (!this.n.a()) {
                                                                                                this.n.o(404);
                                                                                            }
                                                                                            this.n.r();
                                                                                            if (this.f13l.s()) {
                                                                                                this.e.r(((ik.b) this).b);
                                                                                            }
                                                                                        }
                                                                                        this.j.m0(true);
                                                                                        throw th2;
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th4 = th8;
                                                                                    z4 = true;
                                                                                    r16 = r110;
                                                                                    r9 = r16;
                                                                                    try {
                                                                                        if (z4 && this.j.h()) {
                                                                                            this.j.y().h();
                                                                                        }
                                                                                        this.j.a.q();
                                                                                        if (!this.j.a.A() || !pVar.isRunning()) {
                                                                                            throw th4;
                                                                                        }
                                                                                        p pVar2 = this.f;
                                                                                        throw th4;
                                                                                    } catch (Throwable th9) {
                                                                                        th2 = th9;
                                                                                        r12 = r9;
                                                                                        r4 = F;
                                                                                        r11 = r12;
                                                                                        if (r4 != 0) {
                                                                                            Thread.currentThread().setName(r4);
                                                                                        }
                                                                                        if (!this.j.a.u()) {
                                                                                            throw th2;
                                                                                        }
                                                                                        this.j.a.f(r11);
                                                                                        if (this.v) {
                                                                                            B.i("100 continues not sent", new Object[0]);
                                                                                            this.v = false;
                                                                                            if (!this.n.a()) {
                                                                                                this.f13l.r(false);
                                                                                            }
                                                                                        }
                                                                                        if (!((ik.b) this).b.isOpen()) {
                                                                                            this.n.r();
                                                                                        } else if (z4) {
                                                                                            ((ik.b) this).b.o();
                                                                                            this.f13l.r(false);
                                                                                            if (!this.f13l.isComplete()) {
                                                                                                this.n.r();
                                                                                            }
                                                                                        } else {
                                                                                            if (!this.n.a()) {
                                                                                                this.n.o(404);
                                                                                            }
                                                                                            this.n.r();
                                                                                            if (this.f13l.s()) {
                                                                                                this.e.r(((ik.b) this).b);
                                                                                            }
                                                                                        }
                                                                                        this.j.m0(true);
                                                                                        throw th2;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.j.l0(DispatcherType.ASYNC);
                                                                            r18 = r110;
                                                                        }
                                                                        pVar.M0(this);
                                                                        r19 = r18;
                                                                    }
                                                                    if (z4 && this.j.h()) {
                                                                        this.j.y().h();
                                                                    }
                                                                    boolean zQ3 = this.j.a.q();
                                                                    z5 = (this.j.a.A() || !pVar.isRunning() || this.f == null) ? false : true;
                                                                    Q = zQ3;
                                                                    r14 = r19;
                                                                } catch (Throwable th10) {
                                                                    r7 = th10;
                                                                    try {
                                                                        B.c(String.valueOf(this.g), r7);
                                                                        try {
                                                                            this.j.m0(true);
                                                                            hk.c cVar2 = this.f13l;
                                                                            if (strB != null) {
                                                                                i = 500;
                                                                            }
                                                                            cVar2.B(i, null, null, true);
                                                                            try {
                                                                                if (this.j.h()) {
                                                                                    this.j.y().h();
                                                                                }
                                                                                boolean zQ4 = this.j.a.q();
                                                                                z = (this.j.a.A() || !pVar.isRunning() || this.f == null) ? false : true;
                                                                                r13 = r7;
                                                                                z3 = zQ4;
                                                                                z4 = true;
                                                                                z5 = z;
                                                                                Q = z3;
                                                                                r14 = r13;
                                                                            } catch (Throwable th11) {
                                                                                th2 = th11;
                                                                                r15 = r7;
                                                                                z4 = true;
                                                                                r12 = r15;
                                                                                r4 = F;
                                                                                r11 = r12;
                                                                                if (r4 != 0) {
                                                                                    Thread.currentThread().setName(r4);
                                                                                }
                                                                                if (!this.j.a.u()) {
                                                                                    throw th2;
                                                                                }
                                                                                this.j.a.f(r11);
                                                                                if (this.v) {
                                                                                    B.i("100 continues not sent", new Object[0]);
                                                                                    this.v = false;
                                                                                    if (!this.n.a()) {
                                                                                        this.f13l.r(false);
                                                                                    }
                                                                                }
                                                                                if (!((ik.b) this).b.isOpen()) {
                                                                                    this.n.r();
                                                                                } else if (z4) {
                                                                                    ((ik.b) this).b.o();
                                                                                    this.f13l.r(false);
                                                                                    if (!this.f13l.isComplete()) {
                                                                                        this.n.r();
                                                                                    }
                                                                                } else {
                                                                                    if (!this.n.a()) {
                                                                                        this.n.o(404);
                                                                                    }
                                                                                    this.n.r();
                                                                                    if (this.f13l.s()) {
                                                                                        this.e.r(((ik.b) this).b);
                                                                                    }
                                                                                }
                                                                                this.j.m0(true);
                                                                                throw th2;
                                                                            }
                                                                        } catch (Throwable th12) {
                                                                            th4 = th12;
                                                                            z4 = true;
                                                                            r9 = r7;
                                                                            try {
                                                                                if (z4) {
                                                                                    this.j.y().h();
                                                                                }
                                                                                this.j.a.q();
                                                                                if (!this.j.a.A()) {
                                                                                    throw th4;
                                                                                }
                                                                                throw th4;
                                                                            } catch (Throwable th13) {
                                                                                th2 = th13;
                                                                                r12 = r9;
                                                                                r4 = F;
                                                                                r11 = r12;
                                                                                if (r4 != 0) {
                                                                                    Thread.currentThread().setName(r4);
                                                                                }
                                                                                if (!this.j.a.u()) {
                                                                                    throw th2;
                                                                                }
                                                                                this.j.a.f(r11);
                                                                                if (this.v) {
                                                                                    B.i("100 continues not sent", new Object[0]);
                                                                                    this.v = false;
                                                                                    if (!this.n.a()) {
                                                                                        this.f13l.r(false);
                                                                                    }
                                                                                }
                                                                                if (!((ik.b) this).b.isOpen()) {
                                                                                    this.n.r();
                                                                                } else if (z4) {
                                                                                    ((ik.b) this).b.o();
                                                                                    this.f13l.r(false);
                                                                                    if (!this.f13l.isComplete()) {
                                                                                        this.n.r();
                                                                                    }
                                                                                } else {
                                                                                    if (!this.n.a()) {
                                                                                        this.n.o(404);
                                                                                    }
                                                                                    this.n.r();
                                                                                    if (this.f13l.s()) {
                                                                                        this.e.r(((ik.b) this).b);
                                                                                    }
                                                                                }
                                                                                this.j.m0(true);
                                                                                throw th2;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th14) {
                                                                        th3 = th14;
                                                                        th4 = th3;
                                                                        r9 = r7;
                                                                        try {
                                                                            if (z4) {
                                                                                this.j.y().h();
                                                                            }
                                                                            this.j.a.q();
                                                                            if (!this.j.a.A()) {
                                                                                throw th4;
                                                                            }
                                                                            throw th4;
                                                                        } catch (Throwable th15) {
                                                                            th2 = th15;
                                                                            r12 = r9;
                                                                            r4 = F;
                                                                            r11 = r12;
                                                                            if (r4 != 0) {
                                                                                Thread.currentThread().setName(r4);
                                                                            }
                                                                            if (!this.j.a.u()) {
                                                                                throw th2;
                                                                            }
                                                                            this.j.a.f(r11);
                                                                            if (this.v) {
                                                                                B.i("100 continues not sent", new Object[0]);
                                                                                this.v = false;
                                                                                if (!this.n.a()) {
                                                                                    this.f13l.r(false);
                                                                                }
                                                                            }
                                                                            if (!((ik.b) this).b.isOpen()) {
                                                                                this.n.r();
                                                                            } else if (z4) {
                                                                                ((ik.b) this).b.o();
                                                                                this.f13l.r(false);
                                                                                if (!this.f13l.isComplete()) {
                                                                                    this.n.r();
                                                                                }
                                                                            } else {
                                                                                if (!this.n.a()) {
                                                                                    this.n.o(404);
                                                                                }
                                                                                this.n.r();
                                                                                if (this.f13l.s()) {
                                                                                    this.e.r(((ik.b) this).b);
                                                                                }
                                                                            }
                                                                            this.j.m0(true);
                                                                            throw th2;
                                                                        }
                                                                    }
                                                                }
                                                            } catch (ContinuationThrowable e4) {
                                                                continuationThrowable = e4;
                                                                r17 = r110;
                                                            }
                                                        } catch (Throwable th16) {
                                                            r11 = Q;
                                                            z4 = true;
                                                            r4 = F;
                                                            th2 = th16;
                                                            if (r4 != 0) {
                                                                Thread.currentThread().setName(r4);
                                                            }
                                                            if (!this.j.a.u()) {
                                                                throw th2;
                                                            }
                                                            this.j.a.f(r11);
                                                            if (this.v) {
                                                                B.i("100 continues not sent", new Object[0]);
                                                                this.v = false;
                                                                if (!this.n.a()) {
                                                                    this.f13l.r(false);
                                                                }
                                                            }
                                                            if (!((ik.b) this).b.isOpen()) {
                                                                this.n.r();
                                                            } else if (z4) {
                                                                ((ik.b) this).b.o();
                                                                this.f13l.r(false);
                                                                if (!this.f13l.isComplete()) {
                                                                    this.n.r();
                                                                }
                                                            } else {
                                                                if (!this.n.a() && !this.j.X()) {
                                                                    this.n.o(404);
                                                                }
                                                                this.n.r();
                                                                if (this.f13l.s()) {
                                                                    this.e.r(((ik.b) this).b);
                                                                }
                                                            }
                                                            this.j.m0(true);
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th17) {
                                                        r7 = th17;
                                                        strB = null;
                                                    }
                                                } catch (ContinuationThrowable e5) {
                                                    continuationThrowable = e5;
                                                    r14 = r110;
                                                }
                                            } catch (Throwable th18) {
                                                th3 = th18;
                                                r7 = Q;
                                                th4 = th3;
                                                r9 = r7;
                                                try {
                                                    if (z4) {
                                                        this.j.y().h();
                                                    }
                                                    this.j.a.q();
                                                    if (!this.j.a.A()) {
                                                        throw th4;
                                                    }
                                                    throw th4;
                                                } catch (Throwable th19) {
                                                    th2 = th19;
                                                    r12 = r9;
                                                    r4 = F;
                                                    r11 = r12;
                                                    if (r4 != 0) {
                                                        Thread.currentThread().setName(r4);
                                                    }
                                                    if (!this.j.a.u()) {
                                                        throw th2;
                                                    }
                                                    this.j.a.f(r11);
                                                    if (this.v) {
                                                        B.i("100 continues not sent", new Object[0]);
                                                        this.v = false;
                                                        if (!this.n.a()) {
                                                            this.f13l.r(false);
                                                        }
                                                    }
                                                    if (!((ik.b) this).b.isOpen()) {
                                                        this.n.r();
                                                    } else if (z4) {
                                                        ((ik.b) this).b.o();
                                                        this.f13l.r(false);
                                                        if (!this.f13l.isComplete()) {
                                                            this.n.r();
                                                        }
                                                    } else {
                                                        if (!this.n.a()) {
                                                            this.n.o(404);
                                                        }
                                                        this.n.r();
                                                        if (this.f13l.s()) {
                                                            this.e.r(((ik.b) this).b);
                                                        }
                                                    }
                                                    this.j.m0(true);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th20) {
                                            th4 = th20;
                                            r16 = r110;
                                            r9 = r16;
                                            try {
                                                if (z4) {
                                                    this.j.y().h();
                                                }
                                                this.j.a.q();
                                                if (!this.j.a.A()) {
                                                    throw th4;
                                                }
                                                throw th4;
                                            } catch (Throwable th110) {
                                                th2 = th110;
                                                r12 = r9;
                                                r4 = F;
                                                r11 = r12;
                                                if (r4 != 0) {
                                                    Thread.currentThread().setName(r4);
                                                }
                                                if (!this.j.a.u()) {
                                                    throw th2;
                                                }
                                                this.j.a.f(r11);
                                                if (this.v) {
                                                    B.i("100 continues not sent", new Object[0]);
                                                    this.v = false;
                                                    if (!this.n.a()) {
                                                        this.f13l.r(false);
                                                    }
                                                }
                                                if (!((ik.b) this).b.isOpen()) {
                                                    this.n.r();
                                                } else if (z4) {
                                                    ((ik.b) this).b.o();
                                                    this.f13l.r(false);
                                                    if (!this.f13l.isComplete()) {
                                                        this.n.r();
                                                    }
                                                } else {
                                                    if (!this.n.a()) {
                                                        this.n.o(404);
                                                    }
                                                    this.n.r();
                                                    if (this.f13l.s()) {
                                                        this.e.r(((ik.b) this).b);
                                                    }
                                                }
                                                this.j.m0(true);
                                                throw th2;
                                            }
                                        }
                                    } catch (HttpException e6) {
                                        httpException = e6;
                                        r110 = r110;
                                    }
                                } catch (EofException e7) {
                                    B.a(e7);
                                    this.j.m0(true);
                                    if (!this.n.a()) {
                                        this.f13l.B(500, null, null, true);
                                    }
                                    if (this.j.h()) {
                                        this.j.y().h();
                                    }
                                    boolean zQ5 = this.j.a.q();
                                    z5 = (this.j.a.A() || !pVar.isRunning() || this.f == null) ? false : true;
                                    r14 = e7;
                                    Q = zQ5;
                                    z4 = true;
                                } catch (RuntimeIOException e8) {
                                    Q = e8;
                                    B.a(Q);
                                    this.j.m0(true);
                                    if (this.j.h()) {
                                        this.j.y().h();
                                    }
                                    boolean zQ6 = this.j.a.q();
                                    z = (this.j.a.A() || !pVar.isRunning() || this.f == null) ? false : true;
                                    r13 = Q;
                                    z3 = zQ6;
                                    z4 = true;
                                    z5 = z;
                                    Q = z3;
                                    r14 = r13;
                                    r10 = Q;
                                    r110 = r14;
                                }
                                r10 = Q;
                                r110 = r14;
                            } catch (Throwable th21) {
                                th3 = th21;
                                r7 = Q;
                                z4 = true;
                            }
                        } catch (Throwable th22) {
                            th2 = th22;
                            r12 = r110;
                        }
                    }
                    if (F != 0) {
                        Thread.currentThread().setName(F);
                    }
                    if (this.j.a.u()) {
                        this.j.a.f(r110);
                        if (this.v) {
                            B.i("100 continues not sent", new Object[0]);
                            this.v = false;
                            if (!this.n.a()) {
                                this.f13l.r(false);
                            }
                        }
                        if (!((ik.b) this).b.isOpen()) {
                            this.n.r();
                        } else if (z4) {
                            ((ik.b) this).b.o();
                            this.f13l.r(false);
                            if (!this.f13l.isComplete()) {
                                this.n.r();
                            }
                        } else {
                            if (!this.n.a() && !this.j.X()) {
                                this.n.o(404);
                            }
                            this.n.r();
                            if (this.f13l.s()) {
                                this.e.r(((ik.b) this).b);
                            }
                        }
                        this.j.m0(true);
                    }
                } catch (Throwable th23) {
                    th2 = th23;
                    z4 = false;
                    r4 = F;
                    r11 = 0;
                }
            } catch (Throwable th24) {
                th2 = th24;
                r5 = F;
            }
        } catch (Throwable th25) {
            th2 = th25;
            z4 = false;
            r4 = 0;
            r11 = 0;
        }
    }

    public void F() throws Throwable {
        if (((ik.b) this).b.w()) {
            ((ik.b) this).b.close();
            return;
        }
        this.d++;
        this.f13l.setVersion(this.s);
        int i = this.s;
        if (i == 10) {
            this.f13l.u(this.x);
            if (this.h.s()) {
                this.m.d(hk.i.k, hk.h.i);
                this.f13l.r(true);
            } else if ("CONNECT".equals(this.j.getMethod())) {
                this.f13l.r(true);
                this.h.r(true);
                hk.q qVar = this.h;
                if (qVar instanceof hk.k) {
                    ((hk.k) qVar).m(0);
                }
            }
            if (this.f.F0()) {
                this.f13l.x(this.j.U());
            }
        } else if (i == 11) {
            this.f13l.u(this.x);
            if (!this.h.s()) {
                this.m.d(hk.i.k, hk.h.e);
                this.f13l.r(false);
            }
            if (this.f.F0()) {
                this.f13l.x(this.j.U());
            }
            if (!this.y) {
                B.i("!host {}", new Object[]{this});
                this.f13l.t(400, null);
                this.m.B(hk.i.k, hk.h.e);
                this.f13l.A(this.m, true);
                this.f13l.complete();
                return;
            }
            if (this.u) {
                B.i("!expectation {}", new Object[]{this});
                this.f13l.t(417, null);
                this.m.B(hk.i.k, hk.h.e);
                this.f13l.A(this.m, true);
                this.f13l.complete();
                return;
            }
        }
        String str = this.f15t;
        if (str != null) {
            this.j.h0(str);
        }
        if ((((hk.k) this.h).e() > 0 || ((hk.k) this.h).h()) && !this.v) {
            this.z = true;
        } else {
            E();
        }
    }

    public boolean G(n nVar) {
        f fVar = this.e;
        return fVar != null && fVar.U(nVar);
    }

    public boolean H() {
        return this.A;
    }

    public boolean I() {
        return this.w;
    }

    public boolean J() {
        return this.r > 0;
    }

    public boolean K() {
        return this.f13l.a();
    }

    public void L(long j) throws Throwable {
        if (this.z) {
            this.z = false;
            E();
        }
    }

    public org.eclipse.jetty.http.b M(Buffers buffers, ik.k kVar) {
        return new org.eclipse.jetty.http.b(buffers, kVar);
    }

    public hk.k N(Buffers buffers, ik.k kVar, hk.k.a aVar) {
        return new hk.k(buffers, kVar, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0081 */
    public void O(ik.d dVar, ik.d dVar2) throws IOException {
        int iE = hk.i.d.e(dVar);
        if (iE == 16) {
            dVar2 = hk.p.c.g(dVar2);
            this.f15t = hk.p.a(dVar2);
        } else if (iE == 21) {
            dVar2 = hk.h.d.g(dVar2);
        } else if (iE != 24) {
            if (iE == 27) {
                this.y = true;
            } else if (iE == 40) {
                dVar2 = hk.h.d.g(dVar2);
            }
        } else if (this.s >= 11) {
            hk.h hVar = hk.h.d;
            dVar2 = hVar.g(dVar2);
            int iE2 = hVar.e(dVar2);
            if (iE2 == 6) {
                this.v = this.f13l instanceof org.eclipse.jetty.http.b;
            } else if (iE2 != 7) {
                String[] strArrSplit = dVar2.toString().split(",");
                for (int i = 0; strArrSplit != null && i < strArrSplit.length; i++) {
                    ik.e.a aVarC = hk.h.d.c(strArrSplit[i].trim());
                    if (aVarC == null) {
                        this.u = true;
                    } else {
                        int iE3 = aVarC.e();
                        if (iE3 == 6) {
                            this.v = this.f13l instanceof org.eclipse.jetty.http.b;
                        } else if (iE3 != 7) {
                            this.u = true;
                        } else {
                            this.w = this.f13l instanceof org.eclipse.jetty.http.b;
                        }
                    }
                }
            } else {
                this.w = this.f13l instanceof org.eclipse.jetty.http.b;
            }
        }
        this.i.d(dVar, dVar2);
    }

    public void P() {
        this.h.reset();
        this.h.q();
        this.i.h();
        this.j.b0();
        this.f13l.reset();
        this.f13l.q();
        this.m.h();
        this.n.y();
        this.g.a();
        this.f14p = null;
        this.A = false;
    }

    public void i(boolean z) throws IOException {
        if (!this.f13l.a()) {
            this.f13l.t(this.n.w(), this.n.u());
            try {
                if (this.v && this.n.w() != 100) {
                    this.f13l.r(false);
                }
                this.f13l.A(this.m, z);
            } catch (RuntimeException e) {
                B.g("header full: " + e, new Object[0]);
                this.n.z();
                this.f13l.reset();
                this.f13l.t(500, null);
                this.f13l.A(this.m, true);
                this.f13l.complete();
                throw new HttpException(500);
            }
        }
        if (z) {
            this.f13l.complete();
        }
    }

    public void j() throws IOException {
        if (!this.f13l.a()) {
            this.f13l.t(this.n.w(), this.n.u());
            try {
                this.f13l.A(this.m, true);
            } catch (RuntimeException e) {
                vk.c cVar = B;
                cVar.g("header full: " + e, new Object[0]);
                cVar.a(e);
                this.n.z();
                this.f13l.reset();
                this.f13l.t(500, null);
                this.f13l.A(this.m, true);
                this.f13l.complete();
                throw new HttpException(500);
            }
        }
        this.f13l.complete();
    }

    public void k(ik.d dVar) throws Throwable {
        if (this.z) {
            this.z = false;
            E();
        }
    }

    public f n() {
        return this.e;
    }

    public void onClose() {
        B.i("closed {}", new Object[]{this});
    }

    public boolean p() {
        return this.f13l.p() && (this.h.p() || this.z);
    }

    public hk.c q() {
        return this.f13l;
    }

    public gh.m r() throws IOException {
        if (this.v) {
            if (((hk.k) this.h).f() == null || ((hk.k) this.h).f().length() < 2) {
                if (this.f13l.a()) {
                    throw new IllegalStateException("Committed before 100 Continues");
                }
                ((org.eclipse.jetty.http.b) this.f13l).G(100);
            }
            this.v = false;
        }
        if (this.k == null) {
            this.k = new k(this);
        }
        return this.k;
    }

    public int s() {
        if (this.e.H() && ((ik.b) this).b.e() == this.e.e()) {
            return this.e.R();
        }
        return ((ik.b) this).b.e() > 0 ? ((ik.b) this).b.e() : this.e.e();
    }

    public gh.n t() {
        if (this.o == null) {
            this.o = new C0008b();
        }
        return this.o;
    }

    public hk.q u() {
        return this.h;
    }

    public n w() {
        return this.j;
    }

    public org.eclipse.jetty.http.a x() {
        return this.i;
    }

    public int y() {
        return this.d;
    }

    public b(f fVar, ik.k kVar, p pVar) {
        hk.n bVar;
        super(kVar);
        this.s = -2;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = false;
        String str = tk.q.a;
        if ("UTF-8".equals(str)) {
            bVar = new hk.n();
        } else {
            bVar = new hk.b(str);
        }
        this.g = bVar;
        this.e = fVar;
        hk.d dVar = (hk.d) fVar;
        this.h = N(dVar.N(), kVar, new d(this, null));
        this.i = new org.eclipse.jetty.http.a();
        this.m = new org.eclipse.jetty.http.a();
        this.j = new n(this);
        this.n = new o(this);
        org.eclipse.jetty.http.b bVarM = M(dVar.X(), kVar);
        this.f13l = bVarM;
        bVarM.v(pVar.G0());
        this.f = pVar;
    }

    public void R(ik.d dVar, ik.d dVar2, ik.d dVar3) throws IOException {
        ik.d dVarF0 = dVar2.f0();
        this.y = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.z = false;
        this.f15t = null;
        if (this.j.T() == 0) {
            this.j.E0(System.currentTimeMillis());
        }
        this.j.n0(dVar.toString());
        try {
            this.x = false;
            int iE = hk.j.a.e(dVar);
            if (iE != 3) {
                if (iE != 8) {
                    this.g.p(dVarF0.S(), dVarF0.getIndex(), dVarF0.length());
                } else {
                    this.g.r(dVarF0.S(), dVarF0.getIndex(), dVarF0.length());
                }
            } else {
                this.x = true;
                this.g.p(dVarF0.S(), dVarF0.getIndex(), dVarF0.length());
            }
            this.j.F0(this.g);
            if (dVar3 == null) {
                this.j.q0("");
                this.s = 9;
                return;
            }
            ik.e eVar = hk.o.a;
            ik.e.a aVarB = eVar.b(dVar3);
            if (aVarB != null) {
                int iE2 = eVar.e(aVarB);
                this.s = iE2;
                if (iE2 <= 0) {
                    this.s = 10;
                }
                this.j.q0(aVarB.toString());
                return;
            }
            throw new HttpException(400, null);
        } catch (Exception e) {
            B.a(e);
            if (e instanceof HttpException) {
                throw ((HttpException) e);
            }
            throw new HttpException(400, null, e);
        }
    }

    public PrintWriter v(String str) {
        t();
        if (this.f14p == null) {
            this.f14p = new c();
            if (this.f.P0()) {
                this.q = new ik.l(this.f14p);
            } else {
                this.q = new a(this.f14p);
            }
        }
        this.f14p.e(str);
        return this.q;
    }
}
