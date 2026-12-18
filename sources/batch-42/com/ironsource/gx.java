package com.ironsource;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class gx implements Runnable {
    public final /* synthetic */ ur a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wr c;
    public final /* synthetic */ Context d;

    public /* synthetic */ gx(ur urVar, Context context, wr wrVar, Context context2) {
        this.a = urVar;
        this.b = context;
        this.c = wrVar;
        this.d = context2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cs.d(this.a, this.b, this.c, this.d);
    }
}
