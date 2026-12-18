package com.ironsource;

import android.app.Activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class mz implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ jl b;
    public final /* synthetic */ String c;

    public /* synthetic */ mz(Activity activity, jl jlVar, String str) {
        this.a = activity;
        this.b = jlVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jl.s(this.a, this.b, this.c);
    }
}
