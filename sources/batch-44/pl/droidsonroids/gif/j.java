package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RenderTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class j extends k {
    @Override // pl.droidsonroids.gif.k
    public void a() {
        c cVar = this.a;
        long jU = cVar.g.u(cVar.f);
        if (jU >= 0) {
            this.a.c = SystemClock.uptimeMillis() + jU;
            if (this.a.isVisible() && this.a.b) {
                c cVar2 = this.a;
                if (!cVar2.f26l) {
                    cVar2.a.remove(this);
                    c cVar3 = this.a;
                    cVar3.p = cVar3.a.schedule(this, jU, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.a.h.isEmpty() && this.a.b() == this.a.g.l() - 1) {
                c cVar4 = this.a;
                cVar4.m.sendEmptyMessageAtTime(cVar4.c(), this.a.c);
            }
        } else {
            c cVar5 = this.a;
            cVar5.c = Long.MIN_VALUE;
            cVar5.b = false;
        }
        if (!this.a.isVisible() || this.a.m.hasMessages(-1)) {
            return;
        }
        this.a.m.sendEmptyMessageAtTime(-1, 0L);
    }

    public j(c cVar) {
        super(cVar);
    }
}
