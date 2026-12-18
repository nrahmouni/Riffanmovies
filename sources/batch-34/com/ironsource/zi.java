package com.ironsource;

import com.inmobi.commons.core.configs.RootConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zi {
    private final String a;
    private final int b;
    private final String c;

    public zi() {
        this(null, 0, null, 7, null);
    }

    public zi(String str, int i, String str2) {
        wh.p.g(str, a9.q);
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public /* synthetic */ zi(String str, int i, String str2, int i2, wh.i iVar) {
        this((i2 & 1) != 0 ? RootConfig.DEFAULT_URL : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? RootConfig.DEFAULT_URL : str2);
    }

    public static /* synthetic */ zi a(zi ziVar, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = ziVar.a;
        }
        if ((i2 & 2) != 0) {
            i = ziVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = ziVar.c;
        }
        return ziVar.a(str, i, str2);
    }

    public final zi a(String str, int i, String str2) {
        wh.p.g(str, a9.q);
        return new zi(str, i, str2);
    }

    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi)) {
            return false;
        }
        zi ziVar = (zi) obj;
        return wh.p.b(this.a, ziVar.a) && this.b == ziVar.b && wh.p.b(this.c, ziVar.c);
    }

    public final int f() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "InstanceInformation(instanceId=" + this.a + ", instanceType=" + this.b + ", dynamicDemandSourceId=" + this.c + ')';
    }
}
