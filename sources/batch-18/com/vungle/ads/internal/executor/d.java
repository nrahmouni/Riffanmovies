package com.vungle.ads.internal.executor;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d implements Callable {
    public final /* synthetic */ Callable a;
    public final /* synthetic */ vh.a b;

    public /* synthetic */ d(Callable callable, vh.a aVar) {
        this.a = callable;
        this.b = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return VungleThreadPoolExecutor.Companion.a(this.a, this.b);
    }
}
