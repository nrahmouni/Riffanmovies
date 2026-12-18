package com.vungle.ads.fpd;

import ci.g;
import wh.i;

/* JADX INFO: compiled from: Demographic.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum LengthOfResidence {
    LESS_THAN_ONE_YEAR(0, new g(Integer.MIN_VALUE, 0)),
    ONE_TO_FIVE_YEARS(1, new g(1, 5)),
    SIX_TO_TEN_YEARS(2, new g(6, 10)),
    ELEVEN_TO_TWENTY_YEARS(3, new g(11, 20)),
    TWENTY_ONE_TO_THIRTY_YEARS(4, new g(21, 30)),
    THIRTY_ONE_TO_FORTY_YEARS(5, new g(31, 40)),
    FORTY_ONE_TO_FIFTY_YEARS(6, new g(41, 50)),
    FIFTY_ONE_TO_SIXTY_YEARS(7, new g(51, 60)),
    SIXTY_ONE_TO_SEVENTY_YEARS(8, new g(61, 70)),
    OVER_SEVENTY_ONE_YEARS(9, new g(71, Integer.MAX_VALUE));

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
        public final LengthOfResidence fromYears$vungle_ads_release(int i) {
            boolean z;
            for (LengthOfResidence lengthOfResidence : LengthOfResidence.values()) {
                g range = lengthOfResidence.getRange();
                int iE = range.e();
                if (i <= range.f() && iE <= i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (lengthOfResidence == null) {
                        return LengthOfResidence.LESS_THAN_ONE_YEAR;
                    }
                    return lengthOfResidence;
                }
            }
            lengthOfResidence = null;
            if (lengthOfResidence == null) {
                return LengthOfResidence.LESS_THAN_ONE_YEAR;
            }
            return lengthOfResidence;
        }
    }

    public final int getId() {
        return this.id;
    }

    public final g getRange() {
        return this.range;
    }

    LengthOfResidence(int i, g gVar) {
        this.id = i;
        this.range = gVar;
    }
}
