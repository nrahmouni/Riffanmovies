package x;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class s {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static final void a(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        if (wh.p.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }
}
