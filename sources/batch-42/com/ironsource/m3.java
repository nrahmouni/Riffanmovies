package com.ironsource;

import com.ironsource.mediationsdk.IronSource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m3 implements n3 {
    private final IronSource.AD_UNIT a;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public m3(IronSource.AD_UNIT ad_unit) {
        wh.p.g(ad_unit, "adFormat");
        this.a = ad_unit;
    }

    @Override // com.ironsource.n3
    public o3 a(j3 j3Var) {
        wh.p.g(j3Var, "eventBaseData");
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            return new pj(j3Var);
        }
        if (i == 2) {
            return new br(j3Var);
        }
        if (i == 3) {
            return new q6(j3Var);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + this.a);
    }
}
