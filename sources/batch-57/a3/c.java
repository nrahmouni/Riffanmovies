package a3;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import x2.g;

/* JADX INFO: compiled from: MintegralWaterfallInterstitialAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c extends y2.c {
    public x2.e d;

    public void a() {
        String string = ((y2.c) this).a.getServerParameters().getString("ad_unit_id");
        String string2 = ((y2.c) this).a.getServerParameters().getString("placement_id");
        AdError adErrorF = g.f(string, string2);
        if (adErrorF != null) {
            ((y2.c) this).b.onFailure(adErrorF);
            return;
        }
        x2.e eVarB = x2.c.b();
        this.d = eVarB;
        eVarB.c(((y2.c) this).a.getContext(), string2, string);
        this.d.a(this);
        this.d.load();
    }

    public void showAd(@NonNull Context context) {
        this.d.b(g.e(((y2.c) this).a.getMediationExtras()) ? 1 : 2);
        this.d.show();
    }

    public c(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
    }
}
