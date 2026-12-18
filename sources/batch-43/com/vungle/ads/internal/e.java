package com.vungle.ads.internal;

import ih.h;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class e implements Callable {
    public final /* synthetic */ h a;

    public /* synthetic */ e(h hVar) {
        this.a = hVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return VungleInternal.b(this.a);
    }
}
