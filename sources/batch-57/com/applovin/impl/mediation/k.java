package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.q2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl f157a;
    public final /* synthetic */ h b;
    public final /* synthetic */ String c;
    public final /* synthetic */ MaxAdapterParametersImpl d;
    public final /* synthetic */ q2 e;
    public final /* synthetic */ Activity f;
    public final /* synthetic */ com.applovin.impl.mediation.ads.a.a g;

    public /* synthetic */ k(MediationServiceImpl mediationServiceImpl, h hVar, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, q2 q2Var, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        this.f157a = mediationServiceImpl;
        this.b = hVar;
        this.c = str;
        this.d = maxAdapterParametersImpl;
        this.e = q2Var;
        this.f = activity;
        this.g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediationServiceImpl.d(this.f157a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
