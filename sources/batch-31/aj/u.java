package aj;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.yk.e.util.AdLog;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: OktMaxNativeCacheUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class u {
    public static volatile u b;
    public final ConcurrentHashMap<String, a> a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: OktMaxNativeCacheUtil.java */
    public static class a {
        public MaxNativeAdLoader a;
        public MaxNativeAdView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MaxAd f29c;

        public final MaxNativeAdView a() {
            return this.b;
        }

        public final MaxNativeAdLoader b() {
            return this.a;
        }

        public final void c(MaxAd maxAd) {
            this.f29c = maxAd;
        }

        public final void d(MaxNativeAdLoader maxNativeAdLoader) {
            this.a = maxNativeAdLoader;
        }

        public final void e(MaxNativeAdView maxNativeAdView) {
            this.b = maxNativeAdView;
        }

        public final MaxAd f() {
            return this.f29c;
        }
    }

    public final synchronized void b(String str) {
        try {
            a aVar = this.a.get(str);
            if (aVar != null) {
                MaxAd maxAdF = aVar.f();
                MaxNativeAdLoader maxNativeAdLoaderB = aVar.b();
                maxNativeAdLoaderB.destroy(maxAdF);
                maxNativeAdLoaderB.destroy();
                this.a.remove(str);
                AdLog.d("OktMaxNativeCacheUtil", "destroy " + str + " " + this.a.toString());
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final synchronized a d(String str) {
        Exception e;
        a aVar;
        a aVar2 = null;
        try {
            aVar = this.a.get(str);
            if (aVar != null) {
                try {
                    AdLog.d("OktMaxNativeCacheUtil", "has cache, adPlcId " + str);
                    this.a.remove(str);
                } catch (Exception e2) {
                    e = e2;
                    aVar2 = aVar;
                    AdLog.e(e.getMessage(), e);
                    aVar = aVar2;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return aVar;
    }

    public static u a() {
        if (b == null) {
            synchronized (u.class) {
                if (b == null) {
                    b = new u();
                }
            }
        }
        return b;
    }

    public final void c(String str, a aVar) {
        try {
            this.a.putIfAbsent(str, aVar);
            AdLog.d("OktMaxNativeCacheUtil", "putCache, cacheAdMap " + this.a.toString());
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
