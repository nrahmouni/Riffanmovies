package z6;

import com.inmobi.media.d8;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class v4 implements Runnable {
    public final /* synthetic */ WeakReference a;

    public /* synthetic */ v4(WeakReference weakReference) {
        this.a = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d8.a(this.a);
    }
}
