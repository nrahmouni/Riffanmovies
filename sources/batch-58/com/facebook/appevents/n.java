package com.facebook.appevents;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ o b;

    public /* synthetic */ n(Context context, o oVar) {
        this.a = context;
        this.b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o.a.b(this.a, this.b);
    }
}
