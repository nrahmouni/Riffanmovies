package v2;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import s2.e;
import s2.f;
import s2.h;
import s2.i;
import s2.j;

/* JADX INFO: compiled from: InMobiWaterfallBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a extends t2.a {

    /* JADX INFO: renamed from: v2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InMobiWaterfallBannerAd.java */
    public class C0034a implements com.google.ads.mediation.inmobi.a.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ long b;
        public final /* synthetic */ AdSize c;

        public C0034a(Context context, long j2, AdSize adSize) {
            this.a = context;
            this.b = j2;
            this.c = adSize;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(InMobiMediationAdapter.TAG, adError.toString());
            ((t2.a) a.this).b.onFailure(adError);
        }

        public void onInitializeSuccess() {
            a.this.a(this.a, this.b, this.c);
        }
    }

    public void b(f fVar) {
        i iVarA = j.a(((t2.a) this).a.getContext(), ((t2.a) this).a.getMediationExtras(), "c_admob");
        fVar.f(iVarA.b());
        fVar.g(iVarA.a());
        fVar.b();
    }

    public void e() {
        Context context = ((t2.a) this).a.getContext();
        AdSize adSizeB = e.b(context, ((t2.a) this).a.getAdSize());
        if (adSizeB == null) {
            AdError adErrorA = h.a(102, String.format("The requested banner size: %s is not supported by InMobi SDK.", ((t2.a) this).a.getAdSize()));
            Log.e(InMobiMediationAdapter.TAG, adErrorA.toString());
            ((t2.a) this).b.onFailure(adErrorA);
            return;
        }
        Bundle serverParameters = ((t2.a) this).a.getServerParameters();
        String string = serverParameters.getString("accountid");
        long jG = e.g(serverParameters);
        AdError adErrorK = e.k(string, jG);
        if (adErrorK != null) {
            ((t2.a) this).b.onFailure(adErrorK);
        } else {
            ((t2.a) this).c.b(context, string, new C0034a(context, jG, adSizeB));
        }
    }

    public a(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.inmobi.a aVar, @NonNull s2.c cVar) {
        super(mediationBannerAdConfiguration, mediationAdLoadCallback, aVar, cVar);
    }
}
