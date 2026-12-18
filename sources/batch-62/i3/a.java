package i3;

import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.vungle.ads.AdConfig;
import f3.b;
import wh.p;

/* JADX INFO: compiled from: VungleWaterfallAppOpenAd.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a extends g3.a {
    public String f(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        p.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        return null;
    }

    public void g(AdConfig adConfig, MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        p.g(adConfig, "adConfig");
        p.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, b bVar) {
        super(mediationAppOpenAdConfiguration, mediationAdLoadCallback, bVar);
        p.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        p.g(mediationAdLoadCallback, "mediationAdLoadCallback");
        p.g(bVar, "vungleFactory");
    }
}
