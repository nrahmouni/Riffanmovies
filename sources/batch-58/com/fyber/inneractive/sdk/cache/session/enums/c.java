package com.fyber.inneractive.sdk.cache.session.enums;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;

/* JADX WARN: Enum visitor error
ny4cht.hn6rpj: Init of enum field 'REWARDED_VIDEO' uses external variables
	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:133)
	at jadx.core.dex.visitors.EnumVisitor.gr6q53(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:80)
	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:46)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:139)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c BANNER_DISPLAY;
    public static final c INTERSTITIAL_DISPLAY;
    public static final c INTERSTITIAL_VIDEO;
    public static final c NONE;
    public static final c RECTANGLE_DISPLAY;
    public static final c REWARDED_DISPLAY;
    public static final c REWARDED_VIDEO;
    private boolean mShouldCountCompletion;
    private UnitDisplayType mType;

    public static c a(String str, String str2) {
        int i = b.a[UnitDisplayType.fromValue(str).ordinal()];
        if (i == 1) {
            return str2.contains("video") ? REWARDED_VIDEO : REWARDED_DISPLAY;
        }
        if (i == 2) {
            return RECTANGLE_DISPLAY;
        }
        if (i == 3) {
            return BANNER_DISPLAY;
        }
        if (i != 4) {
            return null;
        }
        return str2.contains("video") ? INTERSTITIAL_VIDEO : INTERSTITIAL_DISPLAY;
    }

    static {
        UnitDisplayType unitDisplayType = UnitDisplayType.REWARDED;
        c cVar = new c("REWARDED_VIDEO", 0, unitDisplayType, true);
        REWARDED_VIDEO = cVar;
        UnitDisplayType unitDisplayType2 = UnitDisplayType.INTERSTITIAL;
        c cVar2 = new c("INTERSTITIAL_VIDEO", 1, unitDisplayType2, true);
        INTERSTITIAL_VIDEO = cVar2;
        c cVar3 = new c("RECTANGLE_DISPLAY", 2, UnitDisplayType.MRECT, false);
        RECTANGLE_DISPLAY = cVar3;
        c cVar4 = new c("REWARDED_DISPLAY", 3, unitDisplayType, true);
        REWARDED_DISPLAY = cVar4;
        c cVar5 = new c("BANNER_DISPLAY", 4, UnitDisplayType.BANNER, false);
        BANNER_DISPLAY = cVar5;
        c cVar6 = new c("INTERSTITIAL_DISPLAY", 5, unitDisplayType2, false);
        INTERSTITIAL_DISPLAY = cVar6;
        c cVar7 = new c("NONE", 6, UnitDisplayType.DEFAULT, false);
        NONE = cVar7;
        $VALUES = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final boolean b() {
        return this.mShouldCountCompletion;
    }

    public c(String str, int i, UnitDisplayType unitDisplayType, boolean z) {
        super(str, i);
        this.mType = unitDisplayType;
        this.mShouldCountCompletion = z;
    }

    public final UnitDisplayType a() {
        return this.mType;
    }
}
