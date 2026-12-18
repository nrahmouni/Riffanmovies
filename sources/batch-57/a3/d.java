package a3;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.MediaView;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.MBNativeHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import x2.g;

/* JADX INFO: compiled from: MintegralWaterfallNativeAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d extends y2.d {
    public MBNativeHandler e;

    public void c() {
        String string = ((y2.d) this).b.getServerParameters().getString("ad_unit_id");
        String string2 = ((y2.d) this).b.getServerParameters().getString("placement_id");
        AdError adErrorF = g.f(string, string2);
        if (adErrorF != null) {
            ((y2.d) this).c.onFailure(adErrorF);
            return;
        }
        Map nativeProperties = MBBidNativeHandler.getNativeProperties(string2, string);
        nativeProperties.put("videoSupport", Boolean.TRUE);
        nativeProperties.put("ad_num", 1);
        MBNativeHandler mBNativeHandler = new MBNativeHandler(nativeProperties, ((y2.d) this).b.getContext());
        this.e = mBNativeHandler;
        mBNativeHandler.setAdListener(((y2.d) this).d);
        this.e.load();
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
        MBNativeHandler mBNativeHandler = this.e;
        if (mBNativeHandler != null) {
            mBNativeHandler.registerView(view, arrayList, ((y2.d) this).a);
        }
    }

    public void untrackView(View view) {
        MBNativeHandler mBNativeHandler = this.e;
        if (mBNativeHandler != null) {
            mBNativeHandler.unregisterView(view, b(view), ((y2.d) this).a);
        }
    }

    public d(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback);
    }
}
