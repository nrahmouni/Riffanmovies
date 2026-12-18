package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.model.Placement;
import wh.p;

/* JADX INFO: compiled from: InterstitialAdInternal.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class InterstitialAdInternal extends FullscreenAdInternal {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterstitialAdInternal(Context context) {
        super(context);
        p.g(context, "context");
    }

    public boolean isValidAdTypeForPlacement(Placement placement) {
        p.g(placement, "placement");
        return placement.isInterstitial() || placement.isAppOpen();
    }
}
