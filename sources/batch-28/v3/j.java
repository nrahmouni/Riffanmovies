package v3;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e5.r;
import java.io.IOException;
import java.util.ArrayList;
import o3.w;

/* JADX INFO: compiled from: VorbisReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class j extends i {
    public a n;
    public int o;
    public boolean p;
    public w.d q;
    public w.b r;

    @VisibleForTesting
    public static int n(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    public static boolean p(r rVar) {
        try {
            return w.l(1, rVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: VorbisReader.java */
    public static final class a {
        public final w.d a;
        public final w.b b;
        public final byte[] c;
        public final w.c[] d;
        public final int e;

        public a(w.d dVar, w.b bVar, byte[] bArr, w.c[] cVarArr, int i) {
            this.a = dVar;
            this.b = bVar;
            this.c = bArr;
            this.d = cVarArr;
            this.e = i;
        }
    }

    public static int m(byte b, a aVar) {
        return !aVar.d[n(b, aVar.e, 1)].a ? aVar.a.g : aVar.a.h;
    }

    public long e(r rVar) {
        byte b = rVar.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        int iM = m(b, this.n);
        long j = this.p ? (this.o + iM) / 4 : 0;
        l(rVar, j);
        this.p = true;
        this.o = iM;
        return j;
    }

    public boolean h(r rVar, long j, i.b bVar) throws InterruptedException, IOException {
        if (this.n != null) {
            return false;
        }
        a aVarO = o(rVar);
        this.n = aVarO;
        if (aVarO == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.n.a.j);
        arrayList.add(this.n.c);
        w.d dVar = this.n.a;
        bVar.a = Format.p(null, "audio/vorbis", null, dVar.e, -1, dVar.b, (int) dVar.c, arrayList, null, 0, null);
        return true;
    }

    @VisibleForTesting
    public a o(r rVar) throws IOException {
        if (this.q == null) {
            this.q = w.j(rVar);
            return null;
        }
        if (this.r == null) {
            this.r = w.h(rVar);
            return null;
        }
        byte[] bArr = new byte[rVar.d()];
        System.arraycopy(rVar.a, 0, bArr, 0, rVar.d());
        w.c[] cVarArrK = w.k(rVar, this.q.b);
        return new a(this.q, this.r, bArr, cVarArrK, w.a(cVarArrK.length - 1));
    }

    @VisibleForTesting
    public static void l(r rVar, long j) {
        rVar.K(rVar.d() + 4);
        rVar.a[rVar.d() - 4] = (byte) (j & 255);
        rVar.a[rVar.d() - 3] = (byte) ((j >>> 8) & 255);
        rVar.a[rVar.d() - 2] = (byte) ((j >>> 16) & 255);
        rVar.a[rVar.d() - 1] = (byte) ((j >>> 24) & 255);
    }

    public void d(long j) {
        boolean z;
        super.d(j);
        int i = 0;
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        w.d dVar = this.q;
        if (dVar != null) {
            i = dVar.g;
        }
        this.o = i;
    }

    public void j(boolean z) {
        super.j(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
