package w2;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.ironsource.mediationsdk.IronSource;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: IronSourceInterstitialAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class e implements MediationInterstitialAd {

    @VisibleForTesting
    public static final ConcurrentHashMap<String, WeakReference<e>> e = new ConcurrentHashMap<>();
    public static final f f = new f();
    public MediationInterstitialAdCallback a;
    public final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> b;
    public final Context c;
    public final String d;

    public static e a(@NonNull String str) {
        ConcurrentHashMap<String, WeakReference<e>> concurrentHashMap = e;
        if (concurrentHashMap.containsKey(str)) {
            return concurrentHashMap.get(str).get();
        }
        return null;
    }

    public static f c() {
        return f;
    }

    public static void i(@NonNull String str) {
        e.remove(str);
    }

    public MediationInterstitialAdCallback b() {
        return this.a;
    }

    public MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> d() {
        return this.b;
    }

    public final boolean e() {
        AdError adErrorI = a.i(this.c, this.d);
        if (adErrorI != null) {
            h(adErrorI);
            return false;
        }
        if (a.c(this.d, e)) {
            return true;
        }
        h(new AdError(103, String.format("An IronSource interstitial ad is already loading for instance ID: %s", this.d), "com.google.ads.mediation.ironsource"));
        return false;
    }

    public final void h(@NonNull AdError adError) {
        Log.e(d.a, adError.toString());
        MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback = this.b;
        if (mediationAdLoadCallback != null) {
            mediationAdLoadCallback.onFailure(adError);
        }
    }

    public void j(@NonNull MediationInterstitialAdCallback mediationInterstitialAdCallback) {
        this.a = mediationInterstitialAdCallback;
    }

    public void showAd(@NonNull Context context) {
        IronSource.showISDemandOnlyInterstitial(this.d);
    }

    public e(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        this.d = mediationInterstitialAdConfiguration.getServerParameters().getString("instanceId", "0");
        this.c = mediationInterstitialAdConfiguration.getContext();
        this.b = mediationAdLoadCallback;
    }

    public final boolean f() {
        if (!e()) {
            return false;
        }
        e.put(this.d, new WeakReference<>(this));
        Log.d(d.a, String.format("Loading IronSource interstitial ad with instance ID: %s", this.d));
        return true;
    }

    public void g() {
        if (!f()) {
            return;
        }
        IronSource.loadISDemandOnlyInterstitial((Activity) this.c, this.d);
    }
}
