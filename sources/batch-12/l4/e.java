package l4;

import com.google.android.exoplayer2.Format;
import e5.h0;
import i4.i0;
import j3.e0;
import java.io.IOException;

/* JADX INFO: compiled from: EventSampleStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements i0 {
    public final Format a;
    public long[] c;
    public boolean d;
    public m4.e e;
    public boolean f;
    public int g;
    public final b4.b b = new b4.b();
    public long h = -9223372036854775807L;

    public int b(e0 e0Var, m3.e eVar, boolean z) {
        if (z || !this.f) {
            e0Var.c = this.a;
            this.f = true;
            return -5;
        }
        int i = this.g;
        if (i == this.c.length) {
            if (this.d) {
                return -3;
            }
            eVar.setFlags(4);
            return -4;
        }
        this.g = i + 1;
        byte[] bArrA = this.b.a(this.e.a[i]);
        if (bArrA == null) {
            return -3;
        }
        eVar.b(bArrA.length);
        eVar.b.put(bArrA);
        eVar.d = this.c[i];
        eVar.setFlags(1);
        return -4;
    }

    public boolean isReady() {
        return true;
    }

    public void maybeThrowError() throws IOException {
    }

    public String a() {
        return this.e.a();
    }

    public void c(long j2) {
        int iE = h0.e(this.c, j2, true, false);
        this.g = iE;
        if (!(this.d && iE == this.c.length)) {
            j2 = -9223372036854775807L;
        }
        this.h = j2;
    }

    public void d(m4.e eVar, boolean z) {
        int i = this.g;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = eVar;
        long[] jArr = eVar.b;
        this.c = jArr;
        long j3 = this.h;
        if (j3 != -9223372036854775807L) {
            c(j3);
        } else if (j2 != -9223372036854775807L) {
            this.g = h0.e(jArr, j2, false, false);
        }
    }

    public int skipData(long j2) {
        int iMax = Math.max(this.g, h0.e(this.c, j2, true, false));
        int i = iMax - this.g;
        this.g = iMax;
        return i;
    }

    public e(m4.e eVar, Format format, boolean z) {
        this.a = format;
        this.e = eVar;
        this.c = eVar.b;
        d(eVar, z);
    }
}
