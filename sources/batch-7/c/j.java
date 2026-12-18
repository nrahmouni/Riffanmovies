package c;

import androidx.annotation.NonNull;
import com.yk.e.inf.IComCallback;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.RewardVideoAd;
import sg.bigo.ads.api.RewardVideoAdLoader;
import sg.bigo.ads.api.RewardVideoAdRequest;

/* JADX INFO: compiled from: BigoRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j implements IComCallback {
    public final /* synthetic */ o a;

    /* JADX INFO: compiled from: BigoRewardVideo.java */
    public class a implements AdLoadListener<RewardVideoAd> {
        public a() {
        }

        public final void onAdLoaded(@NonNull Ad ad) {
            o.Q(j.this.a, (RewardVideoAd) ad);
            o.R(j.this.a).setAdInteractionListener(o.N(j.this.a));
            o.T(j.this.a).onAdVideoCache();
        }

        public final void onError(@NonNull AdError adError) {
            o.P(j.this.a, adError.getCode() + ", " + adError.getMessage());
        }
    }

    public j(o oVar) {
        this.a = oVar;
    }

    public final void onFailed(int i, String str) {
        this.a.B(str);
    }

    public final void onSuccess() {
        new RewardVideoAdLoader.Builder().withAdLoadListener(new a()).build().loadAd((RewardVideoAdRequest) ((RewardVideoAdRequest.Builder) new RewardVideoAdRequest.Builder().withSlotId(o.O(this.a))).build());
    }
}
