package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.AudienceNetworkAdsApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class R3 implements AudienceNetworkAdsApi {
    public final int getAdFormatForPlacement(String str) {
        AbstractC0343Vl.A02(this);
        return 0;
    }

    public final void initialize(Context context, MultithreadedBundleWrapper initSettings, AudienceNetworkAds.InitListener initListener) throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return;
        }
        try {
            if (initListener == null) {
                initListener = new R2(this);
            }
            DynamicLoaderFactory.makeLoader(context).getInitApi().initialize(context, initSettings, initListener, 1);
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
        }
    }

    public final boolean isInitialized() throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return false;
        }
        try {
            DynamicLoader dynamicLoader = DynamicLoaderFactory.getDynamicLoader();
            if (dynamicLoader == null) {
                return false;
            }
            return dynamicLoader.getInitApi().isInitialized();
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
            return false;
        }
    }

    public final void onContentProviderCreated(Context context) throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return;
        }
        try {
            DynamicLoaderFactory.makeLoader(context).getInitApi().onContentProviderCreated(context);
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
        }
    }
}
