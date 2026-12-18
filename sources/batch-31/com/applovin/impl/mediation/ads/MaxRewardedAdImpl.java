package com.applovin.impl.mediation.ads;

import android.content.Context;
import com.applovin.impl.l2;
import com.applovin.impl.t2;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MaxRewardedAdImpl extends MaxFullscreenAdImpl {

    public class b extends MaxFullscreenAdImpl.b implements MaxRewardedAdListener {
        private b() {
            super(MaxRewardedAdImpl.this);
        }

        public void onAdHidden(MaxAd maxAd) {
            t2 t2Var = (t2) maxAd;
            if (!t2Var.m0().get()) {
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxRewardedAdImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxRewardedAdImpl maxRewardedAdImpl = MaxRewardedAdImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxRewardedAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxRewardedAdImpl).tag, "User not rewarded for ad: " + maxAd);
                }
                ((com.applovin.impl.mediation.ads.a) MaxRewardedAdImpl.this).sdk.P().a(y1.h0, t2Var);
            }
            super.onAdHidden(maxAd);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxRewardedAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxRewardedAdImpl maxRewardedAdImpl = MaxRewardedAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxRewardedAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxRewardedAdImpl).tag, "MaxRewardedAdListener.onUserRewarded(ad=" + maxAd + ", reward=" + maxReward + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxRewardedAdImpl.this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxRewardedAdImpl.this).adListener, maxAd, maxReward, true);
        }
    }

    public MaxFullscreenAdImpl.b createAdListenerWrapper() {
        return new b();
    }

    public MaxRewardedAdImpl(String str, MaxAdFormat maxAdFormat, MaxFullscreenAdImpl.a aVar, String str2, com.applovin.impl.sdk.k kVar, Context context) {
        super(str, maxAdFormat, aVar, str2, kVar, context);
    }
}
