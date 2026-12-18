package com.vungle.ads.fpd;

import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.p0;
import vi.u1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Demographic.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@f
public final class Demographic {
    public static final Companion Companion = new Companion(null);
    private Integer ageRange;
    private Integer lengthOfResidence;
    private Integer medianHomeValueUSD;
    private Integer monthlyHousingPaymentUSD;

    /* JADX INFO: compiled from: Demographic.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<Demographic> serializer() {
            return Demographic$$serializer.INSTANCE;
        }
    }

    public Demographic() {
    }

    private static /* synthetic */ void getAgeRange$annotations() {
    }

    private static /* synthetic */ void getLengthOfResidence$annotations() {
    }

    private static /* synthetic */ void getMedianHomeValueUSD$annotations() {
    }

    private static /* synthetic */ void getMonthlyHousingPaymentUSD$annotations() {
    }

    public /* synthetic */ Demographic(int i, Integer num, Integer num2, Integer num3, Integer num4, u1 u1Var) {
        if ((i & 0) != 0) {
            k1.a(i, 0, Demographic$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.ageRange = null;
        } else {
            this.ageRange = num;
        }
        if ((i & 2) == 0) {
            this.lengthOfResidence = null;
        } else {
            this.lengthOfResidence = num2;
        }
        if ((i & 4) == 0) {
            this.medianHomeValueUSD = null;
        } else {
            this.medianHomeValueUSD = num3;
        }
        if ((i & 8) == 0) {
            this.monthlyHousingPaymentUSD = null;
        } else {
            this.monthlyHousingPaymentUSD = num4;
        }
    }

    public static final void write$Self(Demographic demographic, d dVar, ti.f fVar) {
        p.g(demographic, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        if (dVar.h(fVar, 0) || demographic.ageRange != null) {
            dVar.G(fVar, 0, p0.a, demographic.ageRange);
        }
        if (dVar.h(fVar, 1) || demographic.lengthOfResidence != null) {
            dVar.G(fVar, 1, p0.a, demographic.lengthOfResidence);
        }
        if (dVar.h(fVar, 2) || demographic.medianHomeValueUSD != null) {
            dVar.G(fVar, 2, p0.a, demographic.medianHomeValueUSD);
        }
        if (dVar.h(fVar, 3) || demographic.monthlyHousingPaymentUSD != null) {
            dVar.G(fVar, 3, p0.a, demographic.monthlyHousingPaymentUSD);
        }
    }

    public final Demographic setAgeRange(int i) {
        this.ageRange = Integer.valueOf(AgeRange.Companion.fromAge$vungle_ads_release(i).getId());
        return this;
    }

    public final Demographic setLengthOfResidence(int i) {
        this.lengthOfResidence = Integer.valueOf(LengthOfResidence.Companion.fromYears$vungle_ads_release(i).getId());
        return this;
    }

    public final Demographic setMedianHomeValueUSD(int i) {
        this.medianHomeValueUSD = Integer.valueOf(MedianHomeValueUSD.Companion.fromPrice$vungle_ads_release(i).getId());
        return this;
    }

    public final Demographic setMonthlyHousingCosts(int i) {
        this.monthlyHousingPaymentUSD = Integer.valueOf(MonthlyHousingCosts.Companion.fromCost$vungle_ads_release(i).getId());
        return this;
    }
}
