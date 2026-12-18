package aj;

import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ComUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e implements l.a {
    public final /* synthetic */ long a;
    public final /* synthetic */ l.c b;

    public e(long j, j.o oVar) {
        this.a = j;
        this.b = oVar;
    }

    public final void a(int i) {
        boolean z;
        AdLog.d("checkGpDetailsUlr code = " + i + ", time = " + (System.currentTimeMillis() - this.a) + "ms");
        l.c cVar = this.b;
        if (cVar != null) {
            if (i != 200) {
                z = true;
            } else {
                z = false;
            }
            ((j.o) cVar).a(z);
        }
    }
}
