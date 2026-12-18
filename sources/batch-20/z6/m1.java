package z6;

import com.inmobi.media.Mc;
import com.inmobi.media.rc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class m1 implements Runnable {
    public final /* synthetic */ Mc a;
    public final /* synthetic */ rc b;

    public /* synthetic */ m1(Mc mc, rc rcVar) {
        this.a = mc;
        this.b = rcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Mc.a(this.a, this.b);
    }
}
