package v2;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import s2.e;
import s2.i;
import s2.j;
import s2.k;

/* JADX INFO: compiled from: InMobiWaterfallInterstitialAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends t2.b {

    /* JADX INFO: compiled from: InMobiWaterfallInterstitialAd.java */
    public class a implements com.google.ads.mediation.inmobi.a.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ long b;

        public a(Context context, long j2) {
            this.a = context;
            this.b = j2;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(InMobiMediationAdapter.TAG, adError.toString());
            if (((t2.b) b.this).c != null) {
                ((t2.b) b.this).c.onFailure(adError);
            }
        }

        public void onInitializeSuccess() {
            b.this.a(this.a, this.b);
        }
    }

    public void b(k kVar) {
        i iVarA = j.a(((t2.b) this).b.getContext(), ((t2.b) this).b.getMediationExtras(), "c_admob");
        kVar.d(iVarA.b());
        kVar.e(iVarA.a());
        kVar.b();
    }

    public void f() {
        Context context = ((t2.b) this).b.getContext();
        Bundle serverParameters = ((t2.b) this).b.getServerParameters();
        String string = serverParameters.getString("accountid");
        long jG = e.g(serverParameters);
        AdError adErrorK = e.k(string, jG);
        if (adErrorK != null) {
            ((t2.b) this).c.onFailure(adErrorK);
        } else {
            ((t2.b) this).d.b(context, string, new a(context, jG));
        }
    }

    public b(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.inmobi.a aVar, @NonNull s2.c cVar) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback, aVar, cVar);
    }
}
