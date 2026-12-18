package com.fyber.inneractive.sdk.dv;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements com.fyber.inneractive.sdk.factories.g {
    public final boolean a(InneractiveAdSpot inneractiveAdSpot) {
        return IAConfigManager.O.G != null && (inneractiveAdSpot.getAdContent() instanceof a);
    }

    public final com.fyber.inneractive.sdk.interfaces.f b(InneractiveAdSpot inneractiveAdSpot) {
        boolean z;
        InneractiveAdRequest inneractiveAdRequest = inneractiveAdSpot.getAdContent().a;
        if (inneractiveAdRequest != null && !inneractiveAdRequest.getAllowFullscreen()) {
            z = false;
        } else {
            z = true;
        }
        if (inneractiveAdSpot.getAdContent().d() && z) {
            if (inneractiveAdSpot.getAdContent().c().p == UnitDisplayType.INTERSTITIAL) {
                return new com.fyber.inneractive.sdk.dv.interstitial.h();
            }
            return new com.fyber.inneractive.sdk.dv.rewarded.h();
        }
        return null;
    }
}
