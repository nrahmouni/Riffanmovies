package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wq extends u1 {
    public static final a z = new a(null);
    private final e1 t;
    private final boolean u;
    private final t1 v;
    private final cr w;
    private final String x;
    private final String y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final wq a(e1 e1Var, hl hlVar, boolean z) {
            List listH;
            qs qsVarD;
            wh.p.g(e1Var, "adProperties");
            u1.a aVar = u1.r;
            r8 r8VarC = (hlVar == null || (qsVarD = hlVar.d()) == null) ? null : qsVarD.c();
            cr crVarF = r8VarC != null ? r8VarC.f() : null;
            if (crVarF == null) {
                throw new IllegalStateException("Error getting " + e1Var.a() + " configurations");
            }
            if (hlVar == null || (listH = hlVar.d(e1Var.e(), e1Var.c())) == null) {
                listH = jh.s.h();
            }
            String userIdForNetworks = IronSourceUtils.getUserIdForNetworks();
            ArrayList arrayList = new ArrayList(jh.t.r(listH, 10));
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                arrayList.add(((do) it.next()).f());
            }
            tk tkVarB = tk.b();
            wh.p.f(tkVarB, "getInstance()");
            return new wq(e1Var, z, new t1(userIdForNetworks, arrayList, tkVarB), crVarF);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public wq(e1 e1Var, boolean z2, t1 t1Var, cr crVar) {
        wh.p.g(e1Var, "adProperties");
        wh.p.g(t1Var, "adUnitCommonData");
        wh.p.g(crVar, "configs");
        String strF = t1Var.f();
        List listD = t1Var.d();
        tk tkVarE = t1Var.e();
        n5 n5VarK = crVar.k();
        wh.p.f(n5VarK, "configs.rewardedVideoAuctionSettings");
        super(e1Var, z2, strF, listD, tkVarE, n5VarK, crVar.g(), crVar.h(), crVar.j(), crVar.b(), crVar.c(), new m2(m2.a.a, crVar.k().j(), crVar.k().b(), -1L), crVar.l(), crVar.f(), crVar.o(), crVar.n(), false, 65536, null);
        this.t = e1Var;
        this.u = z2;
        this.v = t1Var;
        this.w = crVar;
        this.x = "RV";
        this.y = "MADU_RV";
    }

    public static /* synthetic */ wq a(wq wqVar, e1 e1Var, boolean z2, t1 t1Var, cr crVar, int i, Object obj) {
        if ((i & 1) != 0) {
            e1Var = wqVar.t;
        }
        if ((i & 2) != 0) {
            z2 = wqVar.u;
        }
        if ((i & 4) != 0) {
            t1Var = wqVar.v;
        }
        if ((i & 8) != 0) {
            crVar = wqVar.w;
        }
        return wqVar.a(e1Var, z2, t1Var, crVar);
    }

    public final t1 A() {
        return this.v;
    }

    public final cr B() {
        return this.w;
    }

    public final wq a(e1 e1Var, boolean z2, t1 t1Var, cr crVar) {
        wh.p.g(e1Var, "adProperties");
        wh.p.g(t1Var, "adUnitCommonData");
        wh.p.g(crVar, "configs");
        return new wq(e1Var, z2, t1Var, crVar);
    }

    public e1 b() {
        return this.t;
    }

    public JSONObject b(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "providerSettings");
        JSONObject rewardedVideoSettings = networkSettings.getRewardedVideoSettings();
        wh.p.f(rewardedVideoSettings, "providerSettings.rewardedVideoSettings");
        return rewardedVideoSettings;
    }

    public String c() {
        return this.x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wq)) {
            return false;
        }
        wq wqVar = (wq) obj;
        return wh.p.b(this.t, wqVar.t) && this.u == wqVar.u && wh.p.b(this.v, wqVar.v) && wh.p.b(this.w, wqVar.w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.t.hashCode() * 31;
        boolean z2 = this.u;
        ?? r1 = z2;
        if (z2) {
            r1 = 1;
        }
        return ((((iHashCode + r1) * 31) + this.v.hashCode()) * 31) + this.w.hashCode();
    }

    public String j() {
        return this.y;
    }

    public String toString() {
        return "RewardedAdUnitData(adProperties=" + this.t + ", isPublisherLoad=" + this.u + ", adUnitCommonData=" + this.v + ", configs=" + this.w + ')';
    }

    public boolean u() {
        return this.u;
    }

    public final e1 w() {
        return this.t;
    }

    public final boolean x() {
        return this.u;
    }

    public final t1 y() {
        return this.v;
    }

    public final cr z() {
        return this.w;
    }
}
