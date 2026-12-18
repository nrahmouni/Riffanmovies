package com.vungle.ads.internal.util;

import vh.l;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ l b;

    public /* synthetic */ b(String str, l lVar) {
        this.a = str;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageLoader.a(this.a, this.b);
    }
}
