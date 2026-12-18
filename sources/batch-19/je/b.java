package je;

import io.bidmachine.media3.exoplayer.scheduler.RequirementsWatcher;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ RequirementsWatcher.c a;

    public /* synthetic */ b(RequirementsWatcher.c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RequirementsWatcher.c.b(this.a);
    }
}
