package z2;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import org.json.JSONException;
import org.json.JSONObject;
import x2.g;
import y2.f;

/* JADX INFO: compiled from: MintegralRtbRewardedAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends f {
    public MBBidRewardVideoHandler d;

    public void a() {
        String string = ((f) this).a.getServerParameters().getString("ad_unit_id");
        String string2 = ((f) this).a.getServerParameters().getString("placement_id");
        String bidResponse = ((f) this).a.getBidResponse();
        AdError adErrorG = g.g(string, string2, bidResponse);
        if (adErrorG != null) {
            ((f) this).b.onFailure(adErrorG);
            return;
        }
        this.d = new MBBidRewardVideoHandler(((f) this).a.getContext(), string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("watermark", ((f) this).a.getWatermark());
            this.d.setExtraInfo(jSONObject);
        } catch (JSONException e) {
            Log.w(MintegralMediationAdapter.TAG, "Failed to apply watermark to Mintegral bidding rewarded video ad.", e);
        }
        this.d.setRewardVideoListener(this);
        this.d.loadFromBid(bidResponse);
    }

    public void showAd(@NonNull Context context) {
        this.d.playVideoMute(g.e(((f) this).a.getMediationExtras()) ? 1 : 2);
        this.d.showFromBid();
    }

    public e(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback);
    }
}
