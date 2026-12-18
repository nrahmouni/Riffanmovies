package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlay;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class e1 {
    private final IronSource.AD_UNIT a;
    private final UUID b;
    private final String c;
    private Placement d;
    private final ju e;
    private final Double f;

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

    public e1(IronSource.AD_UNIT ad_unit, UUID uuid, String str, Placement placement, ju juVar, Double d) {
        wh.p.g(ad_unit, ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT);
        wh.p.g(uuid, "adId");
        wh.p.g(str, "adUnitId");
        this.a = ad_unit;
        this.b = uuid;
        this.c = str;
        this.d = placement;
        this.e = juVar;
        this.f = d;
    }

    public /* synthetic */ e1(IronSource.AD_UNIT ad_unit, UUID uuid, String str, Placement placement, ju juVar, Double d, int i, wh.i iVar) {
        this(ad_unit, uuid, str, (i & 8) != 0 ? null : placement, (i & 16) != 0 ? null : juVar, (i & 32) != 0 ? null : d);
    }

    public final IronSource.AD_UNIT a() {
        return this.a;
    }

    public final void a(Placement placement) {
        this.d = placement;
    }

    public final UUID b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final Double d() {
        return this.f;
    }

    public final LevelPlay.AdFormat e() {
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            return LevelPlay.AdFormat.REWARDED;
        }
        if (i == 2) {
            return LevelPlay.AdFormat.INTERSTITIAL;
        }
        if (i == 3) {
            return LevelPlay.AdFormat.BANNER;
        }
        if (i == 4) {
            return LevelPlay.AdFormat.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Placement f() {
        return this.d;
    }

    public final ju g() {
        return this.e;
    }
}
