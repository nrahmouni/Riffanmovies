package com.fyber.inneractive.sdk.player.exoplayer2.extractor;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g implements r {
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.b a;
    public final int b;
    public final e c;
    public final LinkedBlockingDeque d;
    public final d e;
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f;
    public final AtomicInteger g;
    public long h;
    public com.fyber.inneractive.sdk.player.exoplayer2.o i;
    public long j;
    public com.fyber.inneractive.sdk.player.exoplayer2.upstream.a k;
    public int l;
    public boolean m;
    public f n;

    public final void a(boolean z) {
        int andSet = this.g.getAndSet(z ? 0 : 2);
        a();
        e eVar = this.c;
        eVar.m = Long.MIN_VALUE;
        eVar.n = Long.MIN_VALUE;
        if (andSet == 2) {
            this.i = null;
        }
    }

    public final void b() {
        if (this.g.getAndSet(2) == 0) {
            a();
        }
    }

    public final void c() {
        if (this.g.compareAndSet(1, 0)) {
            return;
        }
        a();
    }

    public final long d() {
        long jMax;
        e eVar = this.c;
        synchronized (eVar) {
            jMax = Math.max(eVar.m, eVar.n);
        }
        return jMax;
    }

    public final com.fyber.inneractive.sdk.player.exoplayer2.o e() {
        com.fyber.inneractive.sdk.player.exoplayer2.o oVar;
        e eVar = this.c;
        synchronized (eVar) {
            oVar = eVar.p ? null : eVar.q;
        }
        return oVar;
    }

    public final void f() {
        long j;
        e eVar = this.c;
        synchronized (eVar) {
            int i = eVar.i;
            if (i == 0) {
                j = -1;
            } else {
                int i2 = eVar.k + i;
                int i3 = eVar.a;
                int i4 = (i2 - 1) % i3;
                eVar.k = i2 % i3;
                eVar.j += i;
                eVar.i = 0;
                j = eVar.c[i4] + ((long) eVar.d[i4]);
            }
        }
        if (j != -1) {
            a(j);
        }
    }

    public g(com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar) {
        this.a = bVar;
        ((com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) bVar).getClass();
        this.b = 65536;
        this.c = new e();
        this.d = new LinkedBlockingDeque();
        this.e = new d();
        this.f = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(32);
        this.g = new AtomicInteger();
        this.l = 65536;
    }

    public final boolean a(boolean z, long j) {
        long j2;
        e eVar = this.c;
        synchronized (eVar) {
            if (eVar.i != 0) {
                long[] jArr = eVar.f;
                int i = eVar.k;
                if (j < jArr[i]) {
                    j2 = -1;
                } else {
                    if (j <= eVar.n || z) {
                        int i2 = -1;
                        int i3 = 0;
                        while (i != eVar.l && eVar.f[i] <= j) {
                            if ((eVar.e[i] & 1) != 0) {
                                i2 = i3;
                            }
                            i = (i + 1) % eVar.a;
                            i3++;
                        }
                        if (i2 != -1) {
                            int i4 = (eVar.k + i2) % eVar.a;
                            eVar.k = i4;
                            eVar.j += i2;
                            eVar.i -= i2;
                            j2 = eVar.c[i4];
                        }
                    }
                    j2 = -1;
                }
            } else {
                j2 = -1;
            }
        }
        if (j2 == -1) {
            return false;
        }
        a(j2);
        return true;
    }

    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.p pVar, com.fyber.inneractive.sdk.player.exoplayer2.decoder.c cVar, boolean z, boolean z2, long j) {
        int iO;
        long j2;
        byte b;
        e eVar = this.c;
        com.fyber.inneractive.sdk.player.exoplayer2.o oVar = this.i;
        d dVar = this.e;
        synchronized (eVar) {
            iO = 1;
            if (eVar.i != 0) {
                if (!z) {
                    com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr = eVar.h;
                    int i = eVar.k;
                    if (oVarArr[i] == oVar) {
                        if (cVar.c == null && cVar.e == 0) {
                            b = -3;
                        } else {
                            long j3 = eVar.f[i];
                            cVar.d = j3;
                            cVar.a = eVar.e[i];
                            dVar.a = eVar.d[i];
                            dVar.b = eVar.c[i];
                            dVar.d = eVar.g[i];
                            eVar.m = Math.max(eVar.m, j3);
                            int i2 = eVar.i - 1;
                            eVar.i = i2;
                            int i3 = eVar.k + 1;
                            eVar.k = i3;
                            eVar.j++;
                            if (i3 == eVar.a) {
                                eVar.k = 0;
                            }
                            if (i2 > 0) {
                                j2 = eVar.c[eVar.k];
                            } else {
                                j2 = dVar.b + ((long) dVar.a);
                            }
                            dVar.c = j2;
                            b = -4;
                        }
                    }
                }
                pVar.a = eVar.h[eVar.k];
                b = -5;
            } else if (z2) {
                cVar.a = 4;
                b = -4;
            } else {
                com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 = eVar.q;
                if (oVar2 == null || (!z && oVar2 == oVar)) {
                    b = -3;
                } else {
                    pVar.a = oVar2;
                    b = -5;
                }
            }
        }
        if (b == -5) {
            this.i = pVar.a;
            return -5;
        }
        if (b != -4) {
            if (b == -3) {
                return -3;
            }
            throw new IllegalStateException();
        }
        if (cVar.b(4)) {
            return -4;
        }
        if (cVar.d < j) {
            cVar.a = Integer.MIN_VALUE | cVar.a;
        }
        if (cVar.b(1073741824)) {
            d dVar2 = this.e;
            long j4 = dVar2.b;
            this.f.c(1);
            a(j4, this.f.a, 1);
            long j5 = j4 + 1;
            byte b2 = this.f.a[0];
            boolean z3 = (b2 & 128) != 0;
            int i4 = b2 & 127;
            com.fyber.inneractive.sdk.player.exoplayer2.decoder.b bVar = cVar.b;
            if (bVar.a == null) {
                bVar.a = new byte[16];
            }
            a(j5, bVar.a, i4);
            long j6 = j5 + ((long) i4);
            if (z3) {
                this.f.c(2);
                a(j6, this.f.a, 2);
                j6 += 2;
                iO = this.f.o();
            }
            int i5 = iO;
            com.fyber.inneractive.sdk.player.exoplayer2.decoder.b bVar2 = cVar.b;
            int[] iArr = bVar2.b;
            if (iArr == null || iArr.length < i5) {
                iArr = new int[i5];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = bVar2.c;
            if (iArr3 == null || iArr3.length < i5) {
                iArr3 = new int[i5];
            }
            int[] iArr4 = iArr3;
            if (z3) {
                int i6 = i5 * 6;
                this.f.c(i6);
                a(j6, this.f.a, i6);
                j6 += (long) i6;
                this.f.e(0);
                for (int i7 = 0; i7 < i5; i7++) {
                    iArr2[i7] = this.f.o();
                    iArr4[i7] = this.f.m();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = dVar2.a - ((int) (j6 - dVar2.b));
            }
            com.fyber.inneractive.sdk.player.exoplayer2.decoder.b bVar3 = cVar.b;
            bVar3.a(i5, iArr2, iArr4, dVar2.d, bVar3.a);
            long j7 = dVar2.b;
            int i8 = (int) (j6 - j7);
            dVar2.b = j7 + ((long) i8);
            dVar2.a -= i8;
        }
        int i9 = this.e.a;
        ByteBuffer byteBuffer = cVar.c;
        if (byteBuffer == null) {
            cVar.c = cVar.a(i9);
        } else {
            int iCapacity = byteBuffer.capacity();
            int iPosition = cVar.c.position();
            int i10 = i9 + iPosition;
            if (iCapacity < i10) {
                ByteBuffer byteBufferA = cVar.a(i10);
                if (iPosition > 0) {
                    cVar.c.position(0);
                    cVar.c.limit(iPosition);
                    byteBufferA.put(cVar.c);
                }
                cVar.c = byteBufferA;
            }
        }
        d dVar3 = this.e;
        long j8 = dVar3.b;
        ByteBuffer byteBuffer2 = cVar.c;
        int i11 = dVar3.a;
        while (i11 > 0) {
            a(j8);
            int i12 = (int) (j8 - this.h);
            int iMin = Math.min(i11, this.b - i12);
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.a) this.d.peek();
            byteBuffer2.put(aVar.a, aVar.b + i12, iMin);
            j8 += (long) iMin;
            i11 -= iMin;
        }
        a(this.e.c);
        return -4;
    }

    public final void a(long j, byte[] bArr, int i) {
        int i2 = 0;
        while (i2 < i) {
            a(j);
            int i3 = (int) (j - this.h);
            int iMin = Math.min(i - i2, this.b - i3);
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.a) this.d.peek();
            System.arraycopy(aVar.a, aVar.b + i3, bArr, i2, iMin);
            j += (long) iMin;
            i2 += iMin;
        }
    }

    public final void a(long j) {
        int i = ((int) (j - this.h)) / this.b;
        for (int i2 = 0; i2 < i; i2++) {
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar = this.a;
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.a) this.d.remove();
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.l lVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) bVar;
            synchronized (lVar) {
                com.fyber.inneractive.sdk.player.exoplayer2.upstream.a[] aVarArr = lVar.a;
                aVarArr[0] = aVar;
                lVar.a(aVarArr);
            }
            this.h += (long) this.b;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.o oVar) {
        boolean z;
        if (oVar == null) {
            oVar = null;
        }
        e eVar = this.c;
        synchronized (eVar) {
            z = true;
            try {
                if (oVar == null) {
                    eVar.p = true;
                    z = false;
                } else {
                    eVar.p = false;
                    com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 = eVar.q;
                    int i = z.a;
                    if (oVar.equals(oVar2)) {
                        z = false;
                    } else {
                        eVar.q = oVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f fVar = this.n;
        if (fVar == null || !z) {
            return;
        }
        fVar.e();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final int a(b bVar, int i, boolean z) throws InterruptedException, EOFException {
        int iA = 0;
        if (!this.g.compareAndSet(0, 1)) {
            int iMin = Math.min(bVar.f, i);
            bVar.b(iMin);
            if (iMin == 0) {
                iMin = bVar.a(b.g, 0, Math.min(i, 4096), 0, true);
            }
            if (iMin != -1) {
                bVar.c += (long) iMin;
            }
            if (iMin != -1) {
                return iMin;
            }
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        try {
            int iA2 = a(i);
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = this.k;
            byte[] bArr = aVar.a;
            int i2 = aVar.b + this.l;
            int i3 = bVar.f;
            if (i3 != 0) {
                int iMin2 = Math.min(i3, iA2);
                System.arraycopy(bVar.d, 0, bArr, i2, iMin2);
                bVar.b(iMin2);
                iA = iMin2;
            }
            if (iA == 0) {
                iA = bVar.a(bArr, i2, iA2, 0, true);
            }
            if (iA != -1) {
                bVar.c += (long) iA;
            }
            if (iA == -1) {
                if (z) {
                    c();
                    return -1;
                }
                throw new EOFException();
            }
            this.l += iA;
            this.j += (long) iA;
            c();
            return iA;
        } catch (Throwable th) {
            c();
            throw th;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(int i, com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        if (!this.g.compareAndSet(0, 1)) {
            nVar.e(nVar.b + i);
            return;
        }
        while (i > 0) {
            int iA = a(i);
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = this.k;
            nVar.a(aVar.a, aVar.b + this.l, iA);
            this.l += iA;
            this.j += (long) iA;
            i -= iA;
        }
        c();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(long j, int i, int i2, int i3, byte[] bArr) {
        if (!this.g.compareAndSet(0, 1)) {
            e eVar = this.c;
            synchronized (eVar) {
                eVar.n = Math.max(eVar.n, j);
            }
            return;
        }
        try {
            if (this.m) {
                if ((i & 1) != 0 && this.c.a(j)) {
                    this.m = false;
                }
                return;
            }
            this.c.a(j, i, (this.j - ((long) i2)) - ((long) i3), i2, bArr);
        } finally {
            c();
        }
    }

    public final void a() {
        e eVar = this.c;
        eVar.j = 0;
        eVar.k = 0;
        eVar.l = 0;
        eVar.i = 0;
        eVar.o = true;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar = this.a;
        LinkedBlockingDeque linkedBlockingDeque = this.d;
        ((com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) bVar).a((com.fyber.inneractive.sdk.player.exoplayer2.upstream.a[]) linkedBlockingDeque.toArray(new com.fyber.inneractive.sdk.player.exoplayer2.upstream.a[linkedBlockingDeque.size()]));
        this.d.clear();
        ((com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) this.a).a();
        this.h = 0L;
        this.j = 0L;
        this.k = null;
        this.l = this.b;
    }

    public final int a(int i) {
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar;
        if (this.l == this.b) {
            this.l = 0;
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.l lVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) this.a;
            synchronized (lVar) {
                lVar.c++;
                int i2 = lVar.d;
                if (i2 > 0) {
                    com.fyber.inneractive.sdk.player.exoplayer2.upstream.a[] aVarArr = lVar.e;
                    int i3 = i2 - 1;
                    lVar.d = i3;
                    aVar = aVarArr[i3];
                    aVarArr[i3] = null;
                } else {
                    aVar = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.a(0, new byte[65536]);
                }
            }
            this.k = aVar;
            this.d.add(aVar);
        }
        return Math.min(i, this.b - this.l);
    }
}
