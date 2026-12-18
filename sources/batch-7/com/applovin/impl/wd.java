package com.applovin.impl;

import android.app.Activity;
import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class wd implements View.OnClickListener {
    public final /* synthetic */ u1 a;
    public final /* synthetic */ Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.sdk.k f71c;

    public /* synthetic */ wd(u1 u1Var, Activity activity, com.applovin.impl.sdk.k kVar) {
        this.a = u1Var;
        this.b = activity;
        this.f71c = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        u1.X(this.a, this.b, this.f71c, view);
    }
}
