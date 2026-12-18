package com.ironsource;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class wx implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ wr b;
    public final /* synthetic */ ur c;

    public /* synthetic */ wx(Context context, wr wrVar, ur urVar) {
        this.a = context;
        this.b = wrVar;
        this.c = urVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ds.e(this.a, this.b, this.c);
    }
}
