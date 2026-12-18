package com.vungle.ads.internal.util;

import vh.p;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ p b;

    public /* synthetic */ c(String str, p pVar) {
        this.a = str;
        this.b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageLoader.b(this.a, this.b);
    }
}
