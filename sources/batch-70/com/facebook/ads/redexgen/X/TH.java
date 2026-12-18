package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.AdSizeApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class TH implements AdSizeApi {
    public final /* synthetic */ DynamicLoaderImpl A00;
    public final /* synthetic */ V4 A01;

    public TH(DynamicLoaderImpl dynamicLoaderImpl, V4 v4) {
        this.A00 = dynamicLoaderImpl;
        this.A01 = v4;
    }

    public final int getHeight() {
        return this.A01.A03();
    }

    public final int getWidth() {
        return this.A01.A04();
    }
}
