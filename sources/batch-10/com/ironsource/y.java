package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y implements ef {
    private final ei a;

    public y(ei eiVar) {
        wh.p.g(eiVar, "sessionDepthService");
        this.a = eiVar;
    }

    public void a(Map<String, Object> map) {
        wh.p.g(map, "output");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ctr", Integer.valueOf(this.a.a(LevelPlay.AdFormat.INTERSTITIAL)));
        map.put("interstitial", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("ctr", Integer.valueOf(this.a.a(LevelPlay.AdFormat.REWARDED)));
        map.put("rewardedVideo", linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("ctr", Integer.valueOf(this.a.a(LevelPlay.AdFormat.BANNER)));
        map.put("banner", linkedHashMap3);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("ctr", Integer.valueOf(this.a.a(LevelPlay.AdFormat.NATIVE_AD)));
        map.put("nativeAd", linkedHashMap4);
    }
}
