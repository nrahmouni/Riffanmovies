package z6;

import com.inmobi.media.O0;
import com.inmobi.media.Q0;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class r1 implements Runnable {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ WeakReference b;

    public /* synthetic */ r1(Q0 q0, WeakReference weakReference) {
        this.a = q0;
        this.b = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        O0.b(this.a, this.b);
    }
}
