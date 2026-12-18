package kk;

import ik.j;
import ik.k;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: SslConnection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f extends ik.b implements kk.a {
    public static final d t = new kk.c(0);
    public static final ThreadLocal<b> u = new ThreadLocal<>();
    public final vk.c d;
    public final SSLEngine e;
    public final SSLSession f;
    public kk.a g;
    public final c h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f19j;
    public d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f20l;
    public d m;
    public ik.c n;
    public boolean o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f21q;
    public boolean r;
    public final AtomicBoolean s;

    /* JADX INFO: compiled from: SslConnection.java */
    public class c implements ik.c {
        public boolean g() {
            return false;
        }

        public c() {
        }

        public int A(ik.d dVar, ik.d dVar2, ik.d dVar3) throws IOException {
            if (dVar != null && dVar.hasContent()) {
                return u(dVar);
            }
            if (dVar2 != null && dVar2.hasContent()) {
                return u(dVar2);
            }
            if (dVar3 == null || !dVar3.hasContent()) {
                return 0;
            }
            return u(dVar3);
        }

        public void a() {
            f.this.n.a();
        }

        public int c() {
            return f.this.n.c();
        }

        public void close() throws IOException {
            f.this.d.i("{} ssl endp.close", new Object[]{f.this.f});
            ((ik.b) f.this).b.close();
        }

        public void d(al.e.a aVar, long j4) {
            f.this.n.d(aVar, j4);
        }

        public int e() {
            return f.this.n.e();
        }

        public String f() {
            return f.this.n.f();
        }

        public void flush() throws IOException {
            f.this.G(null, null);
        }

        public j getConnection() {
            return f.this.g;
        }

        public String h() {
            return f.this.n.h();
        }

        public boolean i(long j4) throws IOException {
            return ((ik.b) f.this).b.i(j4);
        }

        public boolean isOpen() {
            return ((ik.b) f.this).b.isOpen();
        }

        public void l() throws IOException {
            f.this.d.i("{} ssl endp.ishut!", new Object[]{f.this.f});
        }

        public void n(j jVar) {
            f.this.g = (kk.a) jVar;
        }

        public void o() throws IOException {
            synchronized (f.this) {
                try {
                    f.this.d.i("{} ssl endp.oshut {}", new Object[]{f.this.f, this});
                    f.this.r = true;
                    f.this.e.closeOutbound();
                } catch (Exception e) {
                    throw new IOException(e);
                }
            }
            flush();
        }

        public boolean p() {
            return f.this.s.getAndSet(false);
        }

        public int q() {
            return f.this.n.q();
        }

        public void r(int i) throws IOException {
            f.this.n.r(i);
        }

        public String s() {
            return f.this.n.s();
        }

        public String toString() {
            d dVar = f.this.k;
            d dVar2 = f.this.m;
            d dVar3 = f.this.f20l;
            return String.format("SSL %s i/o/u=%d/%d/%d ishut=%b oshut=%b {%s}", f.this.e.getHandshakeStatus(), Integer.valueOf(dVar == null ? -1 : dVar.length()), Integer.valueOf(dVar2 == null ? -1 : dVar2.length()), Integer.valueOf(dVar3 != null ? dVar3.length() : -1), Boolean.valueOf(f.this.f21q), Boolean.valueOf(f.this.r), f.this.g);
        }

        public boolean w() {
            boolean z;
            synchronized (f.this) {
                z = f.this.r || !isOpen() || f.this.e.isOutboundDone();
            }
            return z;
        }

        public void x(al.e.a aVar) {
            f.this.n.x(aVar);
        }

        public void y() {
            f.this.n.y();
        }

        public boolean z() {
            boolean z;
            synchronized (f.this) {
                z = ((ik.b) f.this).b.z() && (f.this.f20l == null || !f.this.f20l.hasContent()) && (f.this.k == null || !f.this.k.hasContent());
            }
            return z;
        }

        public boolean m(long j4) throws IOException {
            long j5;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j4 > 0) {
                j5 = j4 + jCurrentTimeMillis;
            } else {
                j5 = Long.MAX_VALUE;
            }
            while (jCurrentTimeMillis < j5 && !f.this.G(null, null)) {
                ((ik.b) f.this).b.m(j5 - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            if (jCurrentTimeMillis < j5) {
                return true;
            }
            return false;
        }

        public int u(ik.d dVar) throws IOException {
            int length = dVar.length();
            f.this.G(null, dVar);
            return length - dVar.length();
        }

        public int v(ik.d dVar) throws IOException {
            int length = dVar.length();
            f.this.G(dVar, null);
            int length2 = dVar.length() - length;
            if (length2 == 0 && z()) {
                return -1;
            }
            return length2;
        }
    }

    public f(SSLEngine sSLEngine, k kVar) {
        this(sSLEngine, kVar, System.currentTimeMillis());
    }

    public final void B() {
        synchronized (this) {
            int i = this.i;
            this.i = i + 1;
            if (i == 0 && this.f19j == null) {
                ThreadLocal<b> threadLocal = u;
                b bVar = threadLocal.get();
                this.f19j = bVar;
                if (bVar == null) {
                    this.f19j = new b(this.f.getPacketBufferSize() * 2, this.f.getApplicationBufferSize() * 2);
                }
                b bVar2 = this.f19j;
                this.k = bVar2.a;
                this.m = bVar2.b;
                this.f20l = bVar2.c;
                threadLocal.set(null);
            }
        }
    }

    public final void H() {
        synchronized (this) {
            int i = this.i - 1;
            this.i = i;
            if (i == 0 && this.f19j != null && this.k.length() == 0 && this.m.length() == 0 && this.f20l.length() == 0) {
                this.k = null;
                this.m = null;
                this.f20l = null;
                u.set(this.f19j);
                this.f19j = null;
            }
        }
    }

    public final synchronized boolean I(ik.d dVar) throws IOException {
        SSLEngineResult sSLEngineResultUnwrap;
        int iPosition;
        int iPosition2;
        if (!this.k.hasContent()) {
            return false;
        }
        ByteBuffer byteBufferD = D(dVar);
        synchronized (byteBufferD) {
            ByteBuffer byteBufferW = this.k.W();
            synchronized (byteBufferW) {
                try {
                    try {
                        try {
                            try {
                                byteBufferD.position(dVar.P());
                                byteBufferD.limit(dVar.b0());
                                int iPosition3 = byteBufferD.position();
                                byteBufferW.position(this.k.getIndex());
                                byteBufferW.limit(this.k.P());
                                int iPosition4 = byteBufferW.position();
                                sSLEngineResultUnwrap = this.e.unwrap(byteBufferW, byteBufferD);
                                if (this.d.f()) {
                                    this.d.i("{} unwrap {} {} consumed={} produced={}", new Object[]{this.f, sSLEngineResultUnwrap.getStatus(), sSLEngineResultUnwrap.getHandshakeStatus(), Integer.valueOf(sSLEngineResultUnwrap.bytesConsumed()), Integer.valueOf(sSLEngineResultUnwrap.bytesProduced())});
                                }
                                iPosition = byteBufferW.position() - iPosition4;
                                this.k.skip(iPosition);
                                this.k.Y();
                                iPosition2 = byteBufferD.position() - iPosition3;
                                dVar.T(dVar.P() + iPosition2);
                                byteBufferW.position(0);
                                byteBufferW.limit(byteBufferW.capacity());
                                byteBufferD.position(0);
                                byteBufferD.limit(byteBufferD.capacity());
                            } catch (Exception e) {
                                throw new IOException(e);
                            }
                        } catch (SSLException e2) {
                            this.d.d(String.valueOf(((ik.b) this).b), e2);
                            ((ik.b) this).b.close();
                            throw e2;
                        }
                    } catch (IOException e3) {
                        throw e3;
                    }
                } catch (Throwable th) {
                    byteBufferW.position(0);
                    byteBufferW.limit(byteBufferW.capacity());
                    byteBufferD.position(0);
                    byteBufferD.limit(byteBufferD.capacity());
                    throw th;
                }
            }
        }
        int i = a.b[sSLEngineResultUnwrap.getStatus().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        this.d.i("{} wrap default {}", new Object[]{this.f, sSLEngineResultUnwrap});
                        throw new IOException(sSLEngineResultUnwrap.toString());
                    }
                    this.d.i("unwrap CLOSE {} {}", new Object[]{this, sSLEngineResultUnwrap});
                    if (sSLEngineResultUnwrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                        ((ik.b) this).b.close();
                    }
                } else if (sSLEngineResultUnwrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    this.p = true;
                }
            } else if (this.d.f()) {
                this.d.i("{} unwrap {} {}->{}", new Object[]{this.f, sSLEngineResultUnwrap.getStatus(), this.k.L(), dVar.L()});
            }
        } else if (((ik.b) this).b.z()) {
            this.k.clear();
        }
        return iPosition > 0 || iPosition2 > 0;
    }

    public final synchronized boolean J(ik.d dVar) throws IOException {
        SSLEngineResult sSLEngineResultWrap;
        int iPosition;
        int iPosition2;
        ByteBuffer byteBufferD = D(dVar);
        synchronized (byteBufferD) {
            this.m.Y();
            ByteBuffer byteBufferW = this.m.W();
            synchronized (byteBufferW) {
                try {
                    try {
                        try {
                            try {
                                byteBufferD.position(dVar.getIndex());
                                byteBufferD.limit(dVar.P());
                                int iPosition3 = byteBufferD.position();
                                byteBufferW.position(this.m.P());
                                byteBufferW.limit(byteBufferW.capacity());
                                int iPosition4 = byteBufferW.position();
                                sSLEngineResultWrap = this.e.wrap(byteBufferD, byteBufferW);
                                if (this.d.f()) {
                                    this.d.i("{} wrap {} {} consumed={} produced={}", new Object[]{this.f, sSLEngineResultWrap.getStatus(), sSLEngineResultWrap.getHandshakeStatus(), Integer.valueOf(sSLEngineResultWrap.bytesConsumed()), Integer.valueOf(sSLEngineResultWrap.bytesProduced())});
                                }
                                iPosition = byteBufferD.position() - iPosition3;
                                dVar.skip(iPosition);
                                iPosition2 = byteBufferW.position() - iPosition4;
                                d dVar2 = this.m;
                                dVar2.T(dVar2.P() + iPosition2);
                                byteBufferW.position(0);
                                byteBufferW.limit(byteBufferW.capacity());
                                byteBufferD.position(0);
                                byteBufferD.limit(byteBufferD.capacity());
                            } catch (Exception e) {
                                throw new IOException(e);
                            }
                        } catch (SSLException e2) {
                            this.d.d(String.valueOf(((ik.b) this).b), e2);
                            ((ik.b) this).b.close();
                            throw e2;
                        }
                    } catch (IOException e3) {
                        throw e3;
                    }
                } catch (Throwable th) {
                    byteBufferW.position(0);
                    byteBufferW.limit(byteBufferW.capacity());
                    byteBufferD.position(0);
                    byteBufferD.limit(byteBufferD.capacity());
                    throw th;
                }
            }
        }
        int i = a.b[sSLEngineResultWrap.getStatus().ordinal()];
        if (i == 1) {
            throw new IllegalStateException();
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    this.d.i("{} wrap default {}", new Object[]{this.f, sSLEngineResultWrap});
                    throw new IOException(sSLEngineResultWrap.toString());
                }
                this.d.i("wrap CLOSE {} {}", new Object[]{this, sSLEngineResultWrap});
                if (sSLEngineResultWrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    ((ik.b) this).b.close();
                }
            } else if (sSLEngineResultWrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                this.p = true;
            }
        }
        return iPosition > 0 || iPosition2 > 0;
    }

    public boolean b() {
        return false;
    }

    @Override // kk.a
    public void c() throws IOException {
    }

    public boolean p() {
        return false;
    }

    public String toString() {
        return String.format("%s %s", super.toString(), this.h);
    }

    /* JADX INFO: compiled from: SslConnection.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SSLEngineResult.Status.values().length];
            b = iArr;
            try {
                iArr[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[SSLEngineResult.Status.OK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[SSLEngineResult.Status.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[SSLEngineResult.HandshakeStatus.values().length];
            a = iArr2;
            try {
                iArr2[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: SslConnection.java */
    public static class b {
        public final d a;
        public final d b;
        public final d c;

        public b(int i, int i2) {
            this.a = new kk.c(i);
            this.b = new kk.c(i);
            this.c = new kk.c(i2);
        }
    }

    public f(SSLEngine sSLEngine, k kVar, long j4) {
        super(kVar, j4);
        this.d = vk.b.b("org.eclipse.jetty.io.nio.ssl");
        this.o = true;
        this.s = new AtomicBoolean();
        this.e = sSLEngine;
        this.f = sSLEngine.getSession();
        this.n = (ik.c) kVar;
        this.h = F();
    }

    public final void C() {
        try {
            this.e.closeInbound();
        } catch (SSLException e) {
            this.d.a(e);
        }
    }

    public ik.c E() {
        return this.h;
    }

    public c F() {
        return new c();
    }

    public final synchronized boolean G(ik.d dVar, ik.d dVar2) throws IOException {
        Throwable th;
        Throwable th2;
        int iV;
        IOException e;
        boolean z;
        int iU;
        ik.d dVar3 = dVar;
        ik.d dVar4 = dVar2;
        synchronized (this) {
            boolean z2 = false;
            try {
                try {
                    B();
                    if (dVar3 == null) {
                        this.f20l.Y();
                        dVar3 = this.f20l;
                    } else {
                        if (dVar.b0() < this.f.getApplicationBufferSize()) {
                            boolean zG = G(null, dVar4);
                            d dVar5 = this.f20l;
                            if (dVar5 == null || !dVar5.hasContent()) {
                                H();
                                return zG;
                            }
                            d dVar6 = this.f20l;
                            dVar6.skip(dVar3.R(dVar6));
                            H();
                            return true;
                        }
                        d dVar7 = this.f20l;
                        if (dVar7 != null && dVar7.hasContent()) {
                            d dVar8 = this.f20l;
                            dVar8.skip(dVar3.R(dVar8));
                            H();
                            return true;
                        }
                    }
                    if (dVar4 == null) {
                        dVar4 = t;
                    }
                    boolean z3 = false;
                    boolean z4 = true;
                    while (z4) {
                        try {
                            try {
                                try {
                                    if (this.k.H() > 0) {
                                        iV = ((ik.b) this).b.v(this.k);
                                        z = iV > 0;
                                    } else {
                                        iV = 0;
                                        z = false;
                                    }
                                    try {
                                        if (this.m.hasContent()) {
                                            iU = ((ik.b) this).b.u(this.m);
                                            if (iU > 0) {
                                                z = true;
                                            }
                                        } else {
                                            iU = 0;
                                        }
                                        this.d.i("{} {} {} filled={}/{} flushed={}/{}", new Object[]{this.f, this, this.e.getHandshakeStatus(), Integer.valueOf(iV), Integer.valueOf(this.k.length()), Integer.valueOf(iU), Integer.valueOf(this.m.length())});
                                        int i = a.a[this.e.getHandshakeStatus().ordinal()];
                                        if (i == 1) {
                                            throw new IllegalStateException();
                                        }
                                        if (i != 2) {
                                            if (i == 3) {
                                                while (true) {
                                                    Runnable delegatedTask = this.e.getDelegatedTask();
                                                    if (delegatedTask == null) {
                                                        break;
                                                    }
                                                    delegatedTask.run();
                                                    z = true;
                                                }
                                            } else if (i != 4) {
                                                if (i == 5) {
                                                    if (this.p && !this.o) {
                                                        ((ik.b) this).b.close();
                                                    } else if (!this.k.hasContent() && iV == -1) {
                                                        ((ik.b) this).b.l();
                                                    } else if (I(dVar3)) {
                                                        z4 = true;
                                                    }
                                                }
                                            } else if (this.p && !this.o) {
                                                ((ik.b) this).b.close();
                                            } else if (J(dVar4)) {
                                                z4 = true;
                                            }
                                            z4 = z;
                                        } else {
                                            if (dVar3.H() > 0 && this.k.hasContent() && I(dVar3)) {
                                                z = true;
                                            }
                                            if (dVar4.hasContent() && this.m.H() > 0 && J(dVar4)) {
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                        }
                                        if (((ik.b) this).b.isOpen() && ((ik.b) this).b.z() && !this.k.hasContent()) {
                                            C();
                                        }
                                        if (((ik.b) this).b.isOpen() && this.e.isOutboundDone() && !this.m.hasContent()) {
                                            ((ik.b) this).b.o();
                                        }
                                        z3 |= z4;
                                    } catch (IOException e2) {
                                        e = e2;
                                        ((ik.b) this).b.close();
                                        throw e;
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    this.d.i("{} {} {} filled={}/{} flushed={}/{}", new Object[]{this.f, this, this.e.getHandshakeStatus(), Integer.valueOf(iV), Integer.valueOf(this.k.length()), 0, Integer.valueOf(this.m.length())});
                                    throw th2;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                iV = 0;
                            } catch (Throwable th4) {
                                th2 = th4;
                                iV = 0;
                                this.d.i("{} {} {} filled={}/{} flushed={}/{}", new Object[]{this.f, this, this.e.getHandshakeStatus(), Integer.valueOf(iV), Integer.valueOf(this.k.length()), 0, Integer.valueOf(this.m.length())});
                                throw th2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z2 = z3;
                            H();
                            if (z2) {
                                this.s.set(true);
                            }
                            throw th;
                        }
                    }
                    d dVar9 = this.f20l;
                    if (dVar3 == dVar9 && dVar9.hasContent() && !this.g.b()) {
                        this.n.a();
                    }
                    H();
                    if (z3) {
                        this.s.set(true);
                    }
                    return z3;
                } catch (Throwable th6) {
                    throw th6;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }

    public void a(long j4) {
        try {
            this.d.i("onIdleExpired {}ms on {}", new Object[]{Long.valueOf(j4), this});
            if (((ik.b) this).b.w()) {
                this.h.close();
            } else {
                this.h.o();
            }
        } catch (IOException e) {
            this.d.e(e);
            super.a(j4);
        }
    }

    public j e() throws IOException {
        try {
            B();
            boolean zG = true;
            while (zG) {
                zG = this.e.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING ? G(null, null) : false;
                kk.a aVar = (kk.a) this.g.e();
                if (aVar != this.g && aVar != null) {
                    this.g = aVar;
                    zG = true;
                }
                this.d.i("{} handle {} progress={}", new Object[]{this.f, this, Boolean.valueOf(zG)});
            }
            return this;
        } finally {
            H();
            if (!this.f21q && this.h.z() && this.h.isOpen()) {
                this.f21q = true;
                try {
                    this.g.c();
                } catch (Throwable th) {
                    this.d.c("onInputShutdown failed", th);
                    try {
                        this.h.close();
                    } catch (IOException e) {
                        this.d.h(e);
                    }
                }
            }
        }
    }

    public void onClose() {
        j connection = this.h.getConnection();
        if (connection == null || connection == this) {
            return;
        }
        connection.onClose();
    }

    public final ByteBuffer D(ik.d dVar) {
        if (dVar.buffer() instanceof d) {
            return ((d) dVar.buffer()).W();
        }
        return ByteBuffer.wrap(dVar.S());
    }
}
