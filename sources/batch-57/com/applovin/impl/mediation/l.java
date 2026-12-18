package com.applovin.impl.mediation;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.t2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl f158a;
    public final /* synthetic */ t2 b;
    public final /* synthetic */ h c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ Lifecycle e;
    public final /* synthetic */ Activity f;
    public final /* synthetic */ com.applovin.impl.mediation.ads.a.a g;

    public /* synthetic */ l(MediationServiceImpl mediationServiceImpl, t2 t2Var, h hVar, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        this.f158a = mediationServiceImpl;
        this.b = t2Var;
        this.c = hVar;
        this.d = viewGroup;
        this.e = lifecycle;
        this.f = activity;
        this.g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediationServiceImpl.b(this.f158a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
