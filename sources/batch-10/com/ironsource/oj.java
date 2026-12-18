package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oj extends u1 {
    public static final a z = new a(null);
    private final e1 t;
    private final boolean u;
    private final t1 v;
    private final qj w;
    private final String x;
    private final String y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final oj a(e1 e1Var, hl hlVar, boolean z) {
            List listH;
            qs qsVarD;
            wh.p.g(e1Var, "adProperties");
            u1.a aVar = u1.r;
            r8 r8VarC = (hlVar == null || (qsVarD = hlVar.d()) == null) ? null : qsVarD.c();
            qj qjVarD = r8VarC != null ? r8VarC.d() : null;
            if (qjVarD == null) {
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
            return new oj(e1Var, z, new t1(userIdForNetworks, arrayList, tkVarB), qjVarD);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public oj(e1 e1Var, boolean z2, t1 t1Var, qj qjVar) {
        wh.p.g(e1Var, "adProperties");
        wh.p.g(t1Var, "adUnitCommonData");
        wh.p.g(qjVar, "configs");
        String strF = t1Var.f();
        List listD = t1Var.d();
        tk tkVarE = t1Var.e();
        n5 n5VarG = qjVar.g();
        wh.p.f(n5VarG, "configs.interstitialAuctionSettings");
        super(e1Var, z2, strF, listD, tkVarE, n5VarG, qjVar.c(), qjVar.d(), qjVar.f(), qjVar.b(), -1, new m2(m2.a.a, qjVar.g().j(), qjVar.g().b(), -1L), qjVar.h(), qjVar.k(), qjVar.m(), qjVar.l(), false, 65536, null);
        this.t = e1Var;
        this.u = z2;
        this.v = t1Var;
        this.w = qjVar;
        this.x = "IS";
        this.y = "MADU_IS";
    }

    public static /* synthetic */ oj a(oj ojVar, e1 e1Var, boolean z2, t1 t1Var, qj qjVar, int i, Object obj) {
        if ((i & 1) != 0) {
            e1Var = ojVar.t;
        }
        if ((i & 2) != 0) {
            z2 = ojVar.u;
        }
        if ((i & 4) != 0) {
            t1Var = ojVar.v;
        }
        if ((i & 8) != 0) {
            qjVar = ojVar.w;
        }
        return ojVar.a(e1Var, z2, t1Var, qjVar);
    }

    public final t1 A() {
        return this.v;
    }

    public final qj B() {
        return this.w;
    }

    public final oj a(e1 e1Var, boolean z2, t1 t1Var, qj qjVar) {
        wh.p.g(e1Var, "adProperties");
        wh.p.g(t1Var, "adUnitCommonData");
        wh.p.g(qjVar, "configs");
        return new oj(e1Var, z2, t1Var, qjVar);
    }

    public e1 b() {
        return this.t;
    }

    public JSONObject b(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "providerSettings");
        JSONObject interstitialSettings = networkSettings.getInterstitialSettings();
        wh.p.f(interstitialSettings, "providerSettings.interstitialSettings");
        return interstitialSettings;
    }

    public String c() {
        return this.x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oj)) {
            return false;
        }
        oj ojVar = (oj) obj;
        return wh.p.b(this.t, ojVar.t) && this.u == ojVar.u && wh.p.b(this.v, ojVar.v) && wh.p.b(this.w, ojVar.w);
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
        return "InterstitialAdUnitData(adProperties=" + this.t + ", isPublisherLoad=" + this.u + ", adUnitCommonData=" + this.v + ", configs=" + this.w + ')';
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

    public final qj z() {
        return this.w;
    }
}
