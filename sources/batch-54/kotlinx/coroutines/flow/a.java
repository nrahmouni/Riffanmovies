package kotlinx.coroutines.flow;

import ki.b;
import ki.p;
import ki.q;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface a {
    public static final C0008a a = C0008a.a;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SharingStarted.kt */
    public static final class C0008a {
        public static final /* synthetic */ C0008a a = new C0008a();
        public static final a b = new p();
        public static final a c = new StartedLazily();

        public final a a() {
            return b;
        }

        public final a b() {
            return c;
        }
    }

    b<SharingCommand> a(q<Integer> qVar);
}
