package k4;

import c5.p;
import com.google.android.exoplayer2.Format;
import e5.h0;
import java.io.IOException;
import o3.r;

/* JADX INFO: compiled from: ContainerMediaChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i extends a {
    public static final r t = new r();
    public final int n;
    public final long o;
    public final e p;
    public long q;
    public volatile boolean r;
    public boolean s;

    public i(c5.f fVar, c5.h hVar, Format format, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, e eVar) {
        super(fVar, hVar, format, i, obj, j, j2, j3, j4, j5);
        this.n = i2;
        this.o = j6;
        this.p = eVar;
    }

    public final void cancelLoad() {
        this.r = true;
    }

    public e.b j(c cVar) {
        return cVar;
    }

    @Override // k4.l
    public long e() {
        return this.i + ((long) this.n);
    }

    @Override // k4.l
    public boolean f() {
        return this.s;
    }

    public final void load() throws InterruptedException, IOException {
        if (this.q == 0) {
            c cVarH = h();
            cVarH.b(this.o);
            e eVar = this.p;
            e.b bVarJ = j(cVarH);
            long j = this.j;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.o;
            long j3 = this.k;
            eVar.d(bVarJ, j2, j3 == -9223372036854775807L ? -9223372036854775807L : j3 - this.o);
        }
        try {
            c5.h hVarE = this.a.e(this.q);
            p pVar = this.h;
            o3.d dVar = new o3.d(pVar, hVarE.e, pVar.b(hVarE));
            try {
                o3.g gVar = this.p.a;
                int iB = 0;
                while (iB == 0 && !this.r) {
                    iB = gVar.b(dVar, t);
                }
                e5.a.f(iB != 1);
                this.q = dVar.getPosition() - this.a.e;
                h0.m(this.h);
                this.s = true;
            } catch (Throwable th) {
                this.q = dVar.getPosition() - this.a.e;
                throw th;
            }
        } catch (Throwable th2) {
            h0.m(this.h);
            throw th2;
        }
    }
}
