package x3;

import com.google.android.exoplayer2.Format;
import java.util.List;

/* JADX INFO: compiled from: SeiReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b0 {
    public final List<Format> a;
    public final o3.u[] b;

    public void a(long j, e5.r rVar) {
        s4.g.a(j, rVar, this.b);
    }

    public void b(o3.i iVar, h0.d dVar) {
        for (int i = 0; i < this.b.length; i++) {
            dVar.a();
            o3.u uVarTrack = iVar.track(dVar.c(), 3);
            Format format = this.a.get(i);
            String str = format.i;
            e5.a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            String strB = format.a;
            if (strB == null) {
                strB = dVar.b();
            }
            uVarTrack.a(Format.y(strB, str, null, -1, format.c, format.A, format.B, null, Long.MAX_VALUE, format.k));
            this.b[i] = uVarTrack;
        }
    }

    public b0(List<Format> list) {
        this.a = list;
        this.b = new o3.u[list.size()];
    }
}
