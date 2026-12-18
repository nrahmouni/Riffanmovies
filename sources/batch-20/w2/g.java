package w2;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.ironsource.mediationsdk.IronSource;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: IronSourceRewardedAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class g implements MediationRewardedAd {

    @VisibleForTesting
    public static final ConcurrentHashMap<String, WeakReference<g>> e = new ConcurrentHashMap<>();
    public static final h f = new h();
    public MediationRewardedAdCallback a;
    public final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> b;
    public final Context c;
    public final String d;

    public static g a(@NonNull String str) {
        ConcurrentHashMap<String, WeakReference<g>> concurrentHashMap = e;
        if (concurrentHashMap.containsKey(str)) {
            return concurrentHashMap.get(str).get();
        }
        return null;
    }

    public static h b() {
        return f;
    }

    public static void i(@NonNull String str) {
        e.remove(str);
    }

    public MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> c() {
        return this.b;
    }

    public MediationRewardedAdCallback d() {
        return this.a;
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
        h(new AdError(103, String.format("An IronSource Rewarded ad is already loading for instance ID: %s", this.d), "com.google.ads.mediation.ironsource"));
        return false;
    }

    public final void h(@NonNull AdError adError) {
        Log.w(d.a, adError.toString());
        this.b.onFailure(adError);
    }

    public void j(@NonNull MediationRewardedAdCallback mediationRewardedAdCallback) {
        this.a = mediationRewardedAdCallback;
    }

    public void showAd(@NonNull Context context) {
        Log.d(d.a, String.format("Showing IronSource rewarded ad for instance ID: %s", this.d));
        IronSource.showISDemandOnlyRewardedVideo(this.d);
    }

    public g(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        this.d = mediationRewardedAdConfiguration.getServerParameters().getString("instanceId", "0");
        this.c = mediationRewardedAdConfiguration.getContext();
        this.b = mediationAdLoadCallback;
    }

    public final boolean f() {
        if (!e()) {
            return false;
        }
        e.put(this.d, new WeakReference<>(this));
        Log.d(d.a, String.format("Loading IronSource rewarded ad with instance ID: %s", this.d));
        return true;
    }

    public void g() {
        if (!f()) {
            return;
        }
        IronSource.loadISDemandOnlyRewardedVideo((Activity) this.c, this.d);
    }
}
