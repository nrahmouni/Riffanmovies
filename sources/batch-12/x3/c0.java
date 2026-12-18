package x3;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: SpliceInfoSectionReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 implements z {
    public e5.d0 a;
    public o3.u b;
    public boolean c;

    public void a(e5.r rVar) {
        if (!this.c) {
            if (this.a.e() == -9223372036854775807L) {
                return;
            }
            this.b.a(Format.s(null, "application/x-scte35", this.a.e()));
            this.c = true;
        }
        int iA = rVar.a();
        this.b.d(rVar, iA);
        this.b.c(this.a.d(), 1, iA, 0, null);
    }

    public void b(e5.d0 d0Var, o3.i iVar, h0.d dVar) {
        this.a = d0Var;
        dVar.a();
        o3.u uVarTrack = iVar.track(dVar.c(), 4);
        this.b = uVarTrack;
        uVarTrack.a(Format.t(dVar.b(), "application/x-scte35", null, -1, null));
    }
}
