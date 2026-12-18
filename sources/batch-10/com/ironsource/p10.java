package com.ironsource;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class p10 implements Runnable {
    public final /* synthetic */ Lifecycle.Event a;
    public final /* synthetic */ t3.a b;

    public /* synthetic */ p10(Lifecycle.Event event, t3.a aVar) {
        this.a = event;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t3.a.b(this.a, this.b);
    }
}
