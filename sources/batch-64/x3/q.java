package x3;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: Id3Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class q implements m {
    public final e5.r a = new e5.r(10);
    public o3.u b;
    public boolean c;
    public long d;
    public int e;
    public int f;

    @Override // x3.m
    public void seek() {
        this.c = false;
    }

    @Override // x3.m
    public void a(e5.r rVar) {
        if (this.c) {
            int iA = rVar.a();
            int i = this.f;
            if (i < 10) {
                int iMin = Math.min(iA, 10 - i);
                System.arraycopy(rVar.a, rVar.c(), this.a.a, this.f, iMin);
                if (this.f + iMin == 10) {
                    this.a.L(0);
                    if (73 != this.a.y() || 68 != this.a.y() || 51 != this.a.y()) {
                        e5.k.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.c = false;
                        return;
                    } else {
                        this.a.M(3);
                        this.e = this.a.x() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.e - this.f);
            this.b.d(rVar, iMin2);
            this.f += iMin2;
        }
    }

    @Override // x3.m
    public void packetFinished() {
        int i;
        if (this.c && (i = this.e) != 0 && this.f == i) {
            this.b.c(this.d, 1, i, 0, null);
            this.c = false;
        }
    }

    @Override // x3.m
    public void packetStarted(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.c = true;
        this.d = j;
        this.e = 0;
        this.f = 0;
    }

    @Override // x3.m
    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        o3.u uVarTrack = iVar.track(dVar.c(), 4);
        this.b = uVarTrack;
        uVarTrack.a(Format.t(dVar.b(), "application/id3", null, -1, null));
    }
}
