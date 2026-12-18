package k4;

import com.google.android.exoplayer2.Format;
import e5.h0;
import java.io.IOException;
import o3.u;

/* JADX INFO: compiled from: SingleSampleMediaChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n extends a {
    public final int n;
    public final Format o;
    public long p;
    public boolean q;

    public void cancelLoad() {
    }

    public n(c5.f fVar, c5.h hVar, Format format, int i, Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(fVar, hVar, format, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.n = i2;
        this.o = format2;
    }

    @Override // k4.l
    public boolean f() {
        return this.q;
    }

    public void load() throws InterruptedException, IOException {
        c cVarH = h();
        cVarH.b(0L);
        u uVarTrack = cVarH.track(0, this.n);
        uVarTrack.a(this.o);
        try {
            long jB = this.h.b(this.a.e(this.p));
            if (jB != -1) {
                jB += this.p;
            }
            o3.d dVar = new o3.d(this.h, this.p, jB);
            for (int iB = 0; iB != -1; iB = uVarTrack.b(dVar, Integer.MAX_VALUE, true)) {
                this.p += (long) iB;
            }
            uVarTrack.c(this.f, 1, (int) this.p, 0, null);
            h0.m(this.h);
            this.q = true;
        } catch (Throwable th) {
            h0.m(this.h);
            throw th;
        }
    }
}
