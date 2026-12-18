package qi;

import kotlinx.coroutines.sync.MutexImpl;
import mi.d0;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b {
    public static final d0 a = new d0("NO_OWNER");
    public static final d0 b = new d0("ALREADY_LOCKED_BY_OWNER");

    public static final a a(boolean z) {
        return new MutexImpl(z);
    }

    public static /* synthetic */ a b(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(z);
    }
}
