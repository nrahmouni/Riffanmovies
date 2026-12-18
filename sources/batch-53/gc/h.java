package gc;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/* JADX INFO: compiled from: ScarRewardedAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class h extends gc.b {
    public final g b;
    public final wb.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RewardedAdLoadCallback f129d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnUserEarnedRewardListener f130e = new b();
    public final FullScreenContentCallback f = new c();

    /* JADX INFO: compiled from: ScarRewardedAdListener.java */
    public class a extends RewardedAdLoadCallback {
        public a() {
        }

        public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
            super.onAdLoaded((Object) rewardedAd);
            h.this.c.onAdLoaded();
            rewardedAd.setFullScreenContentCallback(h.this.f);
            h.this.b.c(rewardedAd);
            yb.b bVar = h.this.a;
            if (bVar != null) {
                bVar.onAdLoaded();
            }
        }

        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            h.this.c.onAdFailedToLoad(loadAdError.getCode(), loadAdError.toString());
        }
    }

    /* JADX INFO: compiled from: ScarRewardedAdListener.java */
    public class b implements OnUserEarnedRewardListener {
        public b() {
        }

        public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
            h.this.c.onUserEarnedReward();
        }
    }

    /* JADX INFO: compiled from: ScarRewardedAdListener.java */
    public class c extends FullScreenContentCallback {
        public c() {
        }

        public void onAdClicked() {
            super.onAdClicked();
            h.this.c.onAdClicked();
        }

        public void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            h.this.c.onAdClosed();
        }

        public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
            super.onAdFailedToShowFullScreenContent(adError);
            h.this.c.onAdFailedToShow(adError.getCode(), adError.toString());
        }

        public void onAdImpression() {
            super.onAdImpression();
            h.this.c.onAdImpression();
        }

        public void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
            h.this.c.onAdOpened();
        }
    }

    public RewardedAdLoadCallback e() {
        return this.f129d;
    }

    public OnUserEarnedRewardListener f() {
        return this.f130e;
    }

    public h(wb.h hVar, g gVar) {
        this.c = hVar;
        this.b = gVar;
    }
}
