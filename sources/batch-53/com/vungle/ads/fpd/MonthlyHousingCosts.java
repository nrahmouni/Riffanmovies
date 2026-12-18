package com.vungle.ads.fpd;

import ci.g;
import com.safedk.android.internal.d;
import wh.i;

/* JADX INFO: compiled from: Demographic.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum MonthlyHousingCosts {
    UNDER_500(0, new g(Integer.MIN_VALUE, d.c)),
    FROM_500_TO_1000(1, new g(501, 1000)),
    FROM_1000_TO_1500(2, new g(1001, 1500)),
    FROM_1500_TO_2000(3, new g(1501, 2000)),
    FROM_2000_TO_2500(4, new g(2001, 2500)),
    FROM_2500_TO_3000(5, new g(2501, 3000)),
    FROM_3000_TO_3500(6, new g(3001, 3500)),
    FROM_3500_TO_4000(7, new g(3501, 4000)),
    FROM_4000_TO_4500(8, new g(4001, 4500)),
    OVER_4500(9, new g(4501, Integer.MAX_VALUE));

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
        public final MonthlyHousingCosts fromCost$vungle_ads_release(int i) {
            boolean z;
            for (MonthlyHousingCosts monthlyHousingCosts : MonthlyHousingCosts.values()) {
                g range = monthlyHousingCosts.getRange();
                int iE = range.e();
                if (i <= range.f() && iE <= i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (monthlyHousingCosts == null) {
                        return MonthlyHousingCosts.UNDER_500;
                    }
                    return monthlyHousingCosts;
                }
            }
            monthlyHousingCosts = null;
            if (monthlyHousingCosts == null) {
                return MonthlyHousingCosts.UNDER_500;
            }
            return monthlyHousingCosts;
        }
    }

    public final int getId() {
        return this.id;
    }

    public final g getRange() {
        return this.range;
    }

    MonthlyHousingCosts(int i, g gVar) {
        this.id = i;
        this.range = gVar;
    }
}
