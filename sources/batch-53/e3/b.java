package e3;

import com.google.ads.mediation.unity.UnityAdsAdapterUtils;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: compiled from: UnityInterstitialEventAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b {
    public final MediationInterstitialListener a;
    public final MediationInterstitialAdapter b;

    /* JADX INFO: compiled from: UnityInterstitialEventAdapter.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UnityAdsAdapterUtils.AdEvent.values().length];
            a = iArr;
            try {
                iArr[UnityAdsAdapterUtils.AdEvent.LOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[UnityAdsAdapterUtils.AdEvent.OPENED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[UnityAdsAdapterUtils.AdEvent.CLICKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[UnityAdsAdapterUtils.AdEvent.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[UnityAdsAdapterUtils.AdEvent.LEFT_APPLICATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public void a(UnityAdsAdapterUtils.AdEvent adEvent) {
        if (this.a == null) {
            return;
        }
        int i = a.a[adEvent.ordinal()];
        if (i == 1) {
            this.a.onAdLoaded(this.b);
            return;
        }
        if (i == 2) {
            this.a.onAdOpened(this.b);
            return;
        }
        if (i == 3) {
            this.a.onAdClicked(this.b);
        } else if (i == 4) {
            this.a.onAdClosed(this.b);
        } else {
            if (i != 5) {
                return;
            }
            this.a.onAdLeftApplication(this.b);
        }
    }

    public b(MediationInterstitialListener mediationInterstitialListener, MediationInterstitialAdapter mediationInterstitialAdapter) {
        this.a = mediationInterstitialListener;
        this.b = mediationInterstitialAdapter;
    }
}
