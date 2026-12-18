package z6;

import com.inmobi.media.Q0;
import com.inmobi.media.Ya;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class x1 implements Runnable {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ Ya b;

    public /* synthetic */ x1(Q0 q0, Ya ya) {
        this.a = q0;
        this.b = ya;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q0.c(this.a, this.b);
    }
}
