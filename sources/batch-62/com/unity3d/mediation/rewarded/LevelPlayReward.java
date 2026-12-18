package com.unity3d.mediation.rewarded;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class LevelPlayReward {
    private final String a;
    private final int b;

    public LevelPlayReward(String str, int i2) {
        p.g(str, "name");
        this.a = str;
        this.b = i2;
    }

    public static /* synthetic */ LevelPlayReward copy$default(LevelPlayReward levelPlayReward, String str, int i2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = levelPlayReward.a;
        }
        if ((i4 & 2) != 0) {
            i2 = levelPlayReward.b;
        }
        return levelPlayReward.copy(str, i2);
    }

    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final LevelPlayReward copy(String str, int i2) {
        p.g(str, "name");
        return new LevelPlayReward(str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelPlayReward)) {
            return false;
        }
        LevelPlayReward levelPlayReward = (LevelPlayReward) obj;
        return p.b(this.a, levelPlayReward.a) && this.b == levelPlayReward.b;
    }

    public final int getAmount() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
    }

    public String toString() {
        return "LevelPlayReward(name=" + this.a + ", amount=" + this.b + ')';
    }
}
