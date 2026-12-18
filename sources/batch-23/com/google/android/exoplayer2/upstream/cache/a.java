package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import c5.f;
import c5.h;
import c5.q;
import com.google.android.exoplayer2.upstream.DataSourceException;
import d5.d;
import d5.e;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CacheDataSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a implements f {
    public final Cache a;
    public final f b;

    @Nullable
    public final f c;
    public final f d;
    public final d5.a e;

    @Nullable
    public final InterfaceC0023a f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    @Nullable
    public f j;
    public boolean k;

    @Nullable
    public Uri l;

    @Nullable
    public Uri m;
    public int n;

    @Nullable
    public byte[] o;
    public Map<String, String> p;
    public int q;

    @Nullable
    public String r;
    public long s;
    public long t;
    public boolean u;
    public boolean v;
    public long w;
    public long x;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.cache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheDataSource.java */
    public interface InterfaceC0023a {
        void onCacheIgnored(int i);

        void onCachedBytesRead(long j, long j2);
    }

    public void close() throws IOException {
        this.l = null;
        this.m = null;
        this.n = 1;
        this.o = null;
        this.p = Collections.emptyMap();
        this.q = 0;
        this.s = 0L;
        this.r = null;
        j();
        try {
            c();
        } catch (Throwable th) {
            e(th);
            throw th;
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.t == 0) {
            return -1;
        }
        try {
            if (this.s >= this.x) {
                l(true);
            }
            int i3 = this.j.read(bArr, i, i2);
            if (i3 != -1) {
                if (g()) {
                    this.w += (long) i3;
                }
                long j = i3;
                this.s += j;
                long j2 = this.t;
                if (j2 != -1) {
                    this.t = j2 - j;
                }
            } else {
                if (!this.k) {
                    long j3 = this.t;
                    if (j3 <= 0) {
                        if (j3 == -1) {
                        }
                    }
                    c();
                    l(false);
                    return read(bArr, i, i2);
                }
                m();
            }
            return i3;
        } catch (IOException e) {
            if (this.k && b.c(e)) {
                m();
                return -1;
            }
            e(e);
            throw e;
        } catch (Throwable th) {
            e(th);
            throw th;
        }
    }

    public void a(q qVar) {
        this.b.a(qVar);
        this.d.a(qVar);
    }

    public long b(h hVar) throws IOException {
        try {
            String strA = this.e.a(hVar);
            this.r = strA;
            Uri uri = hVar.a;
            this.l = uri;
            this.m = d(this.a, strA, uri);
            this.n = hVar.b;
            this.o = hVar.c;
            this.p = hVar.d;
            this.q = hVar.i;
            this.s = hVar.f;
            int iN = n(hVar);
            boolean z = iN != -1;
            this.v = z;
            if (z) {
                k(iN);
            }
            long j = hVar.g;
            if (j != -1 || this.v) {
                this.t = j;
            } else {
                long jB = d.b(this.a.getContentMetadata(this.r));
                this.t = jB;
                if (jB != -1) {
                    long j2 = jB - hVar.f;
                    this.t = j2;
                    if (j2 <= 0) {
                        throw new DataSourceException(0);
                    }
                }
            }
            l(false);
            return this.t;
        } catch (Throwable th) {
            e(th);
            throw th;
        }
    }

    public final void c() throws IOException {
        f fVar = this.j;
        if (fVar == null) {
            return;
        }
        try {
            fVar.close();
        } finally {
            this.j = null;
            this.k = false;
        }
    }

    public final boolean f() {
        return this.j == this.d;
    }

    public final boolean g() {
        return this.j == this.b;
    }

    @Nullable
    public Uri getUri() {
        return this.m;
    }

    public final boolean i() {
        return this.j == this.c;
    }

    public final void j() {
        InterfaceC0023a interfaceC0023a = this.f;
        if (interfaceC0023a == null || this.w <= 0) {
            return;
        }
        interfaceC0023a.onCachedBytesRead(this.a.getCacheSpace(), this.w);
        this.w = 0L;
    }

    public final void k(int i) {
        InterfaceC0023a interfaceC0023a = this.f;
        if (interfaceC0023a != null) {
            interfaceC0023a.onCacheIgnored(i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(boolean r17) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = r0.v
            if (r1 == 0) goto L7
            goto L2b
        L7:
            boolean r1 = r0.g
            if (r1 == 0) goto L22
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r0.a     // Catch: java.lang.InterruptedException -> L15
            java.lang.String r2 = r0.r     // Catch: java.lang.InterruptedException -> L15
            long r3 = r0.s     // Catch: java.lang.InterruptedException -> L15
            r1.startReadWrite(r2, r3)     // Catch: java.lang.InterruptedException -> L15
            goto L2b
        L15:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
            java.io.InterruptedIOException r1 = new java.io.InterruptedIOException
            r1.<init>()
            throw r1
        L22:
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r0.a
            java.lang.String r2 = r0.r
            long r3 = r0.s
            r1.startReadWriteNonBlocking(r2, r3)
        L2b:
            c5.f r1 = r0.d
            c5.h r15 = new c5.h
            android.net.Uri r3 = r0.l
            int r4 = r0.n
            byte[] r5 = r0.o
            long r8 = r0.s
            long r10 = r0.t
            java.lang.String r12 = r0.r
            int r13 = r0.q
            java.util.Map<java.lang.String, java.lang.String> r14 = r0.p
            r2 = r15
            r6 = r8
            r2.<init>(r3, r4, r5, r6, r8, r10, r12, r13, r14)
            boolean r2 = r0.v
            if (r2 != 0) goto L53
            c5.f r2 = r0.d
            if (r1 != r2) goto L53
            long r2 = r0.s
            r4 = 102400(0x19000, double:5.05923E-319)
            long r2 = r2 + r4
            goto L58
        L53:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L58:
            r0.x = r2
            r2 = 0
            if (r17 == 0) goto L6e
            boolean r3 = r16.f()
            e5.a.f(r3)
            c5.f r3 = r0.d
            if (r1 != r3) goto L69
            return
        L69:
            r16.c()     // Catch: java.lang.Throwable -> L6d
            goto L6e
        L6d:
            throw r2
        L6e:
            r0.j = r1
            long r3 = r15.g
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 1
            if (r3 != 0) goto L7b
            r3 = r4
            goto L7c
        L7b:
            r3 = 0
        L7c:
            r0.k = r3
            long r7 = r1.b(r15)
            d5.e r1 = new d5.e
            r1.<init>()
            boolean r3 = r0.k
            if (r3 == 0) goto L97
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r3 == 0) goto L97
            r0.t = r7
            long r5 = r0.s
            long r5 = r5 + r7
            d5.e.e(r1, r5)
        L97:
            boolean r3 = r16.h()
            if (r3 == 0) goto Lb3
            c5.f r3 = r0.j
            android.net.Uri r3 = r3.getUri()
            r0.m = r3
            android.net.Uri r5 = r0.l
            boolean r3 = r5.equals(r3)
            r3 = r3 ^ r4
            if (r3 == 0) goto Lb0
            android.net.Uri r2 = r0.m
        Lb0:
            d5.e.f(r1, r2)
        Lb3:
            boolean r2 = r16.i()
            if (r2 == 0) goto Lc0
            com.google.android.exoplayer2.upstream.cache.Cache r2 = r0.a
            java.lang.String r3 = r0.r
            r2.a(r3, r1)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.a.l(boolean):void");
    }

    public final void m() throws IOException {
        this.t = 0L;
        if (i()) {
            e eVar = new e();
            e.e(eVar, this.s);
            this.a.a(this.r, eVar);
        }
    }

    public final int n(h hVar) {
        if (this.h && this.u) {
            return 0;
        }
        return (this.i && hVar.g == -1) ? 1 : -1;
    }

    public static Uri d(Cache cache, String str, Uri uri) {
        Uri uriA = d.a(cache.getContentMetadata(str));
        if (uriA != null) {
            return uriA;
        }
        return uri;
    }

    public final void e(Throwable th) {
        if (g() || (th instanceof Cache.CacheException)) {
            this.u = true;
        }
    }

    public Map<String, List<String>> getResponseHeaders() {
        if (h()) {
            return this.d.getResponseHeaders();
        }
        return Collections.emptyMap();
    }

    public final boolean h() {
        return !g();
    }
}
