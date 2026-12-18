package com.applovin.impl.sdk.nativeAd;

import androidx.arch.core.util.Function;
import org.json.JSONArray;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class c implements Function {
    public final /* synthetic */ AppLovinNativeAdImpl a;

    public /* synthetic */ c(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        this.a = appLovinNativeAdImpl;
    }

    public final Object apply(Object obj) {
        return AppLovinNativeAdImpl.a(this.a, (JSONArray) obj);
    }
}
