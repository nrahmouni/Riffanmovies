package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.g4;
import com.applovin.impl.r4;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f50a;
    public final /* synthetic */ MaxSignalProvider b;
    public final /* synthetic */ MaxAdapterSignalCollectionParameters c;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ r4 e;
    public final /* synthetic */ g4 f;

    public /* synthetic */ c0(h hVar, MaxSignalProvider maxSignalProvider, MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, r4 r4Var, g4 g4Var) {
        this.f50a = hVar;
        this.b = maxSignalProvider;
        this.c = maxAdapterSignalCollectionParameters;
        this.d = activity;
        this.e = r4Var;
        this.f = g4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.b(this.f50a, this.b, this.c, this.d, this.e, this.f);
    }
}
