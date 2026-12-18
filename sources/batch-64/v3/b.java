package v3;

import e5.h0;
import e5.r;
import java.io.IOException;
import java.util.Arrays;
import o3.l;
import o3.m;
import o3.n;
import o3.s;

/* JADX INFO: compiled from: FlacReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends i {
    public e5.h n;
    public a o;

    /* JADX INFO: compiled from: FlacReader.java */
    public class a implements g {
        public long a = -1L;
        public long b = -1L;

        public a() {
        }

        @Override // v3.g
        public long a(o3.h hVar) throws InterruptedException, IOException {
            long j = this.b;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.b = -1L;
            return j2;
        }

        public void b(long j) {
            this.a = j;
        }

        @Override // v3.g
        public s createSeekMap() {
            e5.a.f(this.a != -1);
            return new n(b.this.n, this.a);
        }

        @Override // v3.g
        public void startSeek(long j) {
            e5.a.e(b.this.n.k);
            long[] jArr = b.this.n.k.a;
            this.b = jArr[h0.h(jArr, j, true, true)];
        }
    }

    public static boolean n(byte[] bArr) {
        return bArr[0] == -1;
    }

    public long e(r rVar) {
        if (n(rVar.a)) {
            return m(rVar);
        }
        return -1L;
    }

    public boolean h(r rVar, long j, i.b bVar) {
        byte[] bArr = rVar.a;
        if (this.n == null) {
            this.n = new e5.h(bArr, 17);
            bVar.a = this.n.i(Arrays.copyOfRange(bArr, 9, rVar.d()), null);
            return true;
        }
        if ((bArr[0] & 127) == 3) {
            this.o = new a();
            this.n = this.n.c(m.g(rVar));
            return true;
        }
        if (!n(bArr)) {
            return true;
        }
        a aVar = this.o;
        if (aVar != null) {
            aVar.b(j);
            bVar.b = this.o;
        }
        return false;
    }

    public final int m(r rVar) {
        int i = (rVar.a[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            rVar.M(4);
            rVar.F();
        }
        int iJ = l.j(rVar, i);
        rVar.L(0);
        return iJ;
    }

    public static boolean o(r rVar) {
        if (rVar.a() >= 5 && rVar.y() == 127 && rVar.A() == 1179402563) {
            return true;
        }
        return false;
    }

    public void j(boolean z) {
        super.j(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
