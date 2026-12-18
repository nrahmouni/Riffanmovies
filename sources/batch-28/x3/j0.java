package x3;

import com.google.android.exoplayer2.Format;
import java.util.List;

/* JADX INFO: compiled from: UserDataReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class j0 {
    public final List<Format> a;
    public final o3.u[] b;

    public void b(o3.i iVar, h0.d dVar) {
        for (int i = 0; i < this.b.length; i++) {
            dVar.a();
            o3.u uVarTrack = iVar.track(dVar.c(), 3);
            Format format = this.a.get(i);
            String str = format.i;
            e5.a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            uVarTrack.a(Format.y(dVar.b(), str, null, -1, format.c, format.A, format.B, null, Long.MAX_VALUE, format.k));
            this.b[i] = uVarTrack;
        }
    }

    public j0(List<Format> list) {
        this.a = list;
        this.b = new o3.u[list.size()];
    }

    public void a(long j, e5.r rVar) {
        if (rVar.a() < 9) {
            return;
        }
        int iJ = rVar.j();
        int iJ2 = rVar.j();
        int iY = rVar.y();
        if (iJ == 434 && iJ2 == 1195456820 && iY == 3) {
            s4.g.b(j, rVar, this.b);
        }
    }
}
