package yc;

import androidx.annotation.NonNull;
import com.yk.e.inf.IComCallback;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.InterstitialAdLoader;
import sg.bigo.ads.api.InterstitialAdRequest;

/* JADX INFO: compiled from: BigoInterstatial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j implements IComCallback {
    public final /* synthetic */ q a;

    /* JADX INFO: compiled from: BigoInterstatial.java */
    public class a implements AdLoadListener<InterstitialAd> {
        public a() {
        }

        public final void onAdLoaded(@NonNull Ad ad) {
            q.R(j.this.a, (InterstitialAd) ad);
            q.S(j.this.a).setAdInteractionListener(q.O(j.this.a));
            q.U(j.this.a).onAdLoaded();
        }

        public final void onError(@NonNull AdError adError) {
            q.Q(j.this.a, adError.getCode() + ", " + adError.getMessage());
        }
    }

    public j(q qVar) {
        this.a = qVar;
    }

    public final void onFailed(int i, String str) {
        this.a.B(str);
    }

    public final void onSuccess() {
        new InterstitialAdLoader.Builder().withAdLoadListener(new a()).build().loadAd((InterstitialAdRequest) ((InterstitialAdRequest.Builder) new InterstitialAdRequest.Builder().withSlotId(q.P(this.a))).build());
    }
}
