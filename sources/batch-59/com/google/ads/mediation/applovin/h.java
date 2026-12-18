package com.google.ads.mediation.applovin;

import android.content.Context;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: compiled from: AppLovinSdkWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class h {
    public String b() {
        return AppLovinSdk.VERSION;
    }

    public AppLovinSdk a(Context context) {
        return AppLovinSdk.getInstance(context);
    }
}
