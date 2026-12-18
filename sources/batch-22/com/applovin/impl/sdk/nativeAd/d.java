package com.applovin.impl.sdk.nativeAd;

import androidx.arch.core.util.Function;
import com.applovin.impl.v4;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class d implements Function {
    public final /* synthetic */ Function a;

    public /* synthetic */ d(Function function) {
        this.a = function;
    }

    public final Object apply(Object obj) {
        return AppLovinNativeAdImpl.v(this.a, (v4) obj);
    }
}
