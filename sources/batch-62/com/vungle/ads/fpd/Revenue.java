package com.vungle.ads.fpd;

import com.vungle.ads.internal.util.RangeUtil;
import java.util.List;
import jh.b0;
import ri.b;
import ri.f;
import ui.d;
import vi.f0;
import vi.k1;
import vi.u1;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Revenue.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@f
public final class Revenue {
    public static final Companion Companion = new Companion(null);
    private Float earningsByPlacementUSD;
    private Boolean isUserAPurchaser;
    private Boolean isUserASubscriber;
    private Float last30DaysMeanSpendUSD;
    private Float last30DaysMedianSpendUSD;
    private Float last30DaysPlacementFillRate;
    private Float last30DaysTotalSpendUSD;
    private Float last30DaysUserLtvUSD;
    private Float last30DaysUserPltvUSD;
    private Float last7DaysMeanSpendUSD;
    private Float last7DaysMedianSpendUSD;
    private Float last7DaysPlacementFillRate;
    private Float last7DaysTotalSpendUSD;
    private Float last7DaysUserLtvUSD;
    private Float last7DaysUserPltvUSD;
    private List<String> topNAdomain;
    private Float totalEarningsUSD;

    /* JADX INFO: compiled from: Revenue.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<Revenue> serializer() {
            return Revenue$$serializer.INSTANCE;
        }
    }

    public Revenue() {
    }

    private static /* synthetic */ void getEarningsByPlacementUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysMeanSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysMedianSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysPlacementFillRate$annotations() {
    }

    private static /* synthetic */ void getLast30DaysTotalSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysUserLtvUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysUserPltvUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysMeanSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysMedianSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysPlacementFillRate$annotations() {
    }

    private static /* synthetic */ void getLast7DaysTotalSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysUserLtvUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysUserPltvUSD$annotations() {
    }

    private static /* synthetic */ void getTopNAdomain$annotations() {
    }

    private static /* synthetic */ void getTotalEarningsUSD$annotations() {
    }

    private static /* synthetic */ void isUserAPurchaser$annotations() {
    }

    private static /* synthetic */ void isUserASubscriber$annotations() {
    }

    public /* synthetic */ Revenue(int i2, Float f, Float f3, List list, Boolean bool, Boolean bool2, Float f4, Float f5, Float f6, Float f7, Float f9, Float f10, Float f11, Float f12, Float f13, Float f14, Float f15, Float f16, u1 u1Var) {
        if ((i2 & 0) != 0) {
            k1.a(i2, 0, Revenue$$serializer.INSTANCE.getDescriptor());
        }
        if ((i2 & 1) == 0) {
            this.totalEarningsUSD = null;
        } else {
            this.totalEarningsUSD = f;
        }
        if ((i2 & 2) == 0) {
            this.earningsByPlacementUSD = null;
        } else {
            this.earningsByPlacementUSD = f3;
        }
        if ((i2 & 4) == 0) {
            this.topNAdomain = null;
        } else {
            this.topNAdomain = list;
        }
        if ((i2 & 8) == 0) {
            this.isUserAPurchaser = null;
        } else {
            this.isUserAPurchaser = bool;
        }
        if ((i2 & 16) == 0) {
            this.isUserASubscriber = null;
        } else {
            this.isUserASubscriber = bool2;
        }
        if ((i2 & 32) == 0) {
            this.last7DaysTotalSpendUSD = null;
        } else {
            this.last7DaysTotalSpendUSD = f4;
        }
        if ((i2 & 64) == 0) {
            this.last7DaysMedianSpendUSD = null;
        } else {
            this.last7DaysMedianSpendUSD = f5;
        }
        if ((i2 & 128) == 0) {
            this.last7DaysMeanSpendUSD = null;
        } else {
            this.last7DaysMeanSpendUSD = f6;
        }
        if ((i2 & 256) == 0) {
            this.last30DaysTotalSpendUSD = null;
        } else {
            this.last30DaysTotalSpendUSD = f7;
        }
        if ((i2 & 512) == 0) {
            this.last30DaysMedianSpendUSD = null;
        } else {
            this.last30DaysMedianSpendUSD = f9;
        }
        if ((i2 & 1024) == 0) {
            this.last30DaysMeanSpendUSD = null;
        } else {
            this.last30DaysMeanSpendUSD = f10;
        }
        if ((i2 & 2048) == 0) {
            this.last7DaysUserPltvUSD = null;
        } else {
            this.last7DaysUserPltvUSD = f11;
        }
        if ((i2 & 4096) == 0) {
            this.last7DaysUserLtvUSD = null;
        } else {
            this.last7DaysUserLtvUSD = f12;
        }
        if ((i2 & 8192) == 0) {
            this.last30DaysUserPltvUSD = null;
        } else {
            this.last30DaysUserPltvUSD = f13;
        }
        if ((i2 & 16384) == 0) {
            this.last30DaysUserLtvUSD = null;
        } else {
            this.last30DaysUserLtvUSD = f14;
        }
        if ((32768 & i2) == 0) {
            this.last7DaysPlacementFillRate = null;
        } else {
            this.last7DaysPlacementFillRate = f15;
        }
        if ((i2 & 65536) == 0) {
            this.last30DaysPlacementFillRate = null;
        } else {
            this.last30DaysPlacementFillRate = f16;
        }
    }

    public static final void write$Self(Revenue revenue, d dVar, ti.f fVar) {
        p.g(revenue, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        if (dVar.h(fVar, 0) || revenue.totalEarningsUSD != null) {
            dVar.G(fVar, 0, f0.a, revenue.totalEarningsUSD);
        }
        if (dVar.h(fVar, 1) || revenue.earningsByPlacementUSD != null) {
            dVar.G(fVar, 1, f0.a, revenue.earningsByPlacementUSD);
        }
        if (dVar.h(fVar, 2) || revenue.topNAdomain != null) {
            dVar.G(fVar, 2, new vi.f(z1.a), revenue.topNAdomain);
        }
        if (dVar.h(fVar, 3) || revenue.isUserAPurchaser != null) {
            dVar.G(fVar, 3, vi.i.a, revenue.isUserAPurchaser);
        }
        if (dVar.h(fVar, 4) || revenue.isUserASubscriber != null) {
            dVar.G(fVar, 4, vi.i.a, revenue.isUserASubscriber);
        }
        if (dVar.h(fVar, 5) || revenue.last7DaysTotalSpendUSD != null) {
            dVar.G(fVar, 5, f0.a, revenue.last7DaysTotalSpendUSD);
        }
        if (dVar.h(fVar, 6) || revenue.last7DaysMedianSpendUSD != null) {
            dVar.G(fVar, 6, f0.a, revenue.last7DaysMedianSpendUSD);
        }
        if (dVar.h(fVar, 7) || revenue.last7DaysMeanSpendUSD != null) {
            dVar.G(fVar, 7, f0.a, revenue.last7DaysMeanSpendUSD);
        }
        if (dVar.h(fVar, 8) || revenue.last30DaysTotalSpendUSD != null) {
            dVar.G(fVar, 8, f0.a, revenue.last30DaysTotalSpendUSD);
        }
        if (dVar.h(fVar, 9) || revenue.last30DaysMedianSpendUSD != null) {
            dVar.G(fVar, 9, f0.a, revenue.last30DaysMedianSpendUSD);
        }
        if (dVar.h(fVar, 10) || revenue.last30DaysMeanSpendUSD != null) {
            dVar.G(fVar, 10, f0.a, revenue.last30DaysMeanSpendUSD);
        }
        if (dVar.h(fVar, 11) || revenue.last7DaysUserPltvUSD != null) {
            dVar.G(fVar, 11, f0.a, revenue.last7DaysUserPltvUSD);
        }
        if (dVar.h(fVar, 12) || revenue.last7DaysUserLtvUSD != null) {
            dVar.G(fVar, 12, f0.a, revenue.last7DaysUserLtvUSD);
        }
        if (dVar.h(fVar, 13) || revenue.last30DaysUserPltvUSD != null) {
            dVar.G(fVar, 13, f0.a, revenue.last30DaysUserPltvUSD);
        }
        if (dVar.h(fVar, 14) || revenue.last30DaysUserLtvUSD != null) {
            dVar.G(fVar, 14, f0.a, revenue.last30DaysUserLtvUSD);
        }
        if (dVar.h(fVar, 15) || revenue.last7DaysPlacementFillRate != null) {
            dVar.G(fVar, 15, f0.a, revenue.last7DaysPlacementFillRate);
        }
        if (dVar.h(fVar, 16) || revenue.last30DaysPlacementFillRate != null) {
            dVar.G(fVar, 16, f0.a, revenue.last30DaysPlacementFillRate);
        }
    }

    public final Revenue setEarningsByPlacement(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.earningsByPlacementUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast30DaysMeanSpendUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last30DaysMeanSpendUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast30DaysMedianSpendUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last30DaysMedianSpendUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast30DaysPlacementFillRate(float f) {
        if (RangeUtil.INSTANCE.isInRange(f, 0.0f, 100.0f)) {
            this.last30DaysPlacementFillRate = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast30DaysTotalSpendUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last30DaysTotalSpendUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast30DaysUserLtvUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last30DaysUserLtvUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast30DaysUserPltvUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last30DaysUserPltvUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast7DaysMeanSpendUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last7DaysMeanSpendUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast7DaysMedianSpendUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last7DaysMedianSpendUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast7DaysPlacementFillRate(float f) {
        if (RangeUtil.INSTANCE.isInRange(f, 0.0f, 100.0f)) {
            this.last7DaysPlacementFillRate = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast7DaysTotalSpendUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last7DaysTotalSpendUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast7DaysUserLtvUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last7DaysUserLtvUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setLast7DaysUserPltvUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.last7DaysUserPltvUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setTopNAdomain(List<String> list) {
        this.topNAdomain = list != null ? b0.D0(list) : null;
        return this;
    }

    public final Revenue setTotalEarningsUsd(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, null)) {
            this.totalEarningsUSD = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setIsUserAPurchaser(boolean z) {
        this.isUserAPurchaser = Boolean.valueOf(z);
        return this;
    }

    public final Revenue setIsUserASubscriber(boolean z) {
        this.isUserASubscriber = Boolean.valueOf(z);
        return this;
    }
}
