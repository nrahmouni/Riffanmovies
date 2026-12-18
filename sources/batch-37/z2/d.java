package z2;

import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.MediaView;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.MBBidNativeHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import x2.g;

/* JADX INFO: compiled from: MintegralRtbNativeAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d extends y2.d {
    public MBBidNativeHandler e;

    public void c() {
        String string = ((y2.d) this).b.getServerParameters().getString("ad_unit_id");
        String string2 = ((y2.d) this).b.getServerParameters().getString("placement_id");
        String bidResponse = ((y2.d) this).b.getBidResponse();
        AdError adErrorG = g.g(string, string2, bidResponse);
        if (adErrorG != null) {
            ((y2.d) this).c.onFailure(adErrorG);
            return;
        }
        Map nativeProperties = MBBidNativeHandler.getNativeProperties(string2, string);
        nativeProperties.put("videoSupport", Boolean.TRUE);
        nativeProperties.put("ad_num", 1);
        this.e = new MBBidNativeHandler(nativeProperties, ((y2.d) this).b.getContext());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("watermark", ((y2.d) this).b.getWatermark());
            this.e.setExtraInfo(jSONObject);
        } catch (JSONException e) {
            Log.w(MintegralMediationAdapter.TAG, "Failed to apply watermark to Mintegral bidding native ad.", e);
        }
        this.e.setAdListener(((y2.d) this).d);
        this.e.bidLoad(bidResponse);
    }

    public void trackViews(@NonNull View view, @NonNull Map<String, View> map, @NonNull Map<String, View> map2) {
        HashMap map3 = new HashMap(map);
        map3.remove("3011");
        map3.remove("3012");
        ArrayList arrayList = new ArrayList(map3.values());
        for (int i = 0; i < arrayList.size(); i++) {
            View view2 = (View) arrayList.get(i);
            if (view2 instanceof MediaView) {
                MediaView mediaView = (MediaView) view2;
                for (int i2 = 0; i2 < mediaView.getChildCount(); i2++) {
                    View childAt = mediaView.getChildAt(i2);
                    if (childAt instanceof MBMediaView) {
                        ((MBMediaView) childAt).setOnMediaViewListener(this);
                        break;
                    }
                }
                break;
            }
        }
        MBBidNativeHandler mBBidNativeHandler = this.e;
        if (mBBidNativeHandler != null) {
            mBBidNativeHandler.registerView(view, arrayList, ((y2.d) this).a);
        }
    }

    public void untrackView(View view) {
        MBBidNativeHandler mBBidNativeHandler = this.e;
        if (mBBidNativeHandler != null) {
            mBBidNativeHandler.unregisterView(view, b(view), ((y2.d) this).a);
        }
    }

    public d(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback);
    }
}
