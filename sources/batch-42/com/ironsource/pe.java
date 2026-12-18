package com.ironsource;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pe implements zt {
    private final a a;

    public interface a {
        void a(Runnable runnable, long j);
    }

    public static final class b extends lr {
        public final /* synthetic */ zt.a a;
        public final /* synthetic */ Runnable b;

        public b(zt.a aVar, Runnable runnable) {
            this.a = aVar;
            this.b = runnable;
        }

        @Override // com.ironsource.lr
        public void a() {
            if (this.a.b()) {
                return;
            }
            this.b.run();
        }
    }

    public pe() {
        this(null, 1, null);
    }

    public pe(a aVar) {
        wh.p.g(aVar, "handler");
        this.a = aVar;
    }

    public /* synthetic */ pe(a aVar, int i, wh.i iVar) {
        this((i & 1) != 0 ? qe.a(new Handler(Looper.getMainLooper())) : aVar);
    }

    private final lr a(zt.a aVar, Runnable runnable) {
        return new b(aVar, runnable);
    }

    public zt.a a(Runnable runnable, long j) {
        wh.p.g(runnable, "task");
        zt.a aVar = new zt.a();
        this.a.a(a(aVar, runnable), gi.b.q(j));
        return aVar;
    }
}
