package v2;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import s2.e;
import s2.i;
import s2.j;
import s2.n;

/* JADX INFO: compiled from: InMobiWaterfallNativeAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c extends t2.c {

    /* JADX INFO: compiled from: InMobiWaterfallNativeAd.java */
    public class a implements com.google.ads.mediation.inmobi.a.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ long b;

        public a(Context context, long j2) {
            this.a = context;
            this.b = j2;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(InMobiMediationAdapter.TAG, adError.toString());
            if (((t2.c) c.this).b != null) {
                ((t2.c) c.this).b.onFailure(adError);
            }
        }

        public void onInitializeSuccess() {
            c.this.a(this.a, this.b);
        }
    }

    public void b(n nVar) {
        i iVarA = j.a(((t2.c) this).a.getContext(), ((t2.c) this).a.getMediationExtras(), "c_admob");
        nVar.n(iVarA.b());
        nVar.o(iVarA.a());
        nVar.i();
    }

    public void f() {
        Context context = ((t2.c) this).a.getContext();
        Bundle serverParameters = ((t2.c) this).a.getServerParameters();
        String string = serverParameters.getString("accountid");
        long jG = e.g(serverParameters);
        AdError adErrorK = e.k(string, jG);
        if (adErrorK != null) {
            ((t2.c) this).b.onFailure(adErrorK);
        } else {
            ((t2.c) this).e.b(context, string, new a(context, jG));
        }
    }

    public c(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.inmobi.a aVar, @NonNull s2.c cVar) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback, aVar, cVar);
    }
}
