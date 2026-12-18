package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f146a;
    public final /* synthetic */ MaxAdapter.OnCompletionListener b;
    public final /* synthetic */ MaxAdapterInitializationParameters c;
    public final /* synthetic */ Activity d;

    public /* synthetic */ d0(h hVar, MaxAdapter.OnCompletionListener onCompletionListener, MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity) {
        this.f146a = hVar;
        this.b = onCompletionListener;
        this.c = maxAdapterInitializationParameters;
        this.d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.f146a, this.b, this.c, this.d);
    }
}
