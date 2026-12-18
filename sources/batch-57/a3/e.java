package a3;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import x2.g;
import y2.f;

/* JADX INFO: compiled from: MintegralWaterfallRewardedAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e extends f {
    public MBRewardVideoHandler d;

    public void a() {
        String string = ((f) this).a.getServerParameters().getString("ad_unit_id");
        String string2 = ((f) this).a.getServerParameters().getString("placement_id");
        AdError adErrorF = g.f(string, string2);
        if (adErrorF != null) {
            ((f) this).b.onFailure(adErrorF);
            return;
        }
        MBRewardVideoHandler mBRewardVideoHandler = new MBRewardVideoHandler(((f) this).a.getContext(), string2, string);
        this.d = mBRewardVideoHandler;
        mBRewardVideoHandler.setRewardVideoListener(this);
        this.d.load();
    }

    public void showAd(@NonNull Context context) {
        this.d.playVideoMute(g.e(((f) this).a.getMediationExtras()) ? 1 : 2);
        this.d.show();
    }

    public e(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback);
    }
}
