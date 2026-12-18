package z2;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import org.json.JSONException;
import org.json.JSONObject;
import x2.g;

/* JADX INFO: compiled from: MintegralRtbInterstitialAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c extends y2.c {
    public x2.a d;

    public void a() {
        String string = ((y2.c) this).a.getServerParameters().getString("ad_unit_id");
        String string2 = ((y2.c) this).a.getServerParameters().getString("placement_id");
        String bidResponse = ((y2.c) this).a.getBidResponse();
        AdError adErrorG = g.g(string, string2, bidResponse);
        if (adErrorG != null) {
            ((y2.c) this).b.onFailure(adErrorG);
            return;
        }
        x2.a aVarA = x2.c.a();
        this.d = aVarA;
        aVarA.c(((y2.c) this).a.getContext(), string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("watermark", ((y2.c) this).a.getWatermark());
            this.d.setExtraInfo(jSONObject);
        } catch (JSONException e) {
            Log.w(MintegralMediationAdapter.TAG, "Failed to apply watermark to Mintegral bidding interstitial ad.", e);
        }
        this.d.a(this);
        this.d.d(bidResponse);
    }

    public void showAd(@NonNull Context context) {
        this.d.b(g.e(((y2.c) this).a.getMediationExtras()) ? 1 : 2);
        this.d.e();
    }

    public c(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
    }
}
