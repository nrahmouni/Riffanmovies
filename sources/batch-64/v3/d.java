package v3;

import com.google.android.exoplayer2.ParserException;
import e5.r;
import java.io.IOException;
import o3.k;
import o3.u;

/* JADX INFO: compiled from: OggExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d implements o3.g {
    public static final k d = new k() { // from class: v3.c
        public final o3.g[] createExtractors() {
            return d.e();
        }
    };
    public o3.i a;
    public i b;
    public boolean c;

    public static /* synthetic */ o3.g[] e() {
        return new o3.g[]{new d()};
    }

    public static r f(r rVar) {
        rVar.L(0);
        return rVar;
    }

    public void release() {
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        if (this.b == null) {
            if (!g(hVar)) {
                throw new ParserException("Failed to determine bitstream type");
            }
            hVar.resetPeekPosition();
        }
        if (!this.c) {
            u uVarTrack = this.a.track(0, 1);
            this.a.endTracks();
            this.b.c(this.a, uVarTrack);
            this.c = true;
        }
        return this.b.f(hVar, rVar);
    }

    public void c(o3.i iVar) {
        this.a = iVar;
    }

    public final boolean g(o3.h hVar) throws InterruptedException, IOException {
        f fVar = new f();
        if (fVar.a(hVar, true) && (fVar.b & 2) == 2) {
            int iMin = Math.min(fVar.i, 8);
            r rVar = new r(iMin);
            hVar.peekFully(rVar.a, 0, iMin);
            if (b.o(f(rVar))) {
                this.b = new b();
            } else if (j.p(f(rVar))) {
                this.b = new j();
            } else if (h.n(f(rVar))) {
                this.b = new h();
            }
            return true;
        }
        return false;
    }

    public void seek(long j, long j2) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.k(j, j2);
        }
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        try {
            return g(hVar);
        } catch (ParserException unused) {
            return false;
        }
    }
}
