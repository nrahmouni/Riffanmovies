package com.ironsource;

import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class hl extends or {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl(or orVar) {
        super(orVar);
        wh.p.g(orVar, "sdkConfig");
    }

    private final rd.c a(LevelPlay.AdFormat adFormat, String str) {
        s.d dVarB;
        aq aqVarG;
        Map mapA;
        s.d dVar;
        aq aqVarG2;
        boolean z = adFormat == LevelPlay.AdFormat.REWARDED;
        s sVar = (s) g().a().a().get(adFormat);
        rd.c cVarA = null;
        rd.c cVarA2 = (sVar == null || (mapA = sVar.a()) == null || (dVar = (s.d) mapA.get(str)) == null || (aqVarG2 = dVar.g()) == null) ? null : aqVarG2.a();
        if (sVar != null && (dVarB = sVar.b()) != null && (aqVarG = dVarB.g()) != null) {
            cVarA = aqVarG.a();
        }
        if (cVarA2 == null) {
            cVarA2 = cVarA;
        }
        if (cVarA2 != null) {
            return cVarA2;
        }
        return z ? rd.c.c : rd.c.b;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058 */
    public final h7.b a(String str) {
        Boolean boolE;
        boolean zBooleanValue;
        wh.p.g(str, "adUnitId");
        s6 s6VarC = g().a().c();
        s6.b bVarB = (s6.b) s6VarC.a().get(str);
        if (bVarB == null) {
            bVarB = s6VarC.b();
        }
        int iB = bVarB.b();
        s6.b bVarB2 = (s6.b) s6VarC.a().get(str);
        if (bVarB2 == null) {
            bVarB2 = s6VarC.b();
        }
        boolean zD = bVarB2.d();
        s6.b bVar = (s6.b) s6VarC.a().get(str);
        if ((bVar == null || (boolE = bVar.e()) == null) && (boolE = s6VarC.b().e()) == null) {
            p pVar = (p) g().a().b().a().a().get(LevelPlay.AdFormat.BANNER);
            boolE = pVar != null ? pVar.a() : null;
            if (boolE != null) {
                zBooleanValue = boolE.booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = boolE.booleanValue();
        }
        return new h7.b(zBooleanValue ? h7.c.TIMED_SHOW : h7.c.TIMED_LOAD, ((long) iB) * 1000, zD);
    }

    public final s1 a(zl zlVar) {
        wh.p.g(zlVar, "tools");
        return new s1(zlVar, g().a().a());
    }

    public final List<String> a(LevelPlay.AdFormat adFormat) {
        Map<String, dq.b> mapA;
        Set<String> setKeySet;
        List<String> listB0;
        wh.p.g(adFormat, "adFormat");
        dq.a aVar = g().d().a().get(adFormat);
        return (aVar == null || (mapA = aVar.a()) == null || (setKeySet = mapA.keySet()) == null || (listB0 = jh.b0.B0(setKeySet)) == null) ? jh.s.h() : listB0;
    }

    public final boolean a(String str, LevelPlay.AdFormat adFormat) {
        Map<String, dq.b> mapA;
        wh.p.g(str, "adUnitId");
        wh.p.g(adFormat, "adFormat");
        dq.a aVar = g().d().a().get(adFormat);
        return (aVar == null || (mapA = aVar.a()) == null || !mapA.containsKey(str)) ? false : true;
    }

    public final long b(LevelPlay.AdFormat adFormat) {
        s.d dVarB;
        Long lD;
        wh.p.g(adFormat, "adFormat");
        s sVar = (s) g().a().a().get(adFormat);
        long jLongValue = (sVar == null || (dVarB = sVar.b()) == null || (lD = dVarB.d()) == null) ? 60L : lD.longValue();
        return jLongValue > 0 ? TimeUnit.MINUTES.toMillis(jLongValue) : jLongValue;
    }

    public final rd.a b(LevelPlay.AdFormat adFormat, String str) {
        wh.p.g(adFormat, "adFormat");
        wh.p.g(str, "adUnitId");
        return new rd.a(a(adFormat, str));
    }

    public final rp b(zl zlVar) {
        wh.p.g(zlVar, "tools");
        return new rp(zlVar, g().a().a());
    }

    public final Placement c(LevelPlay.AdFormat adFormat, String str) {
        Placement placementA;
        InterstitialPlacement interstitialPlacementA;
        String str2;
        wh.p.g(adFormat, "adFormat");
        int i = a.a[adFormat.ordinal()];
        if (i == 1) {
            cr crVarF = d().c().f();
            if (crVarF == null || (placementA = crVarF.a(str)) == null) {
                return null;
            }
            wh.p.f(placementA, "getRewardedVideoPlacement(placementName)");
            return new Placement(placementA.getPlacementId(), placementA.getPlacementName(), placementA.isDefault(), placementA.getRewardName(), placementA.getRewardAmount(), placementA.getPlacementAvailabilitySettings());
        }
        if (i == 2) {
            qj qjVarD = d().c().d();
            if (qjVarD == null || (interstitialPlacementA = qjVarD.a(str)) == null) {
                return null;
            }
            wh.p.f(interstitialPlacementA, "getInterstitialPlacement(placementName)");
            return new Placement(interstitialPlacementA);
        }
        if (i == 3) {
            t6 t6VarC = d().c().c();
            if (t6VarC == null) {
                throw new IllegalStateException("Error getting " + adFormat + " configurations");
            }
            g7 g7VarA = t6VarC.a(str);
            if (g7VarA == null) {
                g7VarA = t6VarC.i();
                str2 = "config.defaultBannerPlacement";
            } else {
                str2 = "config.getBannerPlacemen…ig.defaultBannerPlacement";
            }
            wh.p.f(g7VarA, str2);
            return new Placement(g7VarA);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        vm vmVarE = d().c().e();
        if (vmVarE != null && str != null) {
            gn gnVarA = vmVarE.a(str);
            if (gnVarA == null) {
                gnVarA = vmVarE.e();
            }
            if (gnVarA != null) {
                return new Placement(gnVarA);
            }
        }
        throw new IllegalStateException("Error getting " + adFormat + " configurations");
    }

    public final mq c(zl zlVar) {
        wh.p.g(zlVar, "tools");
        s sVar = (s) g().a().a().get(LevelPlay.AdFormat.REWARDED);
        return new mq(zlVar, sVar != null ? sVar.a() : null, sVar != null ? sVar.c() : null);
    }

    public final List<do> c(LevelPlay.AdFormat adFormat) {
        Map<String, dq.b> mapA;
        Set<String> setKeySet;
        List<do> listN;
        wh.p.g(adFormat, "adFormat");
        dq.a aVar = g().d().a().get(adFormat);
        if (aVar != null && (mapA = aVar.a()) != null && (setKeySet = mapA.keySet()) != null) {
            ArrayList arrayList = new ArrayList(jh.t.r(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(d(adFormat, (String) it.next()));
            }
            List listT = jh.t.t(arrayList);
            if (listT != null && (listN = jh.b0.N(listT)) != null) {
                return listN;
            }
        }
        return jh.s.h();
    }

    public final List<do> d(LevelPlay.AdFormat adFormat, String str) {
        Map<String, dq.b> mapA;
        dq.b bVar;
        List<String> listA;
        wh.p.g(adFormat, "adFormat");
        wh.p.g(str, "adUnitId");
        dq.a aVar = g().d().a().get(adFormat);
        if (aVar == null || (mapA = aVar.a()) == null || (bVar = mapA.get(str)) == null || (listA = bVar.a()) == null) {
            return jh.s.h();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            do doVar = (do) g().e().a().get((String) it.next());
            if (doVar != null) {
                arrayList.add(doVar);
            }
        }
        return arrayList;
    }

    public final List<LevelPlayAdSize> h() {
        List listA = g().a().c().b().a();
        ArrayList arrayList = new ArrayList(jh.t.r(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(LevelPlayAdSize.Companion.createAdSize$mediationsdk_release((String) it.next()));
        }
        return arrayList;
    }

    public final float i() {
        return g().a().c().b().c();
    }

    public final boolean j() {
        com.ironsource.mediationsdk.adquality.a aVarA = d().c().a();
        return aVarA != null && aVarA.b();
    }

    public final boolean k() {
        return g().a().b().d();
    }
}
