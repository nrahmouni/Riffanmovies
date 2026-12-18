package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class v2 {
    public static final v2 a = new v2();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    private v2() {
    }

    public static final je.a a(IronSource.AD_UNIT ad_unit) {
        wh.p.g(ad_unit, com.ironsource.mediationsdk.d.w);
        int i = a.a[ad_unit.ordinal()];
        if (i == 1) {
            return je.a.REWARDED_VIDEO;
        }
        if (i == 2) {
            return je.a.INTERSTITIAL;
        }
        if (i == 3) {
            return je.a.BANNER;
        }
        if (i == 4) {
            return je.a.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
