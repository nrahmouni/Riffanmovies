package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.InitApi;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class RD implements InitApi {
    public final void initialize(Context context, MultithreadedBundleWrapper multithreadedBundleWrapper, AudienceNetworkAds.InitListener initListener, int i) {
        TK.A0H(RB.A09(context), multithreadedBundleWrapper, initListener, i);
    }

    public final boolean isInitialized() {
        return TK.A0I();
    }

    public final void onAdLoadInvoked(Context context) {
        TK.A08(RB.A09(context));
    }

    public final void onContentProviderCreated(Context context) {
        TK.A09(RB.A09(context));
    }
}
