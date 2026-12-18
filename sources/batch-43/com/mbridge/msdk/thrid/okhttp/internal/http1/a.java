package com.mbridge.msdk.thrid.okhttp.internal.http1;

import com.mbridge.msdk.thrid.okhttp.internal.http.h;
import com.mbridge.msdk.thrid.okhttp.internal.http.k;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.q;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.thrid.okio.i;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.r;
import com.mbridge.msdk.thrid.okio.s;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Http1Codec.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a implements com.mbridge.msdk.thrid.okhttp.internal.http.c {
    public final t a;
    public final com.mbridge.msdk.thrid.okhttp.internal.connection.g b;
    public final com.mbridge.msdk.thrid.okio.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.mbridge.msdk.thrid.okio.d f16d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17e = 0;
    private long f = 262144L;

    /* JADX INFO: compiled from: Http1Codec.java */
    public abstract class b implements s {
        public final i a;
        public boolean b;
        public long c;

        private b() {
            this.a = new i(a.this.c.b());
            this.c = 0L;
        }

        public com.mbridge.msdk.thrid.okio.t b() {
            return this.a;
        }

        public final void a(boolean z, IOException iOException) throws IOException {
            a aVar = a.this;
            int i = aVar.f17e;
            if (i == 6) {
                return;
            }
            if (i != 5) {
                throw new IllegalStateException("state: " + a.this.f17e);
            }
            aVar.a(this.a);
            a aVar2 = a.this;
            aVar2.f17e = 6;
            com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = aVar2.b;
            if (gVar != null) {
                gVar.a(!z, aVar2, this.c, iOException);
            }
        }

        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            try {
                long jB = a.this.c.b(cVar, j);
                if (jB > 0) {
                    this.c += jB;
                }
                return jB;
            } catch (IOException e2) {
                a(false, e2);
                throw e2;
            }
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    public final class c implements r {
        private final i a;
        private boolean b;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.b) {
                return;
            }
            this.b = true;
            a.this.f16d.a("0\r\n\r\n");
            a.this.a(this.a);
            a.this.f17e = 3;
        }

        @Override // java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.b) {
                return;
            }
            a.this.f16d.flush();
        }

        public c() {
            this.a = new i(a.this.f16d.b());
        }

        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            a.this.f16d.a(j);
            a.this.f16d.a("\r\n");
            a.this.f16d.a(cVar, j);
            a.this.f16d.a("\r\n");
        }

        public com.mbridge.msdk.thrid.okio.t b() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    public class d extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final q f19e;
        private long f;
        private boolean g;

        public d(q qVar) {
            super();
            this.f = -1L;
            this.g = true;
            this.f19e = qVar;
        }

        private void d() throws IOException {
            if (this.f != -1) {
                a.this.c.c();
            }
            try {
                this.f = a.this.c.i();
                String strTrim = a.this.c.c().trim();
                if (this.f < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f + strTrim + "\"");
                }
                if (this.f == 0) {
                    this.g = false;
                    com.mbridge.msdk.thrid.okhttp.internal.http.e.a(a.this.a.i(), this.f19e, a.this.f());
                    a(true, null);
                }
            } catch (NumberFormatException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (!this.g) {
                return -1L;
            }
            long j2 = this.f;
            if (j2 == 0 || j2 == -1) {
                d();
                if (!this.g) {
                    return -1L;
                }
            }
            long jB = super.b(cVar, Math.min(j, this.f));
            if (jB != -1) {
                this.f -= jB;
                return jB;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (this.g && !com.mbridge.msdk.thrid.okhttp.internal.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.b = true;
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    public final class e implements r {
        private final i a;
        private boolean b;
        private long c;

        public e(long j) {
            this.a = new i(a.this.f16d.b());
            this.c = j;
        }

        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            com.mbridge.msdk.thrid.okhttp.internal.c.a(cVar.size(), 0L, j);
            if (j <= this.c) {
                a.this.f16d.a(cVar, j);
                this.c -= j;
                return;
            }
            throw new ProtocolException("expected " + this.c + " bytes but received " + j);
        }

        public com.mbridge.msdk.thrid.okio.t b() {
            return this.a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            this.b = true;
            if (this.c > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            a.this.a(this.a);
            a.this.f17e = 3;
        }

        @Override // java.io.Flushable
        public void flush() throws IOException {
            if (this.b) {
                return;
            }
            a.this.f16d.flush();
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    public class f extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f21e;

        public f(long j) throws IOException {
            super();
            this.f21e = j;
            if (j == 0) {
                a(true, null);
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.f21e;
            if (j2 == 0) {
                return -1L;
            }
            long jB = super.b(cVar, Math.min(j2, j));
            if (jB == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            long j4 = this.f21e - jB;
            this.f21e = j4;
            if (j4 == 0) {
                a(true, null);
            }
            return jB;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (this.f21e != 0 && !com.mbridge.msdk.thrid.okhttp.internal.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.b = true;
        }
    }

    /* JADX INFO: compiled from: Http1Codec.java */
    public class g extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f22e;

        public g() {
            super();
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.f22e) {
                return -1L;
            }
            long jB = super.b(cVar, j);
            if (jB != -1) {
                return jB;
            }
            this.f22e = true;
            a(true, null);
            return -1L;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (!this.f22e) {
                a(false, null);
            }
            this.b = true;
        }
    }

    public r a(w wVar, long j) {
        if ("chunked".equalsIgnoreCase(wVar.a("Transfer-Encoding"))) {
            return c();
        }
        if (j != -1) {
            return a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public void b() throws IOException {
        this.f16d.flush();
    }

    private String e() throws IOException {
        String strD = this.c.d(this.f);
        this.f -= (long) strD.length();
        return strD;
    }

    public s b(long j) throws IOException {
        if (this.f17e == 4) {
            this.f17e = 5;
            return new f(j);
        }
        throw new IllegalStateException("state: " + this.f17e);
    }

    public r c() {
        if (this.f17e == 1) {
            this.f17e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f17e);
    }

    public void cancel() {
        com.mbridge.msdk.thrid.okhttp.internal.connection.c cVarC = this.b.c();
        if (cVarC != null) {
            cVarC.d();
        }
    }

    public s d() throws IOException {
        if (this.f17e != 4) {
            throw new IllegalStateException("state: " + this.f17e);
        }
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.b;
        if (gVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f17e = 5;
        gVar.e();
        return new g();
    }

    public p f() throws IOException {
        p.a aVar = new p.a();
        while (true) {
            String strE = e();
            if (strE.length() == 0) {
                return aVar.a();
            }
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(aVar, strE);
        }
    }

    public a(t tVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, com.mbridge.msdk.thrid.okio.e eVar, com.mbridge.msdk.thrid.okio.d dVar) {
        this.a = tVar;
        this.b = gVar;
        this.c = eVar;
        this.f16d = dVar;
    }

    public void a(w wVar) throws IOException {
        a(wVar.c(), com.mbridge.msdk.thrid.okhttp.internal.http.i.a(wVar, this.b.c().c().b().type()));
    }

    public z a(y yVar) throws IOException {
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.b;
        gVar.f.responseBodyStart(gVar.e);
        String strB = yVar.b("Content-Type");
        if (!com.mbridge.msdk.thrid.okhttp.internal.http.e.b(yVar)) {
            return new h(strB, 0L, l.a(b(0L)));
        }
        if ("chunked".equalsIgnoreCase(yVar.b("Transfer-Encoding"))) {
            return new h(strB, -1L, l.a(a(yVar.r().g())));
        }
        long jA = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(yVar);
        if (jA != -1) {
            return new h(strB, jA, l.a(b(jA)));
        }
        return new h(strB, -1L, l.a(d()));
    }

    public void a() throws IOException {
        this.f16d.flush();
    }

    public void a(p pVar, String str) throws IOException {
        if (this.f17e == 0) {
            this.f16d.a(str).a("\r\n");
            int iB = pVar.b();
            for (int i = 0; i < iB; i++) {
                this.f16d.a(pVar.a(i)).a(": ").a(pVar.b(i)).a("\r\n");
            }
            this.f16d.a("\r\n");
            this.f17e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f17e);
    }

    public y.a a(boolean z) throws IOException {
        int i = this.f17e;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.f17e);
        }
        try {
            k kVarA = k.a(e());
            y.a aVarA = new y.a().a(kVarA.a).a(kVarA.b).a(kVarA.c).a(f());
            if (z && kVarA.b == 100) {
                return null;
            }
            if (kVarA.b == 100) {
                this.f17e = 3;
                return aVarA;
            }
            this.f17e = 4;
            return aVarA;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.b);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    public r a(long j) {
        if (this.f17e == 1) {
            this.f17e = 2;
            return new e(j);
        }
        throw new IllegalStateException("state: " + this.f17e);
    }

    public s a(q qVar) throws IOException {
        if (this.f17e == 4) {
            this.f17e = 5;
            return new d(qVar);
        }
        throw new IllegalStateException("state: " + this.f17e);
    }

    public void a(i iVar) {
        com.mbridge.msdk.thrid.okio.t tVarG = iVar.g();
        iVar.a(com.mbridge.msdk.thrid.okio.t.d);
        tVarG.a();
        tVarG.b();
    }
}
