package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f170a;
    public final /* synthetic */ MaxAdapterResponseParameters b;
    public final /* synthetic */ MaxAdFormat c;
    public final /* synthetic */ Activity d;

    public /* synthetic */ x(h hVar, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity) {
        this.f170a = hVar;
        this.b = maxAdapterResponseParameters;
        this.c = maxAdFormat;
        this.d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.p(this.f170a, this.b, this.c, this.d);
    }
}
