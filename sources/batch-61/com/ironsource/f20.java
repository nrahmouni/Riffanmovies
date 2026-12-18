package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f20 implements Runnable {
    public final /* synthetic */ w5 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ FrameLayout.LayoutParams c;

    public /* synthetic */ f20(w5 w5Var, View view, FrameLayout.LayoutParams layoutParams) {
        this.a = w5Var;
        this.b = view;
        this.c = layoutParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w5.K(this.a, this.b, this.c);
    }
}
