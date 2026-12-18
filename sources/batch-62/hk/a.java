package hk;

import java.io.IOException;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.EofException;

/* JADX INFO: compiled from: AbstractGenerator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a implements c {
    public static final vk.c t = vk.b.a(a.class);
    public static final byte[] u = new byte[0];
    public final Buffers a;
    public final ik.k b;
    public ik.d f;
    public ik.d g;
    public String h;
    public ik.d o;
    public ik.d p;
    public ik.d q;
    public ik.d r;
    public boolean s;
    public int c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f63e = 11;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f64i = 0L;
    public long j = -3L;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public Boolean n = null;

    @Override // hk.c
    public abstract void A(org.eclipse.jetty.http.a aVar, boolean z) throws IOException;

    public abstract boolean j();

    public abstract int m() throws IOException;

    @Override // hk.c
    public void reset() {
        this.c = 0;
        this.d = 0;
        this.f63e = 11;
        this.f = null;
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = null;
        this.f64i = 0L;
        this.j = -3L;
        this.r = null;
        this.q = null;
        this.g = null;
    }

    @Override // hk.c
    public abstract int z() throws IOException;

    @Override // hk.c
    public void B(int i2, String str, String str2, boolean z) throws IOException {
        if (z) {
            this.n = Boolean.FALSE;
        }
        if (a()) {
            t.i("sendError on committed: {} {}", new Object[]{Integer.valueOf(i2), str});
            return;
        }
        t.i("sendError: {} {}", new Object[]{Integer.valueOf(i2), str});
        t(i2, str);
        if (str2 != null) {
            A(null, false);
            w(new ik.m(new ik.h(str2)), true);
        } else if (i2 >= 400) {
            A(null, false);
            StringBuilder sb = new StringBuilder();
            sb.append("Error: ");
            if (str == null) {
                str = "" + i2;
            }
            sb.append(str);
            w(new ik.m(new ik.h(sb.toString())), true);
        } else {
            A(null, true);
        }
        complete();
    }

    @Override // hk.c
    public void C(long j) {
        if (j < 0) {
            this.j = -3L;
        } else {
            this.j = j;
        }
    }

    @Override // hk.c
    public boolean a() {
        return this.c != 0;
    }

    @Override // hk.c
    public void b() {
        if (this.c >= 3) {
            throw new IllegalStateException("Flushed");
        }
        this.k = false;
        this.n = null;
        this.f64i = 0L;
        this.j = -3L;
        this.q = null;
        ik.d dVar = this.p;
        if (dVar != null) {
            dVar.clear();
        }
    }

    public void c(long j) throws IOException {
        if (this.b.g()) {
            try {
                z();
                return;
            } catch (IOException e3) {
                this.b.close();
                throw e3;
            }
        }
        if (this.b.i(j)) {
            z();
        } else {
            this.b.close();
            throw new EofException("timeout");
        }
    }

    @Override // hk.c
    public void complete() throws IOException {
        if (this.c == 0) {
            throw new IllegalStateException("State==HEADER");
        }
        long j = this.j;
        if (j < 0 || j == this.f64i || this.l) {
            return;
        }
        vk.c cVar = t;
        if (cVar.f()) {
            cVar.i("ContentLength written==" + this.f64i + " != contentLength==" + this.j, new Object[0]);
        }
        this.n = Boolean.FALSE;
    }

    public void d() {
        if (this.m) {
            ik.d dVar = this.p;
            if (dVar != null) {
                dVar.clear();
                return;
            }
            return;
        }
        this.f64i += (long) this.p.length();
        if (this.l) {
            this.p.clear();
        }
    }

    public boolean f() {
        return this.s;
    }

    public ik.d g() {
        return this.p;
    }

    public boolean h() {
        ik.d dVar = this.p;
        if (dVar == null || dVar.H() != 0) {
            ik.d dVar2 = this.q;
            return dVar2 != null && dVar2.length() > 0;
        }
        if (this.p.length() == 0 && !this.p.V()) {
            this.p.Y();
        }
        return this.p.H() == 0;
    }

    public boolean i() {
        return this.b.isOpen();
    }

    @Override // hk.c
    public boolean isComplete() {
        return this.c == 4;
    }

    public boolean k(int i2) {
        return this.c == i2;
    }

    public boolean l() {
        return this.f64i > 0;
    }

    public void n(String str, String str2) {
        if (str == null || "GET".equals(str)) {
            this.g = j.b;
        } else {
            this.g = j.a.h(str);
        }
        this.h = str2;
        if (this.f63e == 9) {
            this.m = true;
        }
    }

    @Override // hk.c
    public boolean p() {
        return this.c == 0 && this.g == null && this.d == 0;
    }

    @Override // hk.c
    public void q() {
        ik.d dVar = this.p;
        if (dVar != null && dVar.length() == 0) {
            this.a.a(this.p);
            this.p = null;
        }
        ik.d dVar2 = this.o;
        if (dVar2 == null || dVar2.length() != 0) {
            return;
        }
        this.a.a(this.o);
        this.o = null;
    }

    @Override // hk.c
    public boolean s() {
        Boolean bool = this.n;
        if (bool != null) {
            return bool.booleanValue();
        }
        return j() || this.f63e > 10;
    }

    @Override // hk.c
    public void setVersion(int i2) {
        if (this.c != 0) {
            throw new IllegalStateException("STATE!=START " + this.c);
        }
        this.f63e = i2;
        if (i2 != 9 || this.g == null) {
            return;
        }
        this.m = true;
    }

    @Override // hk.c
    public void t(int i2, String str) {
        if (this.c != 0) {
            throw new IllegalStateException("STATE!=START");
        }
        this.g = null;
        this.d = i2;
        if (str != null) {
            byte[] bArrC = tk.o.c(str);
            int length = bArrC.length;
            if (length > 1024) {
                length = 1024;
            }
            this.f = new ik.h(length);
            for (int i4 = 0; i4 < length; i4++) {
                byte b = bArrC[i4];
                if (b == 13 || b == 10) {
                    this.f.put((byte) 32);
                } else {
                    this.f.put(b);
                }
            }
        }
    }

    @Override // hk.c
    public void u(boolean z) {
        this.l = z;
    }

    @Override // hk.c
    public void v(boolean z) {
        this.s = z;
    }

    @Override // hk.c
    public void x(ik.d dVar) {
        this.r = dVar;
    }

    @Override // hk.c
    public boolean y() {
        long j = this.j;
        return j >= 0 && this.f64i >= j;
    }

    public a(Buffers buffers, ik.k kVar) {
        this.a = buffers;
        this.b = kVar;
    }

    public void e(long j) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = j + jCurrentTimeMillis;
        ik.d dVar = this.q;
        ik.d dVar2 = this.p;
        if ((dVar != null && dVar.length() > 0) || ((dVar2 != null && dVar2.length() > 0) || h())) {
            z();
            while (jCurrentTimeMillis < j2) {
                if ((dVar != null && dVar.length() > 0) || (dVar2 != null && dVar2.length() > 0)) {
                    if (this.b.isOpen() && !this.b.w()) {
                        c(j2 - jCurrentTimeMillis);
                        jCurrentTimeMillis = System.currentTimeMillis();
                    } else {
                        throw new EofException();
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // hk.c
    public void r(boolean z) {
        this.n = Boolean.valueOf(z);
    }
}
