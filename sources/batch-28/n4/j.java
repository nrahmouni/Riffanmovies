package n4;

import com.google.android.exoplayer2.source.hls.SampleQueueMappingException;
import i4.i0;
import j3.e0;
import java.io.IOException;

/* JADX INFO: compiled from: HlsSampleStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class j implements i0 {
    public final int a;
    public final n b;
    public int c = -1;

    public void a() {
        e5.a.a(this.c == -1);
        this.c = this.b.k(this.a);
    }

    public int b(e0 e0Var, m3.e eVar, boolean z) {
        if (this.c == -3) {
            eVar.addFlag(4);
            return -4;
        }
        if (c()) {
            return this.b.M(this.c, e0Var, eVar, z);
        }
        return -3;
    }

    public final boolean c() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    public void d() {
        if (this.c != -1) {
            this.b.X(this.a);
            this.c = -1;
        }
    }

    public boolean isReady() {
        return this.c == -3 || (c() && this.b.A(this.c));
    }

    public void maybeThrowError() throws IOException {
        int i = this.c;
        if (i == -2) {
            throw new SampleQueueMappingException(this.b.getTrackGroups().a(this.a).a(0).i);
        }
        if (i == -1) {
            this.b.D();
        } else if (i != -3) {
            this.b.E(i);
        }
    }

    public j(n nVar, int i) {
        this.b = nVar;
        this.a = i;
    }

    public int skipData(long j) {
        if (c()) {
            return this.b.W(this.c, j);
        }
        return 0;
    }
}
