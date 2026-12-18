package com.applovin.impl.mediation;

import com.applovin.impl.t2;
import com.applovin.mediation.MaxAdListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl f162a;
    public final /* synthetic */ t2 b;
    public final /* synthetic */ Long c;
    public final /* synthetic */ MaxAdListener d;

    public /* synthetic */ p(MediationServiceImpl mediationServiceImpl, t2 t2Var, Long l, MaxAdListener maxAdListener) {
        this.f162a = mediationServiceImpl;
        this.b = t2Var;
        this.c = l;
        this.d = maxAdListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediationServiceImpl.a(this.f162a, this.b, this.c, this.d);
    }
}
