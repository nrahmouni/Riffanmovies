package com.applovin.impl;

import com.applovin.sdk.AppLovinAdDisplayListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class qa implements Runnable {
    public final /* synthetic */ AppLovinAdDisplayListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f147b;

    public /* synthetic */ qa(AppLovinAdDisplayListener appLovinAdDisplayListener, String str) {
        this.a = appLovinAdDisplayListener;
        this.f147b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.F(this.a, this.f147b);
    }
}
