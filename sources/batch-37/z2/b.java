package z2;

import android.util.Log;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import org.json.JSONException;
import org.json.JSONObject;
import x2.g;

/* JADX INFO: compiled from: MintegralRtbBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b extends y2.b {
    public void b() {
        BannerSize bannerSizeA = y2.b.a(((y2.b) this).a.getAdSize(), ((y2.b) this).a.getContext());
        if (bannerSizeA == null) {
            AdError adErrorA = x2.b.a(102, String.format("The requested banner size: %s is not supported by Mintegral SDK.", ((y2.b) this).a.getAdSize()));
            Log.e(MintegralMediationAdapter.TAG, adErrorA.toString());
            ((y2.b) this).b.onFailure(adErrorA);
            return;
        }
        String string = ((y2.b) this).a.getServerParameters().getString("ad_unit_id");
        String string2 = ((y2.b) this).a.getServerParameters().getString("placement_id");
        String bidResponse = ((y2.b) this).a.getBidResponse();
        AdError adErrorG = g.g(string, string2, bidResponse);
        if (adErrorG != null) {
            ((y2.b) this).b.onFailure(adErrorG);
            return;
        }
        MBBannerView mBBannerView = new MBBannerView(((y2.b) this).a.getContext());
        ((y2.b) this).c = mBBannerView;
        mBBannerView.init(bannerSizeA, string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("watermark", ((y2.b) this).a.getWatermark());
            ((y2.b) this).c.setExtraInfo(jSONObject);
        } catch (JSONException e) {
            Log.w(MintegralMediationAdapter.TAG, "Failed to apply watermark to Mintegral bidding banner ad.", e);
        }
        ((y2.b) this).c.setLayoutParams(new FrameLayout.LayoutParams(g.b(((y2.b) this).a.getContext(), bannerSizeA.getWidth()), g.b(((y2.b) this).a.getContext(), bannerSizeA.getHeight())));
        ((y2.b) this).c.setBannerAdListener(this);
        ((y2.b) this).c.loadFromBid(bidResponse);
    }

    public b(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        super(mediationBannerAdConfiguration, mediationAdLoadCallback);
    }
}
