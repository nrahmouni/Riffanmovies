package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class i0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f54a;
    public final /* synthetic */ MaxAdapterResponseParameters b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ i0(h hVar, MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        this.f54a = hVar;
        this.b = maxAdapterResponseParameters;
        this.c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.d(this.f54a, this.b, this.c);
    }
}
