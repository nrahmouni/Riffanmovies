package w2;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: IronSourceBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b implements MediationBannerAd {

    @VisibleForTesting
    public static final ConcurrentHashMap<String, WeakReference<b>> i = new ConcurrentHashMap<>();
    public static final c j = new c();
    public MediationBannerAdCallback a;
    public final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> b;
    public FrameLayout c;
    public ISDemandOnlyBannerLayout d;
    public final AdSize e;
    public ISBannerSize f;
    public final Context g;
    public final String h;

    public static void a(@NonNull String str) {
        for (String str2 : i.keySet()) {
            if (!str2.equals(str)) {
                Log.d(d.a, String.format("IronSource Banner Destroy ad with instance ID: %s", str2));
                IronSource.destroyISDemandOnlyBanner(str2);
                j(str2);
            }
        }
    }

    public static b d(@NonNull String str) {
        ConcurrentHashMap<String, WeakReference<b>> concurrentHashMap = i;
        if (concurrentHashMap.containsKey(str)) {
            return concurrentHashMap.get(str).get();
        }
        return null;
    }

    public static void j(@NonNull String str) {
        i.remove(str);
    }

    public MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> b() {
        return this.b;
    }

    public MediationBannerAdCallback c() {
        return this.a;
    }

    public FrameLayout e() {
        return this.c;
    }

    public ISDemandOnlyBannerLayout f() {
        return this.d;
    }

    public final boolean g() {
        AdError adErrorI = a.i(this.g, this.h);
        if (adErrorI != null) {
            i(adErrorI);
            return false;
        }
        if (!a.c(this.h, i)) {
            i(new AdError(103, "An IronSource banner is already loaded for instance ID: " + this.h, "com.google.ads.mediation.ironsource"));
            return false;
        }
        ISBannerSize iSBannerSizeF = a.f(this.g, this.e);
        this.f = iSBannerSizeF;
        if (iSBannerSizeF != null) {
            return true;
        }
        i(new AdError(105, "There is no matching IronSource banner ad size for Google ad size: " + this.e, "com.google.ads.mediation.ironsource"));
        return false;
    }

    @NonNull
    public View getView() {
        return this.c;
    }

    public final void i(@NonNull AdError adError) {
        Log.w(d.a, adError.toString());
        MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback = this.b;
        if (mediationAdLoadCallback != null) {
            mediationAdLoadCallback.onFailure(adError);
        }
    }

    public void k(MediationBannerAdCallback mediationBannerAdCallback) {
        this.a = mediationBannerAdCallback;
    }

    public b(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        this.h = mediationBannerAdConfiguration.getServerParameters().getString("instanceId", "0");
        this.g = mediationBannerAdConfiguration.getContext();
        this.e = mediationBannerAdConfiguration.getAdSize();
        this.b = mediationAdLoadCallback;
    }

    public void h() {
        if (!g()) {
            return;
        }
        Activity activity = (Activity) this.g;
        i.put(this.h, new WeakReference<>(this));
        this.c = new FrameLayout(this.g);
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayoutCreateBannerForDemandOnly = IronSource.createBannerForDemandOnly(activity, this.f);
        this.d = iSDemandOnlyBannerLayoutCreateBannerForDemandOnly;
        iSDemandOnlyBannerLayoutCreateBannerForDemandOnly.setBannerDemandOnlyListener(j);
        Log.d(d.a, String.format("Loading IronSource banner ad with instance ID: %s", this.h));
        IronSource.loadISDemandOnlyBanner(activity, this.d, this.h);
    }
}
