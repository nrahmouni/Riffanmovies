package k4;

import androidx.annotation.Nullable;
import c5.p;
import com.google.android.exoplayer2.Format;
import e5.h0;
import java.io.IOException;
import o3.r;

/* JADX INFO: compiled from: InitializationChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k extends d {
    public static final r m = new r();
    public final e i;
    public e.b j;
    public long k;
    public volatile boolean l;

    public k(c5.f fVar, c5.h hVar, Format format, int i, @Nullable Object obj, e eVar) {
        super(fVar, hVar, 2, format, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.i = eVar;
    }

    public void cancelLoad() {
        this.l = true;
    }

    public void e(e.b bVar) {
        this.j = bVar;
    }

    public void load() throws InterruptedException, IOException {
        if (this.k == 0) {
            this.i.d(this.j, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            c5.h hVarE = this.a.e(this.k);
            p pVar = this.h;
            o3.d dVar = new o3.d(pVar, hVarE.e, pVar.b(hVarE));
            try {
                o3.g gVar = this.i.a;
                int iB = 0;
                while (iB == 0 && !this.l) {
                    iB = gVar.b(dVar, m);
                }
                e5.a.f(iB != 1);
                this.k = dVar.getPosition() - this.a.e;
                h0.m(this.h);
            } catch (Throwable th) {
                this.k = dVar.getPosition() - this.a.e;
                throw th;
            }
        } catch (Throwable th2) {
            h0.m(this.h);
            throw th2;
        }
    }
}
