package ek;

import hk.l;
import hk.n;
import ik.j;
import ik.k;
import io.bidmachine.media3.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.concurrent.atomic.AtomicInteger;
import org.eclipse.jetty.client.HttpDestination;

/* JADX INFO: compiled from: HttpExchange.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class i {
    public static final vk.c x = vk.b.a(i.class);
    public String c;
    public ek.b e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ik.d f6g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InputStream f7h;
    public volatile ek.a m;
    public volatile al.e.a p;
    public boolean u;
    public boolean v;
    public boolean w;
    public String a = "GET";
    public ik.d b = l.a;
    public int d = 11;
    public final org.eclipse.jetty.http.a f = new org.eclipse.jetty.http.a();
    public AtomicInteger i = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9k = true;
    public g l = new b(this, null);
    public ek.b n = null;
    public long o = -1L;
    public long q = System.currentTimeMillis();
    public long r = -1L;
    public int s = -1;
    public int t = -1;

    /* JADX INFO: compiled from: HttpExchange.java */
    public class a extends al.e.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ HttpDestination f10g;

        public a(HttpDestination httpDestination) {
            this.f10g = httpDestination;
        }

        public void f() {
            i.this.i(this.f10g);
        }
    }

    /* JADX INFO: compiled from: HttpExchange.java */
    public class b implements g {
        public b() {
        }

        @Override // ek.g
        public void f() throws IOException {
            try {
                i.this.C();
                synchronized (i.this) {
                    i iVar = i.this;
                    iVar.u = true;
                    boolean z = iVar.w | iVar.v;
                    iVar.w = z;
                    if (z) {
                        iVar.g();
                    }
                    i.this.notifyAll();
                }
            } catch (Throwable th) {
                synchronized (i.this) {
                    i iVar2 = i.this;
                    iVar2.u = true;
                    boolean z2 = iVar2.w | iVar2.v;
                    iVar2.w = z2;
                    if (z2) {
                        iVar2.g();
                    }
                    i.this.notifyAll();
                    throw th;
                }
            }
        }

        @Override // ek.g
        public void k() throws IOException {
            try {
                i.this.D();
                synchronized (i.this) {
                    i iVar = i.this;
                    iVar.v = true;
                    boolean z = iVar.w | iVar.u;
                    iVar.w = z;
                    if (z) {
                        iVar.g();
                    }
                    i.this.notifyAll();
                }
            } catch (Throwable th) {
                synchronized (i.this) {
                    i iVar2 = i.this;
                    iVar2.v = true;
                    boolean z2 = iVar2.w | iVar2.u;
                    iVar2.w = z2;
                    if (z2) {
                        iVar2.g();
                    }
                    i.this.notifyAll();
                    throw th;
                }
            }
        }

        public /* synthetic */ b(i iVar, a aVar) {
            this();
        }

        @Override // ek.g
        public void a(ik.d dVar, int i, ik.d dVar2) throws IOException {
            i.this.H(dVar, i, dVar2);
        }

        @Override // ek.g
        public void b(Throwable th) {
            try {
                i.this.y(th);
            } finally {
                i.this.h();
            }
        }

        @Override // ek.g
        public void c() {
            i.this.V(true);
            try {
                i.this.I();
            } catch (IOException e) {
                i.x.a(e);
            }
        }

        @Override // ek.g
        public void d() throws IOException {
            i.this.G();
        }

        @Override // ek.g
        public void e(Throwable th) {
            try {
                i.this.z(th);
            } finally {
                i.this.h();
            }
        }

        @Override // ek.g
        public void g(ik.d dVar) throws IOException {
            i.this.E(dVar);
        }

        @Override // ek.g
        public void h() {
            try {
                i.this.A();
            } finally {
                i.this.h();
            }
        }

        @Override // ek.g
        public void i() throws IOException {
            i.this.B();
        }

        @Override // ek.g
        public void j(ik.d dVar, ik.d dVar2) throws IOException {
            i.this.F(dVar, dVar2);
        }
    }

    public static String c0(int i) {
        switch (i) {
            case 0:
                return "START";
            case 1:
                return "CONNECTING";
            case 2:
                return "CONNECTED";
            case 3:
                return "SENDING";
            case 4:
                return "WAITING";
            case 5:
                return "HEADERS";
            case 6:
                return "CONTENT";
            case 7:
                return "COMPLETED";
            case 8:
                return "EXPIRED";
            case 9:
                return "EXCEPTED";
            case 10:
                return "CANCELLING";
            case 11:
                return "CANCELLED";
            case 12:
                return "SENDING+HEADERS";
            case 13:
                return "SENDING+CONTENT";
            case 14:
                return "SENDING+COMPLETED";
            default:
                return "UNKNOWN";
        }
    }

    public void B() throws IOException {
    }

    public void C() throws IOException {
    }

    public void D() throws IOException {
    }

    public void E(ik.d dVar) throws IOException {
    }

    public void F(ik.d dVar, ik.d dVar2) throws IOException {
    }

    public void G() throws IOException {
    }

    public void H(ik.d dVar, int i, ik.d dVar2) throws IOException {
    }

    public j J(k kVar) throws IOException {
        return null;
    }

    public void K() {
        synchronized (this) {
            this.p = null;
            this.u = false;
            this.v = false;
            this.w = false;
            Y(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01ab */
    /* JADX WARN: Code duplicated, block: B:111:0x01bd */
    /* JADX WARN: Code duplicated, block: B:116:0x01cd */
    /* JADX WARN: Code duplicated, block: B:118:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:121:0x01dd */
    /* JADX WARN: Code duplicated, block: B:36:0x0090 */
    /* JADX WARN: Code duplicated, block: B:58:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:90:0x016b */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x002e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean Y(int i) {
        IOException e;
        boolean zCompareAndSet;
        boolean z;
        char c = 0;
        try {
            int i2 = this.i.get();
            if (i2 != i) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.t = (int) (jCurrentTimeMillis - this.q);
                this.s = i2;
                this.q = jCurrentTimeMillis;
                if (i == 3) {
                    this.r = jCurrentTimeMillis;
                }
            }
            try {
                switch (i2) {
                    case 0:
                        if (i != 0 && i != 1 && i != 2) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = Z(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this.i.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                        }
                        z = false;
                        if (!zCompareAndSet || z) {
                            x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                            return zCompareAndSet;
                        }
                        throw new IllegalStateException(c0(i2) + " => " + c0(i));
                    case 1:
                        if (i != 2) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = Z(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this.i.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                        }
                        z = false;
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 2:
                        if (i != 3) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = Z(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this.i.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                        }
                        z = false;
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 3:
                        if (i == 4) {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                            if (zCompareAndSet) {
                                k().i();
                            }
                        } else if (i != 5) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = Z(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this.i.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, 12);
                        }
                        z = false;
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 4:
                        if (i != 5) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = Z(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this.i.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                        }
                        z = false;
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 5:
                        switch (i) {
                            case 6:
                                zCompareAndSet = this.i.compareAndSet(i2, i);
                                if (zCompareAndSet) {
                                    k().d();
                                }
                                break;
                            case 7:
                            default:
                                zCompareAndSet = false;
                                break;
                            case 8:
                                zCompareAndSet = Z(i, i2);
                                break;
                            case 9:
                            case 10:
                                zCompareAndSet = this.i.compareAndSet(i2, i);
                                break;
                        }
                        z = false;
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 6:
                        switch (i) {
                            case 7:
                                zCompareAndSet = this.i.compareAndSet(i2, i);
                                if (zCompareAndSet) {
                                    k().k();
                                }
                                break;
                            case 8:
                                zCompareAndSet = Z(i, i2);
                                break;
                            case 9:
                            case 10:
                                zCompareAndSet = this.i.compareAndSet(i2, i);
                                break;
                            default:
                                zCompareAndSet = false;
                                break;
                        }
                        z = false;
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 7:
                        if (i == 0) {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                            z = false;
                        } else if (i != 4) {
                            switch (i) {
                                case 8:
                                case 9:
                                case 10:
                                    zCompareAndSet = false;
                                    z = true;
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    z = false;
                                    break;
                            }
                        } else if (x()) {
                            k().i();
                            zCompareAndSet = false;
                            z = true;
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                            z = false;
                        }
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 8:
                    case 9:
                    case 11:
                        if (i != 0) {
                            if (i == 7) {
                                h();
                            }
                            zCompareAndSet = false;
                            z = true;
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                            z = false;
                        }
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 10:
                        if (i == 9 || i == 11) {
                            zCompareAndSet = this.i.compareAndSet(i2, i);
                            if (zCompareAndSet) {
                                h();
                            }
                            z = false;
                        } else {
                            zCompareAndSet = false;
                            z = true;
                        }
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 12:
                        if (i == 4) {
                            zCompareAndSet = this.i.compareAndSet(i2, 5);
                            if (zCompareAndSet) {
                                k().i();
                            }
                            z = false;
                        } else if (i != 6) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = Z(i, i2);
                                    z = false;
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this.i.compareAndSet(i2, i);
                                    z = false;
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    z = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, 13);
                            if (zCompareAndSet) {
                                k().d();
                            }
                            z = false;
                        }
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 13:
                        if (i != 4) {
                            switch (i) {
                                case 7:
                                    zCompareAndSet = this.i.compareAndSet(i2, 14);
                                    if (zCompareAndSet) {
                                        k().k();
                                    }
                                    z = false;
                                    break;
                                case 8:
                                    zCompareAndSet = Z(i, i2);
                                    z = false;
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this.i.compareAndSet(i2, i);
                                    z = false;
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    z = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, 6);
                            if (zCompareAndSet) {
                                k().i();
                            }
                            z = false;
                        }
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    case 14:
                        if (i != 4) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = Z(i, i2);
                                    z = false;
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this.i.compareAndSet(i2, i);
                                    z = false;
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    z = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this.i.compareAndSet(i2, 7);
                            if (zCompareAndSet) {
                                k().i();
                            }
                            z = false;
                        }
                        if (zCompareAndSet) {
                        }
                        x.i("setStatus {} {}", new Object[]{Integer.valueOf(i), this});
                        return zCompareAndSet;
                    default:
                        throw new AssertionError(i2 + " => " + i);
                }
            } catch (IOException e2) {
                e = e2;
                c = 3;
                x.e(e);
                return c;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    public int d0() throws InterruptedException {
        int i;
        synchronized (this) {
            while (!w()) {
                wait();
            }
            i = this.i.get();
        }
        return i;
    }

    public final void h() {
        synchronized (this) {
            g();
            this.w = true;
            notifyAll();
        }
    }

    public ik.d n(ik.d dVar) throws IOException {
        synchronized (this) {
            if (this.f7h != null) {
                if (dVar == null) {
                    dVar = new ik.h(8192);
                }
                int i = this.f7h.read(dVar.S(), dVar.P(), dVar.H());
                if (i >= 0) {
                    dVar.T(dVar.P() + i);
                    return dVar;
                }
            }
            return null;
        }
    }

    public boolean w() {
        boolean z;
        synchronized (this) {
            z = this.w;
        }
        return z;
    }

    public final boolean x() {
        boolean z;
        synchronized (this) {
            z = this.v;
        }
        return z;
    }

    public void A() {
        x.g("EXPIRED " + this, new Object[0]);
    }

    public void I() throws IOException {
        InputStream inputStream = this.f7h;
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                throw new IOException("Unsupported retry attempt");
            }
            this.f6g = null;
            this.f7h.reset();
        }
    }

    public void L(HttpDestination httpDestination) {
        this.p = new a(httpDestination);
        org.eclipse.jetty.client.a aVarH = httpDestination.h();
        long jT = t();
        if (jT > 0) {
            aVarH.R0(this.p, jT);
        } else {
            aVarH.Q0(this.p);
        }
    }

    public void M(ek.b bVar) {
        this.e = bVar;
    }

    public void N(g gVar) {
        this.l = gVar;
    }

    public void O(String str) {
        this.a = str;
    }

    public void P(ik.d dVar) {
        this.f6g = dVar;
    }

    public void Q(InputStream inputStream) {
        this.f7h = inputStream;
        if (inputStream == null || !inputStream.markSupported()) {
            return;
        }
        this.f7h.mark(Integer.MAX_VALUE);
    }

    public void U(String str) {
        this.c = str;
    }

    public void V(boolean z) {
        this.f8j = z;
    }

    public void W(ik.d dVar) {
        this.b = dVar;
    }

    public void X(String str) {
        if (str != null) {
            if ("http".equalsIgnoreCase(str)) {
                W(l.a);
            } else if ("https".equalsIgnoreCase(str)) {
                W(l.b);
            } else {
                W(new ik.h(str));
            }
        }
    }

    public final boolean Z(int i, int i2) {
        boolean zCompareAndSet = this.i.compareAndSet(i2, i);
        if (zCompareAndSet) {
            k().h();
        }
        return zCompareAndSet;
    }

    public final void a() {
        ek.a aVar = this.m;
        try {
            if (aVar != null) {
                try {
                    aVar.l();
                } catch (IOException e) {
                    x.a(e);
                }
            }
        } finally {
            g();
        }
    }

    public void e() {
        Y(10);
        a();
    }

    public void f(org.eclipse.jetty.client.a aVar) {
        al.e.a aVar2 = this.p;
        if (aVar2 != null) {
            aVar.z0(aVar2);
        }
        this.p = null;
    }

    public ek.a g() {
        ek.a aVar = this.m;
        this.m = null;
        if (s() == 10) {
            Y(11);
        }
        return aVar;
    }

    public void i(HttpDestination httpDestination) {
        ek.a aVar = this.m;
        int iS = s();
        if (iS < 7 || iS == 12 || iS == 13 || iS == 14) {
            Y(8);
        }
        httpDestination.e(this);
        if (aVar != null) {
            aVar.n(this);
        }
    }

    public ek.b j() {
        return this.e;
    }

    public g k() {
        return this.l;
    }

    public String l() {
        return this.a;
    }

    public ik.d m() {
        return this.f6g;
    }

    public InputStream o() {
        return this.f7h;
    }

    public org.eclipse.jetty.http.a p() {
        return this.f;
    }

    public String q() {
        return this.c;
    }

    public ik.d r() {
        return this.b;
    }

    public int s() {
        return this.i.get();
    }

    public long t() {
        return this.o;
    }

    public int v() {
        return this.d;
    }

    public void y(Throwable th) {
        x.c("CONNECTION FAILED " + this, th);
    }

    public void z(Throwable th) {
        x.c("EXCEPTION " + this, th);
    }

    public void R(String str) {
        p().C(hk.i.z, str);
    }

    public void S(ik.d dVar, ik.d dVar2) {
        p().B(dVar, dVar2);
    }

    public void T(String str, String str2) {
        p().D(str, str2);
    }

    public void a0(URI uri) {
        if (uri.isAbsolute()) {
            if (!uri.isOpaque()) {
                vk.c cVar = x;
                if (cVar.f()) {
                    cVar.i("URI = {}", new Object[]{uri.toASCIIString()});
                }
                String scheme = uri.getScheme();
                int port = uri.getPort();
                if (port <= 0) {
                    if ("https".equalsIgnoreCase(scheme)) {
                        port = PsExtractor.SYSTEM_HEADER_START_CODE;
                    } else {
                        port = 80;
                    }
                }
                X(scheme);
                M(new ek.b(uri.getHost(), port));
                String strD = new n(uri).d();
                if (strD == null) {
                    strD = "/";
                }
                U(strD);
                return;
            }
            throw new IllegalArgumentException("Opaque URI: " + uri);
        }
        throw new IllegalArgumentException("!Absolute URI: " + uri);
    }

    public void b0(String str) {
        a0(URI.create(str));
    }

    public void c(String str, String str2) {
        p().e(str, str2);
    }

    public void d(ek.a aVar) {
        if (aVar.f().h() != null) {
            this.n = new ek.b(aVar.f().h(), aVar.f().c());
        }
        this.m = aVar;
        if (s() == 10) {
            a();
        }
    }

    public String toString() {
        String str;
        String strC0 = c0(s());
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.q;
        if (this.s >= 0) {
            str = String.format("%s@%x=%s//%s%s#%s(%dms)->%s(%dms)", getClass().getSimpleName(), Integer.valueOf(hashCode()), this.a, this.e, this.c, c0(this.s), Integer.valueOf(this.t), strC0, Long.valueOf(j2));
        } else {
            str = String.format("%s@%x=%s//%s%s#%s(%dms)", getClass().getSimpleName(), Integer.valueOf(hashCode()), this.a, this.e, this.c, strC0, Long.valueOf(j2));
        }
        if (s() >= 3 && this.r > 0) {
            return str + "sent=" + (jCurrentTimeMillis - this.r) + "ms";
        }
        return str;
    }

    @Deprecated
    public String u() {
        return q();
    }
}
