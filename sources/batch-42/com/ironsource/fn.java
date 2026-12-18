package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class fn extends t0 {
    private final String s;
    private final List<NetworkSettings> t;
    private final vm u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fn(String str, List<? extends NetworkSettings> list, vm vmVar) {
        super(IronSource.AD_UNIT.NATIVE_AD, str, list, vmVar.d(), vmVar.b(), (int) (vmVar.c() / ((long) y0.a.b)), vmVar.a(), vmVar.f(), -1, new m2(m2.a.a, vmVar.d().j(), vmVar.d().b(), -1L), new g2(-1L), vmVar.h(), vmVar.i(), vmVar.k(), vmVar.j(), false, 32768, null);
        wh.p.g(vmVar, "configs");
        this.s = str;
        this.t = list;
        this.u = vmVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ fn a(fn fnVar, String str, List list, vm vmVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fnVar.s;
        }
        if ((i & 2) != 0) {
            list = fnVar.t;
        }
        if ((i & 4) != 0) {
            vmVar = fnVar.u;
        }
        return fnVar.a(str, list, vmVar);
    }

    public final fn a(String str, List<? extends NetworkSettings> list, vm vmVar) {
        wh.p.g(vmVar, "configs");
        return new fn(str, list, vmVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn)) {
            return false;
        }
        fn fnVar = (fn) obj;
        return wh.p.b(this.s, fnVar.s) && wh.p.b(this.t, fnVar.t) && wh.p.b(this.u, fnVar.u);
    }

    public int hashCode() {
        String str = this.s;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetworkSettings> list = this.t;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.u.hashCode();
    }

    public List<NetworkSettings> j() {
        return this.t;
    }

    public String o() {
        return this.s;
    }

    public final String s() {
        return this.s;
    }

    public final List<NetworkSettings> t() {
        return this.t;
    }

    public String toString() {
        return "NativeAdManagerData(userId=" + this.s + ", providerList=" + this.t + ", configs=" + this.u + ')';
    }

    public final vm u() {
        return this.u;
    }

    public final vm v() {
        return this.u;
    }
}
