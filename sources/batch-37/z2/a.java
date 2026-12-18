package z2;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import org.json.JSONException;
import org.json.JSONObject;
import x2.g;

/* JADX INFO: compiled from: MintegralRtbAppOpenAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a extends y2.a {
    public String e;

    public void a() {
        Bundle serverParameters = ((y2.a) this).a.getServerParameters();
        String string = serverParameters.getString("ad_unit_id");
        String string2 = serverParameters.getString("placement_id");
        String bidResponse = ((y2.a) this).a.getBidResponse();
        this.e = bidResponse;
        AdError adErrorG = g.g(string, string2, bidResponse);
        if (adErrorG != null) {
            ((y2.a) this).b.onFailure(adErrorG);
            return;
        }
        ((y2.a) this).d = x2.c.c();
        String watermark = ((y2.a) this).a.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            b(watermark);
        }
        ((y2.a) this).d.b(string2, string);
        ((y2.a) this).d.c(this);
        ((y2.a) this).d.f(this);
        ((y2.a) this).d.e(this.e);
    }

    public final void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("watermark", str);
            ((y2.a) this).d.setExtraInfo(jSONObject);
        } catch (JSONException e) {
            Log.w(MintegralMediationAdapter.TAG, "Failed to apply watermark to Mintegral bidding app open ad.", e);
        }
    }

    public void showAd(@NonNull Context context) {
        Activity activity = (Activity) context;
        if (((y2.a) this).d != null) {
            RelativeLayout relativeLayout = new RelativeLayout(activity);
            ((ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content)).addView(relativeLayout);
            ((y2.a) this).d.d(relativeLayout, this.e);
        }
    }

    public a(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        super(mediationAppOpenAdConfiguration, mediationAdLoadCallback);
    }
}
