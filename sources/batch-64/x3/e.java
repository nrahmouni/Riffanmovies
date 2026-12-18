package x3;

import java.io.IOException;

/* JADX INFO: compiled from: Ac4Extractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e implements o3.g {
    public static final o3.k d = new o3.k() { // from class: x3.d
        public final o3.g[] createExtractors() {
            return e.e();
        }
    };
    public final f a = new f();
    public final e5.r b = new e5.r(16384);
    public boolean c;

    public static /* synthetic */ o3.g[] e() {
        return new o3.g[]{new e()};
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
            hVar.peekFully(rVar.a, 0, 7);
            rVar.L(0);
            int iE = rVar.E();
            if (iE == 44096 || iE == 44097) {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iE2 = l3.b.e(rVar.a, iE);
                if (iE2 == -1) {
                    return false;
                }
                hVar.advancePeekPosition(iE2 - 7);
            } else {
                hVar.resetPeekPosition();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                hVar.advancePeekPosition(i3);
                i2 = 0;
            }
        }
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        int i = hVar.read(this.b.a, 0, 16384);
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
