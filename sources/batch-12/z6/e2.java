package z6;

import com.inmobi.media.Q0;
import com.inmobi.media.rc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e2 implements Runnable {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ rc b;

    public /* synthetic */ e2(Q0 q0, rc rcVar) {
        this.a = q0;
        this.b = rcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q0.a(this.a, this.b);
    }
}
