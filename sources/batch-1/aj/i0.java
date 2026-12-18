package aj;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.yk.e.util.AdLog;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: OktMaxInterstitialCacheUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i0 {
    public static volatile i0 c;
    public final ConcurrentHashMap<String, a> a = new ConcurrentHashMap<>();
    public String b = "OktMaxInterstitialCacheUtil";

    /* JADX INFO: compiled from: OktMaxInterstitialCacheUtil.java */
    public static class a {
        public MaxInterstitialAd a;
        public MaxAd b;

        public final MaxInterstitialAd a() {
            return this.a;
        }

        public final void b(MaxAd maxAd) {
            this.b = maxAd;
        }

        public final void c(MaxInterstitialAd maxInterstitialAd) {
            this.a = maxInterstitialAd;
        }

        public final MaxAd d() {
            return this.b;
        }
    }

    public final synchronized a a(String str) {
        Exception e;
        a aVar;
        a aVar2 = null;
        try {
            aVar = this.a.get(str);
            if (aVar != null) {
                try {
                    AdLog.d(this.b, "has cache, unitID " + str);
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

    public static i0 b() {
        if (c == null) {
            synchronized (i0.class) {
                c = new i0();
            }
        }
        return c;
    }

    public final void c(String str, a aVar) {
        try {
            this.a.putIfAbsent(str, aVar);
            AdLog.d(this.b, "putCache, cacheAdMap " + this.a.toString());
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
