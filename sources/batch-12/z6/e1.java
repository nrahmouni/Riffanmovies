package z6;

import com.inmobi.media.B1;
import com.inmobi.media.Mc;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e1 implements Runnable {
    public final /* synthetic */ Mc a;
    public final /* synthetic */ B1 b;

    public /* synthetic */ e1(Mc mc, B1 b1) {
        this.a = mc;
        this.b = b1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Mc.a(this.a, this.b);
    }
}
