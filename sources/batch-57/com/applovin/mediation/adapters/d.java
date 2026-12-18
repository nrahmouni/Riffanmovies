package com.applovin.mediation.adapters;

import com.applovin.mediation.adapter.MaxAdapter;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements OnInitializationCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GoogleMediationAdapter f210a;
    public final /* synthetic */ MaxAdapter.OnCompletionListener b;

    public /* synthetic */ d(GoogleMediationAdapter googleMediationAdapter, MaxAdapter.OnCompletionListener onCompletionListener) {
        this.f210a = googleMediationAdapter;
        this.b = onCompletionListener;
    }

    public final void onInitializationComplete(InitializationStatus initializationStatus) {
        GoogleMediationAdapter.b(this.f210a, this.b, initializationStatus);
    }
}
