package org.eclipse.jetty.io.nio;

import al.e;
import ik.c;
import ik.d;
import ik.i;
import ik.j;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.Locale;
import org.eclipse.jetty.io.EofException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class SelectChannelEndPoint extends org.eclipse.jetty.io.nio.a implements c, i {
    public static final vk.c A = vk.b.b("org.eclipse.jetty.io.nio");
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final org.eclipse.jetty.io.nio.b.d f29k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final org.eclipse.jetty.io.nio.b f30l;
    public SelectionKey m;
    public final Runnable n;
    public int o;
    public volatile kk.a p;
    public int q;
    public boolean r;
    public volatile boolean s;
    public boolean t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f31v;
    public volatile long w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f32x;
    public boolean y;
    public boolean z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SelectChannelEndPoint.this.E();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ long a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                SelectChannelEndPoint.this.H(this.a);
            } finally {
                SelectChannelEndPoint.this.J(true);
            }
        }

        public b(long j) {
            this.a = j;
        }
    }

    public void C() {
        synchronized (this) {
            if (!j().isOpen()) {
                SelectionKey selectionKey = this.m;
                if (selectionKey != null && selectionKey.isValid()) {
                    this.m.cancel();
                }
                if (this.f31v) {
                    this.f31v = false;
                    this.f29k.g(this);
                }
                this.m = null;
            } else if (this.o > 0) {
                SelectionKey selectionKey2 = this.m;
                if (selectionKey2 != null && selectionKey2.isValid()) {
                    this.m.interestOps(this.o);
                } else if (((SelectableChannel) j()).isRegistered()) {
                    L();
                } else {
                    try {
                        this.m = ((SelectableChannel) j()).register(this.f29k.l(), this.o, this);
                    } catch (Exception e) {
                        A.h(e);
                        SelectionKey selectionKey3 = this.m;
                        if (selectionKey3 != null && selectionKey3.isValid()) {
                            this.m.cancel();
                        }
                        if (this.f31v) {
                            this.f29k.g(this);
                        }
                        this.f31v = false;
                        this.m = null;
                    }
                }
            } else {
                SelectionKey selectionKey4 = this.m;
                if (selectionKey4 == null || !selectionKey4.isValid()) {
                    this.m = null;
                } else {
                    this.m.interestOps(0);
                }
            }
        }
    }

    public void H(long j) {
        try {
            synchronized (this) {
                this.r = true;
            }
            this.p.a(j);
            synchronized (this) {
                this.r = false;
                if (this.q == -1) {
                    a();
                }
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.r = false;
                if (this.q == -1) {
                    a();
                }
                throw th;
            }
        }
    }

    public void I() {
        synchronized (this) {
            SelectionKey selectionKey = this.m;
            if (selectionKey != null && selectionKey.isValid()) {
                boolean z = this.t;
                if (!z && !this.u) {
                    if ((this.m.readyOps() & 4) == 4 && (this.m.interestOps() & 4) == 4) {
                        int iInterestOps = this.m.interestOps() & (-5);
                        this.o = iInterestOps;
                        this.m.interestOps(iInterestOps);
                        this.s = true;
                    }
                    if (this.q >= 1) {
                        this.m.interestOps(0);
                    } else {
                        a();
                        if (this.q >= 1 && !this.f29k.j().A0()) {
                            this.m.interestOps(0);
                        }
                    }
                    return;
                }
                if (z && this.m.isReadable()) {
                    this.t = false;
                }
                if (this.u && this.m.isWritable()) {
                    this.u = false;
                }
                notifyAll();
                this.m.interestOps(0);
                if (this.q < 1) {
                    L();
                }
                return;
            }
            this.t = false;
            this.u = false;
            notifyAll();
        }
    }

    public boolean K() {
        synchronized (this) {
            if (this.q == 2) {
                this.q = 1;
                return false;
            }
            this.q = 0;
            L();
            return true;
        }
    }

    public final void L() {
        boolean z;
        synchronized (this) {
            int iInterestOps = -1;
            if (j().isOpen()) {
                this.o = ((((org.eclipse.jetty.io.nio.a) this).c.isInputShutdown() || !(this.t || (this.q < 1 && !this.p.b()))) ? 0 : 1) | ((((org.eclipse.jetty.io.nio.a) this).c.isOutputShutdown() || !(this.u || (this.q < 1 && !this.s))) ? 0 : 4);
                try {
                    SelectionKey selectionKey = this.m;
                    if (selectionKey != null && selectionKey.isValid()) {
                        iInterestOps = this.m.interestOps();
                    }
                } catch (Exception e) {
                    this.m = null;
                    A.h(e);
                }
            }
            z = this.o != iInterestOps;
        }
        if (z) {
            this.f29k.c(this);
            this.f29k.p();
        }
    }

    public void a() {
        synchronized (this) {
            if (this.q <= 0) {
                if (this.r) {
                    this.q = -1;
                } else {
                    this.q = 1;
                    if (!this.f30l.a0(this.n)) {
                        this.q = -1;
                        A.g("Dispatched Failed! " + this + " to " + this.f30l, new Object[0]);
                        L();
                    }
                }
            }
        }
    }

    public boolean i(long j) throws IOException {
        org.eclipse.jetty.io.nio.b.d dVar;
        synchronized (this) {
            if (w()) {
                throw new EofException();
            }
            long jK = this.f29k.k();
            long j2 = jK + j;
            boolean zF = F();
            J(true);
            try {
                this.u = true;
                while (this.u && !w()) {
                    try {
                        try {
                            L();
                            wait(j > 0 ? j2 - jK : 10000L);
                            dVar = this.f29k;
                        } catch (InterruptedException e) {
                            A.e(e);
                            if (this.y) {
                                throw new InterruptedIOException(e) { // from class: org.eclipse.jetty.io.nio.SelectChannelEndPoint.4
                                    public final /* synthetic */ InterruptedException val$e;

                                    {
                                        this.val$e = e;
                                        initCause(e);
                                    }
                                };
                            }
                            dVar = this.f29k;
                        }
                        jK = dVar.k();
                        if (this.u && j > 0 && jK >= j2) {
                            this.u = false;
                            J(zF);
                            return false;
                        }
                    } catch (Throwable th) {
                        this.f29k.k();
                        throw th;
                    }
                }
                this.u = false;
                J(zF);
                return true;
            } catch (Throwable th2) {
                this.u = false;
                J(zF);
                throw th2;
            }
        }
    }

    public boolean m(long j) throws IOException {
        org.eclipse.jetty.io.nio.b.d dVar;
        synchronized (this) {
            if (z()) {
                throw new EofException();
            }
            long jK = this.f29k.k();
            long j2 = jK + j;
            boolean zF = F();
            J(true);
            try {
                this.t = true;
                while (!z() && this.t) {
                    try {
                        try {
                            L();
                            wait(j > 0 ? j2 - jK : 10000L);
                            dVar = this.f29k;
                        } catch (InterruptedException e) {
                            A.e(e);
                            if (this.y) {
                                throw new InterruptedIOException(e) { // from class: org.eclipse.jetty.io.nio.SelectChannelEndPoint.3
                                    public final /* synthetic */ InterruptedException val$e;

                                    {
                                        this.val$e = e;
                                        initCause(e);
                                    }
                                };
                            }
                            dVar = this.f29k;
                        }
                        jK = dVar.k();
                        if (this.t && j > 0 && jK >= j2) {
                            this.t = false;
                            J(zF);
                            return false;
                        }
                    } catch (Throwable th) {
                        this.f29k.k();
                        throw th;
                    }
                }
                this.t = false;
                J(zF);
                return true;
            } catch (Throwable th2) {
                this.t = false;
                J(zF);
                throw th2;
            }
        }
    }

    public boolean p() {
        return false;
    }

    public void y() {
        synchronized (this) {
            int i = this.q;
            if (i == -1 || i == 0) {
                a();
            } else if (i == 1 || i == 2) {
                this.q = 2;
            }
        }
    }

    public org.eclipse.jetty.io.nio.b.d D() {
        return this.f29k;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x01ae */
    /* JADX WARN: Code duplicated, block: B:164:0x01b5 */
    public void E() {
        boolean zK;
        boolean z = true;
        while (z) {
            try {
                while (true) {
                    try {
                        try {
                            try {
                                try {
                                    kk.a aVar = (kk.a) this.p.e();
                                    if (aVar == this.p) {
                                        break;
                                    }
                                    A.i("{} replaced {}", new Object[]{aVar, this.p});
                                    kk.a aVar2 = this.p;
                                    this.p = aVar;
                                    this.f30l.x0(this, aVar2);
                                } catch (Throwable th) {
                                    if (!this.z && z() && isOpen()) {
                                        this.z = true;
                                        try {
                                            this.p.c();
                                        } catch (Throwable th2) {
                                            try {
                                                A.c("onInputShutdown failed", th2);
                                                try {
                                                    close();
                                                } catch (IOException e) {
                                                    A.h(e);
                                                }
                                            } catch (Throwable th3) {
                                                L();
                                                throw th3;
                                            }
                                        }
                                        L();
                                    }
                                    if (!K()) {
                                    }
                                    throw th;
                                }
                            } catch (IOException e2) {
                                A.g(e2.toString(), new Object[0]);
                                try {
                                    close();
                                } catch (IOException e3) {
                                    A.h(e3);
                                }
                                if (!this.z && z() && isOpen()) {
                                    this.z = true;
                                    try {
                                        this.p.c();
                                    } catch (Throwable th4) {
                                        try {
                                            A.c("onInputShutdown failed", th4);
                                            try {
                                                close();
                                            } catch (IOException e4) {
                                                A.h(e4);
                                            }
                                        } catch (Throwable th5) {
                                            L();
                                            throw th5;
                                        }
                                    }
                                    L();
                                }
                            }
                        } catch (ClosedChannelException e5) {
                            A.h(e5);
                            if (!this.z && z() && isOpen()) {
                                this.z = true;
                                try {
                                    this.p.c();
                                } catch (Throwable th6) {
                                    try {
                                        A.c("onInputShutdown failed", th6);
                                        try {
                                            close();
                                        } catch (IOException e6) {
                                            A.h(e6);
                                        }
                                    } catch (Throwable th7) {
                                        L();
                                        throw th7;
                                    }
                                }
                                L();
                            }
                        }
                    } catch (EofException e7) {
                        A.d("EOF", e7);
                        try {
                            close();
                        } catch (IOException e8) {
                            A.h(e8);
                        }
                        if (!this.z && z() && isOpen()) {
                            this.z = true;
                            try {
                                this.p.c();
                            } catch (Throwable th8) {
                                try {
                                    A.c("onInputShutdown failed", th8);
                                    try {
                                        close();
                                    } catch (IOException e9) {
                                        A.h(e9);
                                    }
                                } catch (Throwable th9) {
                                    L();
                                    throw th9;
                                }
                            }
                            L();
                        }
                    } catch (Throwable th10) {
                        A.c("handle failed", th10);
                        try {
                            close();
                        } catch (IOException e10) {
                            A.h(e10);
                        }
                        if (!this.z && z() && isOpen()) {
                            this.z = true;
                            try {
                                this.p.c();
                            } catch (Throwable th11) {
                                try {
                                    A.c("onInputShutdown failed", th11);
                                    try {
                                        close();
                                    } catch (IOException e11) {
                                        A.h(e11);
                                    }
                                } catch (Throwable th12) {
                                    L();
                                    throw th12;
                                }
                            }
                            L();
                        }
                    }
                    if (z) {
                        zK = K();
                        while (!zK) {
                            A.g("SCEP.run() finally DISPATCHED", new Object[0]);
                            zK = K();
                        }
                    }
                    throw th;
                }
                if (!this.z && z() && isOpen()) {
                    this.z = true;
                    try {
                        this.p.c();
                    } catch (Throwable th13) {
                        try {
                            A.c("onInputShutdown failed", th13);
                            try {
                                close();
                            } catch (IOException e12) {
                                A.h(e12);
                            }
                        } catch (Throwable th14) {
                            L();
                            throw th14;
                        }
                    }
                    L();
                }
                z = !K();
            } catch (Throwable th15) {
                if (z) {
                    zK = K();
                    while (!zK) {
                        A.g("SCEP.run() finally DISPATCHED", new Object[0]);
                        zK = K();
                    }
                }
                throw th15;
            }
        }
        if (z) {
            boolean zK2 = K();
            while (!zK2) {
                A.g("SCEP.run() finally DISPATCHED", new Object[0]);
                zK2 = K();
            }
        }
    }

    public boolean F() {
        return this.f32x;
    }

    public void J(boolean z) {
        if (!z) {
            this.f32x = false;
        } else {
            this.w = System.currentTimeMillis();
            this.f32x = true;
        }
    }

    public void close() throws IOException {
        if (this.j) {
            try {
                SelectionKey selectionKey = this.m;
                if (selectionKey != null) {
                    selectionKey.cancel();
                }
            } catch (Throwable th) {
                A.h(th);
            }
        }
        try {
            try {
                super.close();
            } finally {
                L();
            }
        } catch (IOException e) {
            A.h(e);
        }
    }

    public j getConnection() {
        return this.p;
    }

    public void n(j jVar) {
        kk.a aVar = this.p;
        this.p = (kk.a) jVar;
        if (aVar == null || aVar == this.p) {
            return;
        }
        this.f30l.x0(this, aVar);
    }

    public void r(int i) throws IOException {
        ((org.eclipse.jetty.io.nio.a) this).f = i;
    }

    public String toString() {
        SelectionKey selectionKey = this.m;
        String str = "";
        if (selectionKey == null) {
            str = "-";
        } else if (selectionKey.isValid()) {
            if (selectionKey.isReadable()) {
                str = "r";
            }
            if (selectionKey.isWritable()) {
                str = str + "w";
            }
        } else {
            str = "!";
        }
        return String.format("SCEP@%x{l(%s)<->r(%s),s=%d,open=%b,ishut=%b,oshut=%b,rb=%b,wb=%b,w=%b,i=%d%s}-{%s}", Integer.valueOf(hashCode()), ((org.eclipse.jetty.io.nio.a) this).c.getRemoteSocketAddress(), ((org.eclipse.jetty.io.nio.a) this).c.getLocalSocketAddress(), Integer.valueOf(this.q), Boolean.valueOf(isOpen()), Boolean.valueOf(z()), Boolean.valueOf(w()), Boolean.valueOf(this.t), Boolean.valueOf(this.u), Boolean.valueOf(this.s), Integer.valueOf(this.o), str, this.p);
    }

    public SelectChannelEndPoint(SocketChannel socketChannel, org.eclipse.jetty.io.nio.b.d dVar, SelectionKey selectionKey, int i) throws IOException {
        super(socketChannel, i);
        this.j = System.getProperty("os.name").toLowerCase(Locale.ENGLISH).contains("win");
        this.n = new a();
        this.s = true;
        this.f30l = dVar.j();
        this.f29k = dVar;
        this.q = 0;
        this.r = false;
        this.f31v = true;
        this.m = selectionKey;
        J(true);
    }

    public int A(d dVar, d dVar2, d dVar3) throws IOException {
        int iA = super.A(dVar, dVar2, dVar3);
        if (iA == 0 && ((dVar != null && dVar.hasContent()) || ((dVar2 != null && dVar2.hasContent()) || (dVar3 != null && dVar3.hasContent())))) {
            synchronized (this) {
                this.s = false;
                if (this.q < 1) {
                    L();
                }
            }
        } else if (iA > 0) {
            this.s = true;
            G();
        }
        return iA;
    }

    public void B(long j) {
        if (F() && ((org.eclipse.jetty.io.nio.a) this).f > 0) {
            long j2 = j - this.w;
            if (j2 > ((org.eclipse.jetty.io.nio.a) this).f) {
                J(false);
                this.f30l.a0(new b(j2));
            }
        }
    }

    public void G() {
        this.w = System.currentTimeMillis();
    }

    public void d(e.a aVar, long j) {
        D().n(aVar, j);
    }

    public int u(d dVar) throws IOException {
        int iU = super.u(dVar);
        if (iU == 0 && dVar != null && dVar.hasContent()) {
            synchronized (this) {
                this.s = false;
                if (this.q < 1) {
                    L();
                }
            }
        } else if (iU > 0) {
            this.s = true;
            G();
        }
        return iU;
    }

    public int v(d dVar) throws IOException {
        int iV = super.v(dVar);
        if (iV > 0) {
            G();
        }
        return iV;
    }

    public void x(e.a aVar) {
        D().e(aVar);
    }
}
