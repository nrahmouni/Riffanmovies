package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r1 {
    private final n1 a;
    private final LevelPlayAdInfo b;

    public r1(n1 n1Var, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(n1Var, com.ironsource.mediationsdk.d.w);
        this.a = n1Var;
        this.b = levelPlayAdInfo;
    }

    public /* synthetic */ r1(n1 n1Var, LevelPlayAdInfo levelPlayAdInfo, int i, wh.i iVar) {
        this(n1Var, (i & 2) != 0 ? null : levelPlayAdInfo);
    }

    public static /* synthetic */ r1 a(r1 r1Var, n1 n1Var, LevelPlayAdInfo levelPlayAdInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            n1Var = r1Var.a;
        }
        if ((i & 2) != 0) {
            levelPlayAdInfo = r1Var.b;
        }
        return r1Var.a(n1Var, levelPlayAdInfo);
    }

    public final n1 a() {
        return this.a;
    }

    public final r1 a(n1 n1Var, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(n1Var, com.ironsource.mediationsdk.d.w);
        return new r1(n1Var, levelPlayAdInfo);
    }

    public final LevelPlayAdInfo b() {
        return this.b;
    }

    public final LevelPlayAdInfo c() {
        return this.b;
    }

    public final n1 d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return wh.p.b(this.a, r1Var.a) && wh.p.b(this.b, r1Var.b);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        LevelPlayAdInfo levelPlayAdInfo = this.b;
        return iHashCode + (levelPlayAdInfo == null ? 0 : levelPlayAdInfo.hashCode());
    }

    public String toString() {
        return "AdUnitCallback(adUnit=" + this.a + ", adInfo=" + this.b + ')';
    }
}
