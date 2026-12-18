package com.ironsource;

import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class lq implements ig, ig.a {
    private final Map<String, LevelPlayReward> a = new LinkedHashMap();
    private final Map<String, LevelPlayReward> b = new LinkedHashMap();

    private final LevelPlayReward a(String str) {
        return this.b.get(str);
    }

    private final LevelPlayReward b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.a.get(str);
    }

    public LevelPlayReward a(String str, String str2) {
        wh.p.g(str2, "adUnitId");
        LevelPlayReward levelPlayRewardB = b(str);
        return levelPlayRewardB == null ? a(str2) : levelPlayRewardB;
    }

    public void a(String str, String str2, int i) {
        wh.p.g(str, "placement");
        wh.p.g(str2, "rewardName");
        this.a.put(str, new LevelPlayReward(str2, i));
    }

    public void b(String str, String str2, int i) {
        wh.p.g(str, "adUnitId");
        wh.p.g(str2, "rewardName");
        this.b.put(str, new LevelPlayReward(str2, i));
    }
}
