package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class kn extends u1 {
    public static final a y = new a(null);
    private final e1 t;
    private final t1 u;
    private final vm v;
    private final String w;
    private final String x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final kn a(e1 e1Var, hl hlVar) {
            List listH;
            qs qsVarD;
            wh.p.g(e1Var, "adProperties");
            u1.a aVar = u1.r;
            r8 r8VarC = (hlVar == null || (qsVarD = hlVar.d()) == null) ? null : qsVarD.c();
            vm vmVarE = r8VarC != null ? r8VarC.e() : null;
            if (vmVarE == null) {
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
            return new kn(e1Var, new t1(userIdForNetworks, arrayList, tkVarB), vmVarE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn(e1 e1Var, t1 t1Var, vm vmVar) {
        super(e1Var, true, t1Var.f(), t1Var.d(), t1Var.e(), vmVar.d(), vmVar.b(), (int) (vmVar.c() / ((long) y0.a.b)), vmVar.a(), vmVar.f(), -1, new m2(m2.a.a, vmVar.d().j(), vmVar.d().b(), -1L), vmVar.h(), vmVar.i(), vmVar.k(), vmVar.j(), false, 65536, null);
        wh.p.g(e1Var, "adProperties");
        wh.p.g(t1Var, "adUnitCommonData");
        wh.p.g(vmVar, "configs");
        this.t = e1Var;
        this.u = t1Var;
        this.v = vmVar;
        this.w = "NA";
        this.x = il.e;
    }

    public static /* synthetic */ kn a(kn knVar, e1 e1Var, t1 t1Var, vm vmVar, int i, Object obj) {
        if ((i & 1) != 0) {
            e1Var = knVar.t;
        }
        if ((i & 2) != 0) {
            t1Var = knVar.u;
        }
        if ((i & 4) != 0) {
            vmVar = knVar.v;
        }
        return knVar.a(e1Var, t1Var, vmVar);
    }

    public final vm A() {
        return this.v;
    }

    public final kn a(e1 e1Var, t1 t1Var, vm vmVar) {
        wh.p.g(e1Var, "adProperties");
        wh.p.g(t1Var, "adUnitCommonData");
        wh.p.g(vmVar, "configs");
        return new kn(e1Var, t1Var, vmVar);
    }

    @Override // com.ironsource.u1
    public e1 b() {
        return this.t;
    }

    @Override // com.ironsource.u1
    public JSONObject b(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "providerSettings");
        JSONObject nativeAdSettings = networkSettings.getNativeAdSettings();
        wh.p.f(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }

    @Override // com.ironsource.u1
    public String c() {
        return this.w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn)) {
            return false;
        }
        kn knVar = (kn) obj;
        return wh.p.b(this.t, knVar.t) && wh.p.b(this.u, knVar.u) && wh.p.b(this.v, knVar.v);
    }

    public int hashCode() {
        return (((this.t.hashCode() * 31) + this.u.hashCode()) * 31) + this.v.hashCode();
    }

    @Override // com.ironsource.u1
    public String j() {
        return this.x;
    }

    public String toString() {
        return "NativeAdUnitData(adProperties=" + this.t + ", adUnitCommonData=" + this.u + ", configs=" + this.v + ')';
    }

    public final e1 w() {
        return this.t;
    }

    public final t1 x() {
        return this.u;
    }

    public final vm y() {
        return this.v;
    }

    public final t1 z() {
        return this.u;
    }
}
