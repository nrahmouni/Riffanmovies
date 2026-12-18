package u2;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import s2.e;
import s2.i;
import s2.j;
import s2.k;

/* JADX INFO: compiled from: InMobiRtbInterstitialAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends t2.b {
    public void b(k kVar) {
        i iVarA = j.a(((t2.b) this).b.getContext(), ((t2.b) this).b.getMediationExtras(), "c_google");
        kVar.d(iVarA.b());
        kVar.e(iVarA.a());
        kVar.c(((t2.b) this).b.getBidResponse().getBytes());
    }

    public void c() {
        a(((t2.b) this).b.getContext(), e.g(((t2.b) this).b.getServerParameters()));
    }

    public b(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.inmobi.a aVar, @NonNull s2.c cVar) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback, aVar, cVar);
    }
}
