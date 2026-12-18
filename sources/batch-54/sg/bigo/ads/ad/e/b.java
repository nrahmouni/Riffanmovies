package sg.bigo.ads.ad.e;

import androidx.annotation.NonNull;
import sg.bigo.ads.ad.interstitial.n;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.RewardAdInteractionListener;
import sg.bigo.ads.api.RewardVideoAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b extends n implements RewardVideoAd {
    private RewardAdInteractionListener z;

    public b(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
    }

    public final Class<? extends sg.bigo.ads.controller.e.b<?>> A() {
        return a.class;
    }

    public final void C() {
        sg.bigo.ads.core.d.b.b(((sg.bigo.ads.ad.c) this).b.a, this);
        RewardAdInteractionListener rewardAdInteractionListener = this.z;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdRewarded();
        }
    }

    public final void b(@NonNull sg.bigo.ads.api.b.d.a<InterstitialAd> aVar) {
        super.b(aVar);
    }

    public final void destroyInMainThread() {
        super.destroyInMainThread();
        this.z = null;
    }

    public final void setAdInteractionListener(RewardAdInteractionListener rewardAdInteractionListener) {
        super.setAdInteractionListener((AdInteractionListener) rewardAdInteractionListener);
        this.z = rewardAdInteractionListener;
    }

    public final int x() {
        return 15;
    }
}
