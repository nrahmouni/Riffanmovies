package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q7 implements c3 {
    private final r8 a;
    private final gq b;
    private final IronSource.AD_UNIT c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public q7(r8 r8Var, gq gqVar, IronSource.AD_UNIT ad_unit) {
        wh.p.g(r8Var, "adFormatConfigurations");
        wh.p.g(ad_unit, "adFormat");
        this.a = r8Var;
        this.b = gqVar;
        this.c = ad_unit;
    }

    public yi a(cq cqVar) {
        NetworkSettings networkSettingsB;
        cr crVarF;
        wh.p.g(cqVar, "providerName");
        gq gqVar = this.b;
        if (gqVar == null || (networkSettingsB = gqVar.b(cqVar.value())) == null) {
            return null;
        }
        int i = a.a[this.c.ordinal()];
        if (i == 1) {
            t6 t6VarC = this.a.c();
            if (t6VarC != null) {
                return new y6(new a3(networkSettingsB, networkSettingsB.getBannerSettings(), this.c), t6VarC);
            }
            return null;
        }
        if (i != 2) {
            if (i == 3 && (crVarF = this.a.f()) != null) {
                return new pq(new a3(networkSettingsB, networkSettingsB.getRewardedVideoSettings(), this.c), crVarF);
            }
            return null;
        }
        qj qjVarD = this.a.d();
        if (qjVarD != null) {
            return new tj(new a3(networkSettingsB, networkSettingsB.getInterstitialSettings(), this.c), qjVarD);
        }
        return null;
    }
}
