package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f56a;
    public final /* synthetic */ MaxAdapterResponseParameters b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ k0(h hVar, MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        this.f56a = hVar;
        this.b = maxAdapterResponseParameters;
        this.c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.u(this.f56a, this.b, this.c);
    }
}
