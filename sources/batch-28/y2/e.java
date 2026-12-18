package y2;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeAdWithCodeListener;
import java.util.List;

/* JADX INFO: compiled from: MintegralNativeAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class e extends NativeAdWithCodeListener {
    public MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> a;
    public MediationNativeAdCallback b;
    public d c;

    public void onAdFramesLoaded(List<Frame> list) {
    }

    public void onAdClick(Campaign campaign) {
        MediationNativeAdCallback mediationNativeAdCallback = this.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.b.onAdLeftApplication();
        }
    }

    public void onAdLoaded(List<Campaign> list, int i) {
        if (list != null && list.size() != 0) {
            this.c.a(list.get(0));
            this.b = (MediationNativeAdCallback) this.a.onSuccess(this.c);
        } else {
            AdError adErrorA = x2.b.a(104, "Mintegral SDK failed to return a native ad.");
            Log.w(MintegralMediationAdapter.TAG, adErrorA.toString());
            this.a.onFailure(adErrorA);
        }
    }

    public void onLoggingImpression(int i) {
        MediationNativeAdCallback mediationNativeAdCallback = this.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    public e(@NonNull d dVar) {
        this.c = dVar;
        this.a = dVar.c;
    }

    public void onAdLoadErrorWithCode(int i, String str) {
        AdError adErrorB = x2.b.b(i, str);
        Log.w(MintegralMediationAdapter.TAG, adErrorB.toString());
        this.a.onFailure(adErrorB);
    }
}
