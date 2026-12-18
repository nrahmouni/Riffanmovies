package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class t1 {
    private final String a;
    private final List<NetworkSettings> b;
    private final tk c;

    /* JADX WARN: Multi-variable type inference failed */
    public t1(String str, List<? extends NetworkSettings> list, tk tkVar) {
        wh.p.g(list, "providerList");
        wh.p.g(tkVar, "publisherDataHolder");
        this.a = str;
        this.b = list;
        this.c = tkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ t1 a(t1 t1Var, String str, List list, tk tkVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = t1Var.a;
        }
        if ((i & 2) != 0) {
            list = t1Var.b;
        }
        if ((i & 4) != 0) {
            tkVar = t1Var.c;
        }
        return t1Var.a(str, list, tkVar);
    }

    public final t1 a(String str, List<? extends NetworkSettings> list, tk tkVar) {
        wh.p.g(list, "providerList");
        wh.p.g(tkVar, "publisherDataHolder");
        return new t1(str, list, tkVar);
    }

    public final String a() {
        return this.a;
    }

    public final List<NetworkSettings> b() {
        return this.b;
    }

    public final tk c() {
        return this.c;
    }

    public final List<NetworkSettings> d() {
        return this.b;
    }

    public final tk e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return wh.p.b(this.a, t1Var.a) && wh.p.b(this.b, t1Var.b) && wh.p.b(this.c, t1Var.c);
    }

    public final String f() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "AdUnitCommonData(userId=" + this.a + ", providerList=" + this.b + ", publisherDataHolder=" + this.c + ')';
    }
}
