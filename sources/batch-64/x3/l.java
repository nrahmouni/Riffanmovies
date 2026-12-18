package x3;

import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DvbSubtitleReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class l implements m {
    public final List<h0.a> a;
    public final o3.u[] b;
    public boolean c;
    public int d;
    public int e;
    public long f;

    @Override // x3.m
    public void b(o3.i iVar, h0.d dVar) {
        for (int i = 0; i < this.b.length; i++) {
            h0.a aVar = this.a.get(i);
            dVar.a();
            o3.u uVarTrack = iVar.track(dVar.c(), 3);
            uVarTrack.a(Format.r(dVar.b(), "application/dvbsubs", null, -1, 0, Collections.singletonList(aVar.c), aVar.a, null));
            this.b[i] = uVarTrack;
        }
    }

    @Override // x3.m
    public void seek() {
        this.c = false;
    }

    @Override // x3.m
    public void a(e5.r rVar) {
        if (this.c) {
            if (this.d != 2 || c(rVar, 32)) {
                if (this.d != 1 || c(rVar, 0)) {
                    int iC = rVar.c();
                    int iA = rVar.a();
                    for (o3.u uVar : this.b) {
                        rVar.L(iC);
                        uVar.d(rVar, iA);
                    }
                    this.e += iA;
                }
            }
        }
    }

    @Override // x3.m
    public void packetFinished() {
        if (this.c) {
            for (o3.u uVar : this.b) {
                uVar.c(this.f, 1, this.e, 0, null);
            }
            this.c = false;
        }
    }

    @Override // x3.m
    public void packetStarted(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.c = true;
        this.f = j;
        this.e = 0;
        this.d = 2;
    }

    public l(List<h0.a> list) {
        this.a = list;
        this.b = new o3.u[list.size()];
    }

    public final boolean c(e5.r rVar, int i) {
        if (rVar.a() == 0) {
            return false;
        }
        if (rVar.y() != i) {
            this.c = false;
        }
        this.d--;
        return this.c;
    }
}
