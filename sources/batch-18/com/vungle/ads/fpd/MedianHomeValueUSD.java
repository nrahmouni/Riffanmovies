package com.vungle.ads.fpd;

import ci.g;
import io.bidmachine.media3.common.util.Log;
import wh.i;

/* JADX INFO: compiled from: Demographic.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public enum MedianHomeValueUSD {
    UNDER_100K(0, new g(Integer.MIN_VALUE, 100000)),
    FROM_100K_TO_300K(1, new g(100001, 300000)),
    FROM_300K_TO_500K(2, new g(300001, 500000)),
    FROM_500K_TO_700K(3, new g(500001, 700000)),
    FROM_700K_TO_900K(4, new g(700001, 900000)),
    FROM_900K_TO_1M1(5, new g(900001, 1100000)),
    FROM_1M1_TO_1M3(6, new g(1100001, 1300000)),
    FROM_1M3_TO_1M5(7, new g(1300001, 1500000)),
    FROM_1M5_TO_1M7(8, new g(1500001, 1700000)),
    OVER_1M7(9, new g(1700001, Log.LOG_LEVEL_OFF));

    public static final Companion Companion = new Companion(null);
    private final int id;
    private final g range;

    /* JADX INFO: compiled from: Demographic.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0027 */
        /* JADX WARN: Code duplicated, block: B:18:? */
        public final MedianHomeValueUSD fromPrice$vungle_ads_release(int i) {
            boolean z;
            for (MedianHomeValueUSD medianHomeValueUSD : MedianHomeValueUSD.values()) {
                g range = medianHomeValueUSD.getRange();
                int iE = range.e();
                if (i <= range.f() && iE <= i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (medianHomeValueUSD == null) {
                        return MedianHomeValueUSD.UNDER_100K;
                    }
                    return medianHomeValueUSD;
                }
            }
            medianHomeValueUSD = null;
            if (medianHomeValueUSD == null) {
                return MedianHomeValueUSD.UNDER_100K;
            }
            return medianHomeValueUSD;
        }
    }

    public final int getId() {
        return this.id;
    }

    public final g getRange() {
        return this.range;
    }

    MedianHomeValueUSD(int i, g gVar) {
        this.id = i;
        this.range = gVar;
    }
}
