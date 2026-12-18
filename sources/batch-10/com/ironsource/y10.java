package com.ironsource;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class y10 implements Runnable {
    public final /* synthetic */ v6 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;

    public /* synthetic */ y10(v6 v6Var, View view, View view2) {
        this.a = v6Var;
        this.b = view;
        this.c = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v6.a.i(this.a, this.b, this.c);
    }
}
