package sg.bigo.ads.ad.e;

import androidx.annotation.NonNull;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.RewardAdInteractionListener;
import sg.bigo.ads.api.RewardVideoAd;
import sg.bigo.ads.api.core.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h extends s implements RewardVideoAd {
    private RewardAdInteractionListener C;

    public h(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
    }

    public final Class<? extends sg.bigo.ads.controller.e.b<?>> A() {
        if (G()) {
            return d.class;
        }
        if (y()) {
            return F() ? f.class : g.class;
        }
        return e.class;
    }

    public final boolean G() {
        sg.bigo.ads.ad.b.c cVar = ((s) this).x;
        return (cVar instanceof sg.bigo.ads.ad.b.a.g) || (cVar instanceof sg.bigo.ads.ad.b.a.f);
    }

    public final void H() {
        sg.bigo.ads.core.d.b.b(((sg.bigo.ads.ad.c) this).b.a, this);
        RewardAdInteractionListener rewardAdInteractionListener = this.C;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdRewarded();
        }
    }

    public final void b(@NonNull sg.bigo.ads.api.b.d.a<InterstitialAd> aVar) {
        super.b(aVar);
    }

    public final void destroyInMainThread() {
        super.destroyInMainThread();
        this.C = null;
    }

    public final void setAdInteractionListener(RewardAdInteractionListener rewardAdInteractionListener) {
        super.setAdInteractionListener((AdInteractionListener) rewardAdInteractionListener);
        this.C = rewardAdInteractionListener;
    }

    public final int x() {
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.c) this).b.a;
        n nVarAU = aVar.aU();
        long jAT = nVarAU != null ? nVarAU.c : 0L;
        if (jAT == 0) {
            jAT = aVar.aT();
        }
        return (int) (jAT / 1000);
    }
}
