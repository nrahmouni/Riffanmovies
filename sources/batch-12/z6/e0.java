package z6;

import com.inmobi.media.I0;
import com.inmobi.media.P7;
import com.inmobi.media.Q0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e0 implements Runnable {
    public final /* synthetic */ P7 a;
    public final /* synthetic */ Q0 b;

    public /* synthetic */ e0(P7 p7, Q0 q0) {
        this.a = p7;
        this.b = q0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I0.a(this.a, this.b);
    }
}
