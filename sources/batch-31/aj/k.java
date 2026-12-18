package aj;

import com.applovin.mediation.MaxAd;
import com.yk.e.util.AdLog;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: OktMaxRewardMaxAdUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k {
    public static volatile k b;
    public final ConcurrentHashMap<String, MaxAd> a = new ConcurrentHashMap<>();

    public final synchronized int a() {
        try {
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return 0;
        }
        return this.a.size();
    }

    public final synchronized MaxAd b(String str) {
        Exception e;
        MaxAd maxAd;
        MaxAd maxAd2 = null;
        try {
            maxAd = this.a.get(str);
            if (maxAd != null) {
                try {
                    this.a.remove(str);
                } catch (Exception e2) {
                    e = e2;
                    maxAd2 = maxAd;
                    AdLog.e(e.getMessage(), e);
                    maxAd = maxAd2;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return maxAd;
    }

    public final synchronized void c(String str, MaxAd maxAd) {
        try {
            this.a.putIfAbsent(str, maxAd);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public static k d() {
        if (b == null) {
            synchronized (f0.class) {
                if (b == null) {
                    b = new k();
                }
            }
        }
        return b;
    }
}
