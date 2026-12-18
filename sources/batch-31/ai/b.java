package ai;

import java.util.Random;
import wh.p;

/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b extends ai.a {
    public final a b = new a();

    /* JADX INFO: compiled from: PlatformRandom.kt */
    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Random initialValue() {
            return new Random();
        }
    }

    public Random a() {
        Random random = this.b.get();
        p.f(random, "get(...)");
        return random;
    }
}
