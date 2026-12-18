package kotlinx.coroutines;

import hi.l0;
import hi.n;
import hi.w0;
import ih.s;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface d {
    w0 o(long j, Runnable runnable, kotlin.coroutines.d dVar);

    void p(long j, n<? super s> nVar);

    /* JADX INFO: compiled from: Delay.kt */
    public static final class a {
        public static w0 a(d dVar, long j, Runnable runnable, kotlin.coroutines.d dVar2) {
            return l0.a().o(j, runnable, dVar2);
        }
    }
}
