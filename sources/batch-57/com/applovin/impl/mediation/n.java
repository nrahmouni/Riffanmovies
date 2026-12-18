package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.g4;
import com.applovin.impl.r4;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl f160a;
    public final /* synthetic */ g4 b;
    public final /* synthetic */ h c;
    public final /* synthetic */ MaxAdapterParametersImpl d;
    public final /* synthetic */ r4 e;
    public final /* synthetic */ Activity f;

    public /* synthetic */ n(MediationServiceImpl mediationServiceImpl, g4 g4Var, h hVar, MaxAdapterParametersImpl maxAdapterParametersImpl, r4 r4Var, Activity activity) {
        this.f160a = mediationServiceImpl;
        this.b = g4Var;
        this.c = hVar;
        this.d = maxAdapterParametersImpl;
        this.e = r4Var;
        this.f = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediationServiceImpl.g(this.f160a, this.b, this.c, this.d, this.e, this.f);
    }
}
