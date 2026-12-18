package y3;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e5.h0;
import e5.r;
import io.bidmachine.util.network.NetworkUtils;
import java.io.IOException;
import l3.q;
import o3.g;
import o3.h;
import o3.i;
import o3.k;
import o3.u;

/* JADX INFO: compiled from: WavExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class b implements g {
    public static final k f = new k() { // from class: y3.a
        public final g[] createExtractors() {
            return b.f();
        }
    };
    public i a;
    public u b;
    public InterfaceC0001b c;
    public int d = -1;
    public long e = -1L;

    /* JADX INFO: compiled from: WavExtractor.java */
    public static final class a implements InterfaceC0001b {
        public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, NetworkUtils.HTTP_TEMPORARY_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        public final i a;
        public final u b;
        public final y3.c c;
        public final int d;
        public final byte[] e;
        public final r f;
        public final int g;
        public final Format h;
        public int i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f46j;
        public int k;
        public long l;

        public static int f(int i, int i3) {
            return i * 2 * i3;
        }

        public final void b(byte[] bArr, int i, r rVar) {
            for (int i3 = 0; i3 < i; i3++) {
                for (int i4 = 0; i4 < this.c.b; i4++) {
                    c(bArr, i3, i4, rVar.a);
                }
            }
            rVar.H(e(this.d * i));
        }

        @Override // y3.b.InterfaceC0001b
        public void reset(long j2) {
            this.i = 0;
            this.f46j = j2;
            this.k = 0;
            this.l = 0L;
        }

        public a(i iVar, u uVar, y3.c cVar) throws ParserException {
            this.a = iVar;
            this.b = uVar;
            this.c = cVar;
            int iMax = Math.max(1, cVar.c / 10);
            this.g = iMax;
            r rVar = new r(cVar.g);
            rVar.q();
            int iQ = rVar.q();
            this.d = iQ;
            int i = cVar.b;
            int i3 = (((cVar.e - (i * 4)) * 8) / (cVar.f * i)) + 1;
            if (iQ == i3) {
                int iK = h0.k(iMax, iQ);
                this.e = new byte[cVar.e * iK];
                this.f = new r(iK * f(iQ, i));
                this.h = Format.o(null, "audio/raw", null, ((cVar.c * cVar.e) * 8) / iQ, f(iMax, i), cVar.b, cVar.c, 2, null, null, 0, null);
                return;
            }
            throw new ParserException("Expected frames per block: " + i3 + "; got: " + iQ);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 */
        /* JADX WARN: Code duplicated, block: B:23:0x003e */
        /* JADX WARN: Code duplicated, block: B:25:0x001b */
        /* JADX WARN: Code duplicated, block: B:7:0x0020 */
        /* JADX WARN: Code duplicated, block: B:9:0x0024 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
            ny4cht.kjvsq2: Regions stack size limit reached
            	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
            	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
            */
        @Override // y3.b.InterfaceC0001b
        public boolean a(o3.h r7, long r8) throws java.io.IOException, java.lang.InterruptedException {
            /*
                r6 = this;
                int r0 = r6.g
                int r1 = r6.k
                int r1 = r6.d(r1)
                int r0 = r0 - r1
                int r1 = r6.d
                int r0 = e5.h0.k(r0, r1)
                y3.c r1 = r6.c
                int r1 = r1.e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.e
                int r5 = r6.i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.i
                int r4 = r4 + r3
                r6.i = r4
                goto L1e
            L3e:
                int r7 = r6.i
                y3.c r8 = r6.c
                int r8 = r8.e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.e
                e5.r r9 = r6.f
                r6.b(r8, r7, r9)
                int r8 = r6.i
                y3.c r9 = r6.c
                int r9 = r9.e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.i = r8
                e5.r r7 = r6.f
                int r7 = r7.d()
                o3.u r8 = r6.b
                e5.r r9 = r6.f
                r8.d(r9, r7)
                int r8 = r6.k
                int r8 = r8 + r7
                r6.k = r8
                int r7 = r6.d(r8)
                int r8 = r6.g
                if (r7 < r8) goto L75
                r6.g(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.k
                int r7 = r6.d(r7)
                if (r7 <= 0) goto L82
                r6.g(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: y3.b.a.a(o3.h, long):boolean");
        }

        public final void c(byte[] bArr, int i, int i3, byte[] bArr2) {
            y3.c cVar = this.c;
            int i4 = cVar.e;
            int i5 = cVar.b;
            int i6 = (i * i4) + (i3 * 4);
            int i7 = (i5 * 4) + i6;
            int i8 = (i4 / i5) - 4;
            int iQ = (short) (((bArr[i6 + 1] & 255) << 8) | (bArr[i6] & 255));
            int iMin = Math.min(bArr[i6 + 2] & 255, 88);
            int i9 = n[iMin];
            int i10 = ((i * this.d * i5) + i3) * 2;
            bArr2[i10] = (byte) (iQ & 255);
            bArr2[i10 + 1] = (byte) (iQ >> 8);
            for (int i11 = 0; i11 < i8 * 2; i11++) {
                int i12 = bArr[((i11 / 8) * i5 * 4) + i7 + ((i11 / 2) % 4)] & 255;
                int i13 = i11 % 2 == 0 ? i12 & 15 : i12 >> 4;
                int i14 = ((((i13 & 7) * 2) + 1) * i9) >> 3;
                if ((i13 & 8) != 0) {
                    i14 = -i14;
                }
                iQ = h0.q(iQ + i14, -32768, 32767);
                i10 += i5 * 2;
                bArr2[i10] = (byte) (iQ & 255);
                bArr2[i10 + 1] = (byte) (iQ >> 8);
                int i15 = iMin + m[i13];
                int[] iArr = n;
                iMin = h0.q(i15, 0, iArr.length - 1);
                i9 = iArr[iMin];
            }
        }

        public final int d(int i) {
            return i / (this.c.b * 2);
        }

        public final int e(int i) {
            return f(i, this.c.b);
        }

        public final void g(int i) {
            long jR0 = this.f46j + h0.r0(this.l, 1000000L, this.c.c);
            int iE = e(i);
            this.b.c(jR0, 1, iE, this.k - iE, null);
            this.l += (long) i;
            this.k -= iE;
        }

        @Override // y3.b.InterfaceC0001b
        public void init(int i, long j2) {
            this.a.c(new e(this.c, this.d, i, j2));
            this.b.a(this.h);
        }
    }

    /* JADX INFO: renamed from: y3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WavExtractor.java */
    public interface InterfaceC0001b {
        boolean a(h hVar, long j2) throws InterruptedException, IOException;

        void init(int i, long j2) throws ParserException;

        void reset(long j2);
    }

    /* JADX INFO: compiled from: WavExtractor.java */
    public static final class c implements InterfaceC0001b {
        public final i a;
        public final u b;
        public final y3.c c;
        public final Format d;
        public final int e;
        public long f;
        public int g;
        public long h;

        public c(i iVar, u uVar, y3.c cVar, String str, int i) throws ParserException {
            this.a = iVar;
            this.b = uVar;
            this.c = cVar;
            int i3 = (cVar.b * cVar.f) / 8;
            if (cVar.e == i3) {
                int iMax = Math.max(i3, (cVar.c * i3) / 10);
                this.e = iMax;
                int i4 = cVar.c;
                this.d = Format.o(null, str, null, i3 * i4 * 8, iMax, cVar.b, i4, i, null, null, 0, null);
                return;
            }
            throw new ParserException("Expected block size: " + i3 + "; got: " + cVar.e);
        }

        @Override // y3.b.InterfaceC0001b
        public boolean a(h hVar, long j2) throws InterruptedException, IOException {
            int i;
            int i3;
            long j3 = j2;
            while (j3 > 0 && (i = this.g) < (i3 = this.e)) {
                int iB = this.b.b(hVar, (int) Math.min(i3 - i, j3), true);
                if (iB == -1) {
                    j3 = 0;
                } else {
                    this.g += iB;
                    j3 -= (long) iB;
                }
            }
            y3.c cVar = this.c;
            int i4 = cVar.e;
            int i5 = this.g / i4;
            if (i5 > 0) {
                long jR0 = this.f + h0.r0(this.h, 1000000L, cVar.c);
                int i6 = i5 * i4;
                int i7 = this.g - i6;
                this.b.c(jR0, 1, i6, i7, null);
                this.h += (long) i5;
                this.g = i7;
            }
            return j3 <= 0;
        }

        @Override // y3.b.InterfaceC0001b
        public void init(int i, long j2) {
            this.a.c(new e(this.c, 1, i, j2));
            this.b.a(this.d);
        }

        @Override // y3.b.InterfaceC0001b
        public void reset(long j2) {
            this.f = j2;
            this.g = 0;
            this.h = 0L;
        }
    }

    public static /* synthetic */ g[] f() {
        return new g[]{new b()};
    }

    public void release() {
    }

    public void c(i iVar) {
        this.a = iVar;
        this.b = iVar.track(0, 1);
        iVar.endTracks();
    }

    public final void e() {
        e5.a.h(this.b);
        h0.i(this.a);
    }

    public void seek(long j2, long j3) {
        InterfaceC0001b interfaceC0001b = this.c;
        if (interfaceC0001b != null) {
            interfaceC0001b.reset(j3);
        }
    }

    public boolean a(h hVar) throws InterruptedException, IOException {
        if (d.a(hVar) != null) {
            return true;
        }
        return false;
    }

    public int b(h hVar, o3.r rVar) throws InterruptedException, IOException {
        boolean z;
        e();
        if (this.c == null) {
            y3.c cVarA = d.a(hVar);
            if (cVarA != null) {
                int i = cVarA.a;
                if (i == 17) {
                    this.c = new a(this.a, this.b, cVarA);
                } else if (i == 6) {
                    this.c = new c(this.a, this.b, cVarA, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.c = new c(this.a, this.b, cVarA, "audio/g711-mlaw", -1);
                } else {
                    int iA = q.a(i, cVarA.f);
                    if (iA != 0) {
                        this.c = new c(this.a, this.b, cVarA, "audio/raw", iA);
                    } else {
                        throw new ParserException("Unsupported WAV format type: " + cVarA.a);
                    }
                }
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (this.d == -1) {
            Pair pairB = d.b(hVar);
            this.d = ((Long) pairB.first).intValue();
            long jLongValue = ((Long) pairB.second).longValue();
            this.e = jLongValue;
            this.c.init(this.d, jLongValue);
        } else if (hVar.getPosition() == 0) {
            hVar.skipFully(this.d);
        }
        if (this.e != -1) {
            z = true;
        } else {
            z = false;
        }
        e5.a.f(z);
        if (this.c.a(hVar, this.e - hVar.getPosition())) {
            return -1;
        }
        return 0;
    }
}
