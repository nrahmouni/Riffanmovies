package x3;

import java.io.IOException;

/* JADX INFO: compiled from: Ac3Extractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b implements o3.g {
    public static final o3.k d = new o3.k() { // from class: x3.a
        public final o3.g[] createExtractors() {
            return b.e();
        }
    };
    public final c a = new c();
    public final e5.r b = new e5.r(2786);
    public boolean c;

    public static /* synthetic */ o3.g[] e() {
        return new o3.g[]{new b()};
    }

    public void release() {
    }

    public void seek(long j, long j2) {
        this.c = false;
        this.a.seek();
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        e5.r rVar = new e5.r(10);
        int i = 0;
        while (true) {
            hVar.peekFully(rVar.a, 0, 10);
            rVar.L(0);
            if (rVar.B() != 4801587) {
                break;
            }
            rVar.M(3);
            int iX = rVar.x();
            i += iX + 10;
            hVar.advancePeekPosition(iX);
        }
        hVar.resetPeekPosition();
        hVar.advancePeekPosition(i);
        int i2 = 0;
        int i3 = i;
        while (true) {
            hVar.peekFully(rVar.a, 0, 6);
            rVar.L(0);
            if (rVar.E() != 2935) {
                hVar.resetPeekPosition();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                hVar.advancePeekPosition(i3);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iF = l3.a.f(rVar.a);
                if (iF == -1) {
                    return false;
                }
                hVar.advancePeekPosition(iF - 6);
            }
        }
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        int i = hVar.read(this.b.a, 0, 2786);
        if (i == -1) {
            return -1;
        }
        this.b.L(0);
        this.b.K(i);
        if (!this.c) {
            this.a.packetStarted(0L, 4);
            this.c = true;
        }
        this.a.a(this.b);
        return 0;
    }

    public void c(o3.i iVar) {
        this.a.b(iVar, new h0.d(0, 1));
        iVar.endTracks();
        iVar.c(new o3.s.b(-9223372036854775807L));
    }
}
