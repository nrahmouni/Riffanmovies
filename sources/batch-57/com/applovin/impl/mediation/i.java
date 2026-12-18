package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.t2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl f155a;
    public final /* synthetic */ t2 b;
    public final /* synthetic */ h c;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ com.applovin.impl.mediation.ads.a.a e;

    public /* synthetic */ i(MediationServiceImpl mediationServiceImpl, t2 t2Var, h hVar, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        this.f155a = mediationServiceImpl;
        this.b = t2Var;
        this.c = hVar;
        this.d = activity;
        this.e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediationServiceImpl.f(this.f155a, this.b, this.c, this.d, this.e);
    }
}
