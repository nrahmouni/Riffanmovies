package ig;

import android.os.Handler;
import android.os.Looper;
import fg.s;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: AndroidSchedulers.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    public static final s a = hg.a.d(new CallableC0008a());

    /* JADX INFO: renamed from: ig.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidSchedulers.java */
    public static class CallableC0008a implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return b.a;
        }
    }

    /* JADX INFO: compiled from: AndroidSchedulers.java */
    public static final class b {
        public static final s a = new ig.b(new Handler(Looper.getMainLooper()), false);
    }

    public static s a() {
        return hg.a.e(a);
    }
}
