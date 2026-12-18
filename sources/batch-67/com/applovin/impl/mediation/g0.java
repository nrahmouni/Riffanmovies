package com.applovin.impl.mediation;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f52a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ Lifecycle c;
    public final /* synthetic */ Activity d;

    public /* synthetic */ g0(h hVar, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        this.f52a = hVar;
        this.b = viewGroup;
        this.c = lifecycle;
        this.d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.s(this.f52a, this.b, this.c, this.d);
    }
}
