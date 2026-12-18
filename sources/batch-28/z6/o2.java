package z6;

import com.inmobi.media.E0;
import com.inmobi.media.Q5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class o2 implements Runnable {
    public final /* synthetic */ Q5 a;
    public final /* synthetic */ E0 b;

    public /* synthetic */ o2(Q5 q5, E0 e0) {
        this.a = q5;
        this.b = e0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q5.a(this.a, this.b);
    }
}
