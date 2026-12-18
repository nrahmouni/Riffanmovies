package u2;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import s2.e;
import s2.f;
import s2.i;
import s2.j;

/* JADX INFO: compiled from: InMobiRtbBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a extends t2.a {
    public void b(f fVar) {
        i iVarA = j.a(((t2.a) this).a.getContext(), ((t2.a) this).a.getMediationExtras(), "c_google");
        fVar.f(iVarA.b());
        fVar.g(iVarA.a());
        fVar.c(((t2.a) this).a.getBidResponse().getBytes());
    }

    public void c() {
        Context context = ((t2.a) this).a.getContext();
        AdSize adSizeB = e.b(context, ((t2.a) this).a.getAdSize());
        if (adSizeB == null) {
            adSizeB = ((t2.a) this).a.getAdSize();
        }
        a(context, e.g(((t2.a) this).a.getServerParameters()), adSizeB);
    }

    public a(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.inmobi.a aVar, @NonNull s2.c cVar) {
        super(mediationBannerAdConfiguration, mediationAdLoadCallback, aVar, cVar);
    }
}
