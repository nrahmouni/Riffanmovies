package kotlinx.coroutines.flow;

import ki.b;
import ki.d;
import ki.q;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class StartedLazily implements a {
    public String toString() {
        return "SharingStarted.Lazily";
    }

    public b<SharingCommand> a(q<Integer> qVar) {
        return d.t(new StartedLazily$command$1(qVar, null));
    }
}
