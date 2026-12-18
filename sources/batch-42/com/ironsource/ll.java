package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.unity3d.mediation.impression.LevelPlayImpressionData;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ll implements ImpressionDataListener {
    private final LevelPlayImpressionDataListener a;

    public ll(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        wh.p.g(levelPlayImpressionDataListener, "listener");
        this.a = levelPlayImpressionDataListener;
    }

    public final LevelPlayImpressionDataListener a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ll) {
            return wh.p.b(this.a, ((ll) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void onImpressionSuccess(ImpressionData impressionData) {
        wh.p.g(impressionData, "impressionData");
        if (impressionData.getAllData() != null) {
            JSONObject allData = impressionData.getAllData();
            wh.p.f(allData, "impressionData.allData");
            this.a.onImpressionSuccess(new LevelPlayImpressionData(allData));
        }
    }
}
