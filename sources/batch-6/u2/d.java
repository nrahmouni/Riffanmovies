package u2;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import s2.e;
import s2.i;
import s2.j;
import s2.k;

/* JADX INFO: compiled from: InMobiRtbRewardedAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends t2.d {
    public void b(k kVar) {
        i iVarA = j.a(((t2.d) this).b.getContext(), ((t2.d) this).b.getMediationExtras(), "c_google");
        kVar.d(iVarA.b());
        kVar.e(iVarA.a());
        kVar.c(((t2.d) this).b.getBidResponse().getBytes());
    }

    public void c() {
        a(((t2.d) this).b.getContext(), e.g(((t2.d) this).b.getServerParameters()), ((t2.d) this).c);
    }

    public d(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.inmobi.a aVar, @NonNull s2.c cVar) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback, aVar, cVar);
    }
}
