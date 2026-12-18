package i4;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: SampleDataQueue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g0 {
    public final c5.b a;
    public final int b;
    public final e5.r c;
    public a d;
    public a e;
    public a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f32g;

    /* JADX INFO: compiled from: SampleDataQueue.java */
    public static final class a {
        public final long a;
        public final long b;
        public boolean c;

        @Nullable
        public c5.a d;

        @Nullable
        public a e;

        public a a() {
            this.d = null;
            a aVar = this.e;
            this.e = null;
            return aVar;
        }

        public void b(c5.a aVar, a aVar2) {
            this.d = aVar;
            this.e = aVar2;
            this.c = true;
        }

        public int c(long j2) {
            return ((int) (j2 - this.a)) + this.d.b;
        }

        public a(long j2, int i) {
            this.a = j2;
            this.b = j2 + ((long) i);
        }
    }

    public final void a(long j2) {
        while (true) {
            a aVar = this.e;
            if (j2 < aVar.b) {
                return;
            } else {
                this.e = aVar.e;
            }
        }
    }

    public final void b(a aVar) {
        if (aVar.c) {
            a aVar2 = this.f;
            boolean z = aVar2.c;
            int i = (z ? 1 : 0) + (((int) (aVar2.a - aVar.a)) / this.b);
            c5.a[] aVarArr = new c5.a[i];
            for (int i2 = 0; i2 < i; i2++) {
                aVarArr[i2] = aVar.d;
                aVar = aVar.a();
            }
            this.a.a(aVarArr);
        }
    }

    public void c(long j2) {
        a aVar;
        if (j2 == -1) {
            return;
        }
        while (true) {
            aVar = this.d;
            if (j2 < aVar.b) {
                break;
            }
            this.a.b(aVar.d);
            this.d = this.d.a();
        }
        if (this.e.a < aVar.a) {
            this.e = aVar;
        }
    }

    public void d(long j2) {
        this.f32g = j2;
        if (j2 != 0) {
            a aVar = this.d;
            if (j2 != aVar.a) {
                while (this.f32g > aVar.b) {
                    aVar = aVar.e;
                }
                a aVar2 = aVar.e;
                b(aVar2);
                a aVar3 = new a(aVar.b, this.b);
                aVar.e = aVar3;
                if (this.f32g == aVar.b) {
                    aVar = aVar3;
                }
                this.f = aVar;
                if (this.e == aVar2) {
                    this.e = aVar3;
                    return;
                }
                return;
            }
        }
        b(this.d);
        a aVar4 = new a(this.f32g, this.b);
        this.d = aVar4;
        this.e = aVar4;
        this.f = aVar4;
    }

    public long e() {
        return this.f32g;
    }

    public final void f(int i) {
        long j2 = this.f32g + ((long) i);
        this.f32g = j2;
        a aVar = this.f;
        if (j2 == aVar.b) {
            this.f = aVar.e;
        }
    }

    public final int g(int i) {
        a aVar = this.f;
        if (!aVar.c) {
            aVar.b(this.a.allocate(), new a(this.f.b, this.b));
        }
        return Math.min(i, (int) (this.f.b - this.f32g));
    }

    public final void j(m3.e eVar, h0.a aVar) {
        long j2 = aVar.b;
        int iE = 1;
        this.c.H(1);
        i(j2, this.c.a, 1);
        long j4 = j2 + 1;
        byte b = this.c.a[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        m3.b bVar = eVar.a;
        byte[] bArr = bVar.a;
        if (bArr == null) {
            bVar.a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        i(j4, bVar.a, i);
        long j5 = j4 + ((long) i);
        if (z) {
            this.c.H(2);
            i(j5, this.c.a, 2);
            j5 += 2;
            iE = this.c.E();
        }
        int i2 = iE;
        int[] iArr = bVar.d;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = bVar.e;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            this.c.H(i3);
            i(j5, this.c.a, i3);
            j5 += (long) i3;
            this.c.L(0);
            for (int i5 = 0; i5 < i2; i5++) {
                iArr2[i5] = this.c.E();
                iArr4[i5] = this.c.C();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar.a - ((int) (j5 - aVar.b));
        }
        o3.u.a aVar2 = aVar.c;
        bVar.b(i2, iArr2, iArr4, aVar2.b, bVar.a, aVar2.a, aVar2.c, aVar2.d);
        long j6 = aVar.b;
        int i6 = (int) (j5 - j6);
        aVar.b = j6 + ((long) i6);
        aVar.a -= i6;
    }

    public void l() {
        b(this.d);
        a aVar = new a(0L, this.b);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
        this.f32g = 0L;
        this.a.trim();
    }

    public void m() {
        this.e = this.d;
    }

    public void o(e5.r rVar, int i) {
        while (i > 0) {
            int iG = g(i);
            a aVar = this.f;
            rVar.h(aVar.d.a, aVar.c(this.f32g), iG);
            i -= iG;
            f(iG);
        }
    }

    public g0(c5.b bVar) {
        this.a = bVar;
        int individualAllocationLength = bVar.getIndividualAllocationLength();
        this.b = individualAllocationLength;
        this.c = new e5.r(32);
        a aVar = new a(0L, individualAllocationLength);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
    }

    public final void h(long j2, ByteBuffer byteBuffer, int i) {
        a(j2);
        while (i > 0) {
            int iMin = Math.min(i, (int) (this.e.b - j2));
            a aVar = this.e;
            byteBuffer.put(aVar.d.a, aVar.c(j2), iMin);
            i -= iMin;
            j2 += (long) iMin;
            a aVar2 = this.e;
            if (j2 == aVar2.b) {
                this.e = aVar2.e;
            }
        }
    }

    public final void i(long j2, byte[] bArr, int i) {
        a(j2);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (this.e.b - j2));
            a aVar = this.e;
            System.arraycopy(aVar.d.a, aVar.c(j2), bArr, i - i2, iMin);
            i2 -= iMin;
            j2 += (long) iMin;
            a aVar2 = this.e;
            if (j2 == aVar2.b) {
                this.e = aVar2.e;
            }
        }
    }

    public void k(m3.e eVar, h0.a aVar) {
        if (eVar.d()) {
            j(eVar, aVar);
        }
        if (eVar.hasSupplementalData()) {
            this.c.H(4);
            i(aVar.b, this.c.a, 4);
            int iC = this.c.C();
            aVar.b += 4;
            aVar.a -= 4;
            eVar.b(iC);
            h(aVar.b, eVar.b, iC);
            aVar.b += (long) iC;
            int i = aVar.a - iC;
            aVar.a = i;
            eVar.g(i);
            h(aVar.b, eVar.e, aVar.a);
            return;
        }
        eVar.b(aVar.a);
        h(aVar.b, eVar.b, aVar.a);
    }

    public int n(o3.h hVar, int i, boolean z) throws InterruptedException, IOException {
        int iG = g(i);
        a aVar = this.f;
        int i2 = hVar.read(aVar.d.a, aVar.c(this.f32g), iG);
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        f(i2);
        return i2;
    }
}
