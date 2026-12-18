package x3;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: H262Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class n implements m {
    public static final double[] q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public o3.u b;
    public boolean c;
    public long d;
    public final j0 e;
    public final e5.r f;
    public final boolean[] g;
    public final a h;
    public final t i;
    public long j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;

    /* JADX INFO: compiled from: H262Reader.java */
    public static final class a {
        public static final byte[] e = {0, 0, 1};
        public boolean a;
        public int b;
        public int c;
        public byte[] d;

        public void c() {
            this.a = false;
            this.b = 0;
            this.c = 0;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.d;
                int length = bArr2.length;
                int i4 = this.b;
                if (length < i4 + i3) {
                    this.d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.d, this.b, i3);
                this.b += i3;
            }
        }

        public boolean b(int i, int i2) {
            if (this.a) {
                int i3 = this.b - i2;
                this.b = i3;
                if (this.c != 0 || i != 181) {
                    this.a = false;
                    return true;
                }
                this.c = i3;
            } else if (i == 179) {
                this.a = true;
            }
            byte[] bArr = e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public a(int i) {
            this.d = new byte[i];
        }
    }

    public n() {
        this(null);
    }

    @Override // x3.m
    public void packetFinished() {
    }

    public n(j0 j0Var) {
        this.e = j0Var;
        this.g = new boolean[4];
        this.h = new a(128);
        if (j0Var != null) {
            this.i = new t(178, 128);
            this.f = new e5.r();
        } else {
            this.i = null;
            this.f = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006a */
    /* JADX WARN: Code duplicated, block: B:17:0x006f */
    /* JADX WARN: Code duplicated, block: B:19:0x007e */
    public static Pair<Format, Long> c(a aVar, String str) {
        float f;
        int i;
        float f2;
        long j;
        int i2;
        double[] dArr;
        double d;
        int i3;
        int i4;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.d, aVar.b);
        int i5 = bArrCopyOf[4] & 255;
        int i6 = bArrCopyOf[5] & 255;
        int i7 = (i5 << 4) | (i6 >> 4);
        int i8 = ((i6 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i9 = (bArrCopyOf[7] & 240) >> 4;
        if (i9 == 2) {
            f = i8 * 4;
            i = i7 * 3;
        } else {
            if (i9 != 3) {
                if (i9 != 4) {
                    f2 = 1.0f;
                } else {
                    f = i8 * 121;
                    i = i7 * 100;
                }
                Format formatB = Format.B(str, "video/mpeg2", null, -1, -1, i7, i8, -1.0f, Collections.singletonList(bArrCopyOf), -1, f2, null);
                j = 0;
                i2 = (bArrCopyOf[7] & 15) - 1;
                if (i2 >= 0) {
                    dArr = q;
                    if (i2 < dArr.length) {
                        d = dArr[i2];
                        byte b = bArrCopyOf[aVar.c + 9];
                        i3 = (b & 96) >> 5;
                        i4 = b & 31;
                        if (i3 != i4) {
                            d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                        }
                        j = (long) (1000000.0d / d);
                    }
                }
                return Pair.create(formatB, Long.valueOf(j));
            }
            f = i8 * 16;
            i = i7 * 9;
        }
        f2 = f / i;
        Format formatB2 = Format.B(str, "video/mpeg2", null, -1, -1, i7, i8, -1.0f, Collections.singletonList(bArrCopyOf), -1, f2, null);
        j = 0;
        i2 = (bArrCopyOf[7] & 15) - 1;
        if (i2 >= 0) {
            dArr = q;
            if (i2 < dArr.length) {
                d = dArr[i2];
                byte b2 = bArrCopyOf[aVar.c + 9];
                i3 = (b2 & 96) >> 5;
                i4 = b2 & 31;
                if (i3 != i4) {
                    d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                }
                j = (long) (1000000.0d / d);
            }
        }
        return Pair.create(formatB2, Long.valueOf(j));
    }

    @Override // x3.m
    public void a(e5.r rVar) {
        int i;
        int iC = rVar.c();
        int iD = rVar.d();
        byte[] bArr = rVar.a;
        this.j += (long) rVar.a();
        this.b.d(rVar, rVar.a());
        while (true) {
            int iC2 = e5.o.c(bArr, iC, iD, this.g);
            if (iC2 == iD) {
                break;
            }
            int i2 = iC2 + 3;
            int i3 = rVar.a[i2] & 255;
            int i4 = iC2 - iC;
            if (!this.c) {
                if (i4 > 0) {
                    this.h.a(bArr, iC, iC2);
                }
                if (this.h.b(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<Format, Long> pairC = c(this.h, this.a);
                    this.b.a((Format) pairC.first);
                    this.d = ((Long) pairC.second).longValue();
                    this.c = true;
                }
            }
            if (this.e != null) {
                if (i4 > 0) {
                    this.i.a(bArr, iC, iC2);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.i.b(i)) {
                    t tVar = this.i;
                    this.f.J(this.i.d, e5.o.k(tVar.d, tVar.e));
                    this.e.a(this.n, this.f);
                }
                if (i3 == 178 && rVar.a[iC2 + 2] == 1) {
                    this.i.e(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = iD - iC2;
                if (this.k && this.p && this.c) {
                    this.b.c(this.n, this.o ? 1 : 0, ((int) (this.j - this.m)) - i5, i5, null);
                }
                boolean z = this.k;
                if (!z || this.p) {
                    this.m = this.j - ((long) i5);
                    long j = this.l;
                    if (j == -9223372036854775807L) {
                        j = z ? this.n + this.d : 0L;
                    }
                    this.n = j;
                    this.o = false;
                    this.l = -9223372036854775807L;
                    this.k = true;
                }
                this.p = i3 == 0;
            } else if (i3 == 184) {
                this.o = true;
            }
            iC = i2;
        }
        if (!this.c) {
            this.h.a(bArr, iC, iD);
        }
        if (this.e != null) {
            this.i.a(bArr, iC, iD);
        }
    }

    @Override // x3.m
    public void packetStarted(long j, int i) {
        this.l = j;
    }

    @Override // x3.m
    public void seek() {
        e5.o.a(this.g);
        this.h.c();
        if (this.e != null) {
            this.i.d();
        }
        this.j = 0L;
        this.k = false;
    }

    @Override // x3.m
    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        this.a = dVar.b();
        this.b = iVar.track(dVar.c(), 2);
        j0 j0Var = this.e;
        if (j0Var != null) {
            j0Var.b(iVar, dVar);
        }
    }
}
