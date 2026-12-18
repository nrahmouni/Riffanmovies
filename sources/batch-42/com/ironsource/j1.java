package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.ISContainerParams;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j1 extends zl {
    private final xb b;
    private final au.b c;
    private final ai d;

    public j1() {
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        this.b = new xb(ad_unit, c2.b.a, null, null, 12, null);
        au.b bVarA = au.a(ad_unit);
        wh.p.f(bVarA, "createLogFactory(IronSource.AD_UNIT.BANNER)");
        this.c = bVarA;
        this.d = qm.r.d().t();
    }

    private final ISBannerSize a(LevelPlayAdSize levelPlayAdSize) {
        LevelPlayAdSize fallbackAdSize$mediationsdk_release = levelPlayAdSize.getFallbackAdSize$mediationsdk_release();
        if (fallbackAdSize$mediationsdk_release == null) {
            fallbackAdSize$mediationsdk_release = LevelPlayAdSize.BANNER;
        }
        ISBannerSize iSBannerSizeB = b(fallbackAdSize$mediationsdk_release);
        iSBannerSizeB.setAdaptive(true);
        iSBannerSizeB.containerParams = new ISContainerParams(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        return iSBannerSizeB;
    }

    public static /* synthetic */ String a(j1 j1Var, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return j1Var.a(str, str2);
    }

    private final ISBannerSize c(LevelPlayAdSize levelPlayAdSize) {
        if (wh.p.b(levelPlayAdSize, LevelPlayAdSize.LARGE)) {
            return new ISBannerSize("LARGE", levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        }
        if (wh.p.b(levelPlayAdSize, LevelPlayAdSize.MEDIUM_RECTANGLE)) {
            return new ISBannerSize("RECTANGLE", levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        }
        if (wh.p.b(levelPlayAdSize, LevelPlayAdSize.LEADERBOARD)) {
            return new ISBannerSize("SMART", 0, 0);
        }
        return wh.p.b(levelPlayAdSize, LevelPlayAdSize.Companion.createCustomSize(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight())) ? new ISBannerSize(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight()) : new ISBannerSize("BANNER", levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
    }

    private final Float c() {
        hl hlVarA = this.d.a();
        Float fValueOf = hlVarA != null ? Float.valueOf(hlVarA.i()) : null;
        if (fValueOf != null) {
            return fValueOf;
        }
        this.b.h().f("MaxScreenSizePercentageForBannerHeight is null: Error getting sdk configurations");
        return null;
    }

    public final int a(int i) {
        return com.ironsource.mediationsdk.l.a(i);
    }

    public final String a(String str, String str2) {
        String strA = this.c.a(str, str2);
        wh.p.f(strA, "logFactory.createLogMessage(message, suffix)");
        return strA;
    }

    public final ISBannerSize b(LevelPlayAdSize levelPlayAdSize) {
        wh.p.g(levelPlayAdSize, sh.f);
        boolean zIsAdaptive = levelPlayAdSize.isAdaptive();
        if (zIsAdaptive) {
            return a(levelPlayAdSize);
        }
        if (zIsAdaptive) {
            throw new NoWhenBranchMatchedException();
        }
        return c(levelPlayAdSize);
    }

    public final Integer b(Context context) {
        wh.p.g(context, "context");
        Float fC = c();
        if (fC != null) {
            return Integer.valueOf(yh.b.b(fC.floatValue() * ya.a.a(context)));
        }
        return null;
    }

    public final List<LevelPlayAdSize> b() {
        hl hlVarA = this.d.a();
        if (hlVarA != null) {
            return hlVarA.h();
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final boolean d() {
        return qm.r.d().t().c();
    }
}
