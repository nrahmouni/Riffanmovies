package com.fyber.inneractive.sdk.player.cache;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a implements Callable {
    public final /* synthetic */ f a;

    public a(f fVar) {
        this.a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.a) {
            f fVar = this.a;
            if (fVar.i == null) {
                return null;
            }
            fVar.d();
            f fVar2 = this.a;
            int i = fVar2.k;
            if (i >= 2000 && i >= fVar2.j.size()) {
                this.a.c();
                this.a.k = 0;
            }
            return null;
        }
    }
}
