package k;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.inf.IComCallback;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.SplashAdLoader;
import sg.bigo.ads.api.SplashAdRequest;

/* JADX INFO: compiled from: BigoSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class j implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ p b;

    /* JADX INFO: compiled from: BigoSplash.java */
    public class a implements AdLoadListener<SplashAd> {
        public a() {
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        public final void onAdLoaded(@NonNull Ad ad) {
            j.this.b.D = (SplashAd) ad;
            j.this.b.D.setAdInteractionListener(j.this.b.F);
            j.this.b.C.onAdLoaded();
        }

        @Override // sg.bigo.ads.api.AdLoadListener
        public final void onError(@NonNull AdError adError) {
            j.this.b.B(adError.getCode() + ", " + adError.getMessage());
        }
    }

    public j(p pVar, Activity activity) {
        this.b = pVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        new SplashAdLoader.Builder().withAdLoadListener(new a()).build().loadAd((SplashAdRequest) ((SplashAdRequest.Builder) new SplashAdRequest.Builder().withSlotId(this.b.E)).withAppLogo(aj.l.d(this.a)).withAppName(aj.l.g(this.a)).build());
    }
}
