package k;

import java.util.TimerTask;

/* JADX INFO: compiled from: MainSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f0 extends TimerTask {
    public final /* synthetic */ x a;

    public f0(x xVar) {
        this.a = xVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.P.sendEmptyMessage(1);
    }
}
