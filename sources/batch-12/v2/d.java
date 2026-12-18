package v2;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import s2.e;
import s2.i;
import s2.j;
import s2.k;

/* JADX INFO: compiled from: InMobiWaterfallRewardedAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends t2.d {

    /* JADX INFO: compiled from: InMobiWaterfallRewardedAd.java */
    public class a implements com.google.ads.mediation.inmobi.a.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ long b;

        public a(Context context, long j2) {
            this.a = context;
            this.b = j2;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(InMobiMediationAdapter.TAG, adError.toString());
            if (((t2.d) d.this).c != null) {
                ((t2.d) d.this).c.onFailure(adError);
            }
        }

        public void onInitializeSuccess() {
            d dVar = d.this;
            dVar.a(this.a, this.b, ((t2.d) dVar).c);
        }
    }

    public void b(k kVar) {
        i iVarA = j.a(((t2.d) this).b.getContext(), ((t2.d) this).b.getMediationExtras(), "c_admob");
        kVar.d(iVarA.b());
        kVar.e(iVarA.a());
        kVar.b();
    }

    public void g() {
        Context context = ((t2.d) this).b.getContext();
        Bundle serverParameters = ((t2.d) this).b.getServerParameters();
        String string = serverParameters.getString("accountid");
        long jG = e.g(serverParameters);
        AdError adErrorK = e.k(string, jG);
        if (adErrorK != null) {
            ((t2.d) this).c.onFailure(adErrorK);
        } else {
            ((t2.d) this).d.b(context, string, new a(context, jG));
        }
    }

    public d(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.inmobi.a aVar, @NonNull s2.c cVar) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback, aVar, cVar);
    }
}
