package com.applovin.impl;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lf implements View.OnTouchListener {
    public final /* synthetic */ z0 a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ lf(z0 z0Var, FrameLayout frameLayout) {
        this.a = z0Var;
        this.b = frameLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return z0.a(this.a, this.b, view, motionEvent);
    }
}
