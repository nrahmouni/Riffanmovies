package com.vungle.ads.internal.util;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ vh.a a;

    public /* synthetic */ d(vh.a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadUtil.b(this.a);
    }
}
