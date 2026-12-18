package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.B;
import com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.q;
import com.fyber.inneractive.sdk.player.exoplayer2.util.v;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h extends com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.b {
    public static final AtomicInteger G = new AtomicInteger();
    public int A;
    public int B;
    public boolean C;
    public n D;
    public volatile boolean E;
    public volatile boolean F;
    public final int j;
    public final int k;
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a l;
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h m;
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.k n;
    public final boolean o;
    public final boolean p;
    public final v q;
    public final String r;
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.i s;
    public final boolean t;
    public final boolean u;
    public final List v;
    public final boolean w;
    public final com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n x;
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n y;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.i z;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar2, com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a aVar, List list, int i, Object obj, long j, long j2, int i2, int i3, boolean z, v vVar, h hVar2, byte[] bArr, byte[] bArr2) {
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.h aVar2 = (bArr == null || bArr2 == null) ? hVar : new a(hVar, bArr, bArr2);
        super(i, i2, j, j2, aVar.b, aVar2, kVar, obj);
        this.k = i3;
        this.n = kVar2;
        this.l = aVar;
        this.v = list;
        this.p = z;
        this.q = vVar;
        this.o = aVar2 instanceof a;
        String lastPathSegment = kVar.a.getLastPathSegment();
        this.r = lastPathSegment;
        boolean z2 = lastPathSegment.endsWith(".aac") || lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3") || lastPathSegment.endsWith(".mp3");
        this.w = z2;
        if (hVar2 != null) {
            this.x = hVar2.x;
            this.y = hVar2.y;
            this.s = hVar2.z;
            boolean z3 = hVar2.l != aVar;
            this.t = z3;
            this.u = hVar2.k != i3 || z3;
        } else {
            this.x = z2 ? new com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n() : null;
            this.y = z2 ? new com.fyber.inneractive.sdk.player.exoplayer2.util.n(10) : null;
            this.s = null;
            this.t = false;
            this.u = true;
        }
        this.m = hVar;
        this.j = G.getAndIncrement();
    }

    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVarA;
        bVar.e = 0;
        if (!bVar.a(this.y.a, 0, 10, true)) {
            return -9223372036854775807L;
        }
        this.y.c(10);
        if (this.y.l() != com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n.b) {
            return -9223372036854775807L;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.y;
        nVar.e(nVar.b + 3);
        int i = this.y.i();
        int i2 = i + 10;
        if (i2 > this.y.a()) {
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.y;
            byte[] bArr = nVar2.a;
            nVar2.c(i2);
            System.arraycopy(bArr, 0, this.y.a, 0, 10);
        }
        if (!bVar.a(this.y.a, 10, i, true) || (bVarA = this.x.a(i, this.y.a)) == null) {
            return -9223372036854775807L;
        }
        int length = bVarA.a.length;
        for (int i3 = 0; i3 < length; i3++) {
            com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o oVar = bVarA.a[i3];
            if (oVar instanceof q) {
                q qVar = (q) oVar;
                if ("com.apple.streaming.transportStreamTimestamp".equals(qVar.b)) {
                    System.arraycopy(qVar.c, 0, this.y.a, 0, 8);
                    this.y.c(8);
                    return this.y.g();
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void b() {
        this.E = true;
    }

    public final long c() {
        return this.B;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f3 */
    public final void load() {
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar;
        boolean z;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar2;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.i pVar;
        boolean z2;
        String strA;
        String strA2;
        int iA = 0;
        if (this.z == null && !this.w) {
            if ("text/vtt".equals(this.l.b.f) || this.r.endsWith(".webvtt") || this.r.endsWith(".vtt")) {
                pVar = new p(((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).c.y, this.q);
            } else {
                if (this.u) {
                    if (!this.r.endsWith(".mp4")) {
                        String str = this.r;
                        if (!str.startsWith(".m4", str.length() - 4)) {
                            int i = 16;
                            List listEmptyList = this.v;
                            if (listEmptyList != null) {
                                i = 48;
                            } else {
                                listEmptyList = Collections.emptyList();
                            }
                            String str2 = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).c.c;
                            if (!TextUtils.isEmpty(str2)) {
                                if (str2 != null) {
                                    String[] strArrSplit = str2.split(",");
                                    int length = strArrSplit.length;
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 < length) {
                                            strA = com.fyber.inneractive.sdk.player.exoplayer2.util.i.a(strArrSplit[i2]);
                                            if (strA != null && "audio".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(strA))) {
                                                break;
                                            } else {
                                                i2++;
                                            }
                                        } else {
                                            strA = null;
                                            break;
                                        }
                                    }
                                } else {
                                    strA = null;
                                    break;
                                }
                                if (!"audio/mp4a-latm".equals(strA)) {
                                    i |= 2;
                                }
                                if (str2 != null) {
                                    String[] strArrSplit2 = str2.split(",");
                                    int length2 = strArrSplit2.length;
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 < length2) {
                                            strA2 = com.fyber.inneractive.sdk.player.exoplayer2.util.i.a(strArrSplit2[i3]);
                                            if (strA2 != null && "video".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(strA2))) {
                                                break;
                                            } else {
                                                i3++;
                                            }
                                        } else {
                                            strA2 = null;
                                            break;
                                        }
                                    }
                                } else {
                                    strA2 = null;
                                    break;
                                }
                                if (!"video/avc".equals(strA2)) {
                                    i |= 4;
                                }
                            }
                            B b = new B(2, this.q, new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.e(i, listEmptyList));
                            z2 = true;
                            pVar = b;
                        }
                    }
                    pVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.m(this.q);
                } else {
                    pVar = this.s;
                    z2 = false;
                }
                if (z2) {
                    pVar.a(this.D);
                }
                this.z = pVar;
            }
            z2 = true;
            if (z2) {
                pVar.a(this.D);
            }
            this.z = pVar;
        }
        if (this.s != this.z && !this.C && (kVar2 = this.n) != null) {
            int i4 = this.A;
            int i5 = z.a;
            if (i4 != 0) {
                long j = kVar2.d;
                long j2 = j == -1 ? -1L : j - ((long) i4);
                Uri uri = kVar2.a;
                long j3 = kVar2.c + ((long) i4);
                kVar2 = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.k(uri, j3, j3, j2, kVar2.e, kVar2.f);
            }
            try {
                com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar = this.m;
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.b(hVar, kVar2.b, hVar.a(kVar2));
                int iA2 = 0;
                while (iA2 == 0) {
                    try {
                        if (this.E) {
                            break;
                        } else {
                            iA2 = this.z.a(bVar, null);
                        }
                    } catch (Throwable th) {
                        this.A = (int) (bVar.c - this.n.b);
                        throw th;
                    }
                }
                this.A = (int) (bVar.c - this.n.b);
                z.a(((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).h);
                this.C = true;
            } catch (Throwable th2) {
                z.a(((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).h);
                throw th2;
            }
        }
        if (this.E) {
            return;
        }
        if (this.o) {
            kVar = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).a;
            if (this.B != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            kVar = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).a;
            int i6 = this.B;
            int i7 = z.a;
            if (i6 != 0) {
                long j4 = kVar.d;
                long j5 = j4 != -1 ? j4 - ((long) i6) : -1L;
                Uri uri2 = kVar.a;
                long j6 = kVar.c + ((long) i6);
                kVar = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.k(uri2, j6, j6, j5, kVar.e, kVar.f);
            }
            z = false;
        }
        if (this.p) {
            v vVar = this.q;
            if (vVar.a == Long.MAX_VALUE) {
                vVar.c(((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).f);
            }
        } else {
            v vVar2 = this.q;
            synchronized (vVar2) {
                while (vVar2.c == -9223372036854775807L) {
                    vVar2.wait();
                }
            }
        }
        try {
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar2 = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).h;
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar2 = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.b(hVar2, kVar.b, hVar2.a(kVar));
            if (this.z == null) {
                long jA = a(bVar2);
                this.z = a(jA != -9223372036854775807L ? this.q.b(jA) : ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).f);
            }
            if (z) {
                bVar2.a(this.B);
            }
            while (iA == 0) {
                try {
                    if (this.E) {
                        break;
                    } else {
                        iA = this.z.a(bVar2, null);
                    }
                } catch (Throwable th3) {
                    this.B = (int) (bVar2.c - ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).a.b);
                    throw th3;
                }
            }
            this.B = (int) (bVar2.c - ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).a.b);
            z.a(((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).h);
            this.F = true;
        } catch (Throwable th4) {
            z.a(((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).h);
            throw th4;
        }
    }

    public final boolean a() {
        return this.E;
    }

    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.i a(long j) {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.i aVar;
        if (this.r.endsWith(".aac")) {
            aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.c(j);
        } else if (!this.r.endsWith(".ac3") && !this.r.endsWith(".ec3")) {
            if (this.r.endsWith(".mp3")) {
                aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3.c(j);
            } else {
                throw new IllegalArgumentException("Unkown extension for audio file: " + this.r);
            }
        } else {
            aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.a(j);
        }
        aVar.a(this.D);
        return aVar;
    }
}
