package u2;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import s2.e;
import s2.i;
import s2.j;
import s2.n;

/* JADX INFO: compiled from: InMobiRtbNativeAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c extends t2.c {
    public void b(n nVar) {
        i iVarA = j.a(((t2.c) this).a.getContext(), ((t2.c) this).a.getMediationExtras(), "c_google");
        nVar.n(iVarA.b());
        nVar.o(iVarA.a());
        nVar.j(((t2.c) this).a.getBidResponse().getBytes());
    }

    public void c() {
        a(((t2.c) this).a.getContext(), e.g(((t2.c) this).a.getServerParameters()));
    }

    public c(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.inmobi.a aVar, @NonNull s2.c cVar) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback, aVar, cVar);
    }
}
