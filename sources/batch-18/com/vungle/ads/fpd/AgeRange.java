package com.vungle.ads.fpd;

import ci.g;
import io.bidmachine.media3.common.util.Log;
import wh.i;

/* JADX INFO: compiled from: Demographic.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public enum AgeRange {
    AGE_18_20(1, new g(18, 20)),
    AGE_21_30(2, new g(21, 30)),
    AGE_31_40(3, new g(31, 40)),
    AGE_41_50(4, new g(41, 50)),
    AGE_51_60(5, new g(51, 60)),
    AGE_61_70(6, new g(61, 70)),
    AGE_71_75(7, new g(71, 75)),
    OTHERS(0, new g(Integer.MIN_VALUE, Log.LOG_LEVEL_OFF));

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
        public final AgeRange fromAge$vungle_ads_release(int i) {
            boolean z;
            for (AgeRange ageRange : AgeRange.values()) {
                g range = ageRange.getRange();
                int iE = range.e();
                if (i <= range.f() && iE <= i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (ageRange == null) {
                        return AgeRange.OTHERS;
                    }
                    return ageRange;
                }
            }
            ageRange = null;
            if (ageRange == null) {
                return AgeRange.OTHERS;
            }
            return ageRange;
        }
    }

    public final int getId() {
        return this.id;
    }

    public final g getRange() {
        return this.range;
    }

    AgeRange(int i, g gVar) {
        this.id = i;
        this.range = gVar;
    }
}
