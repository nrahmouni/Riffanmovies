package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class o1 {
    private final HashMap<String, q2> a = new HashMap<>();

    public enum a {
        DidntAttemptToLoad,
        FailedToLoad,
        LoadedSuccessfully,
        FailedToShow,
        ShowedSuccessfully,
        NotPartOfWaterfall
    }

    public final q2 a(String str, List<? extends NetworkSettings> list, int i) {
        wh.p.g(str, "adUnitId");
        wh.p.g(list, "providers");
        q2 q2Var = this.a.get(str);
        if (q2Var != null) {
            return q2Var;
        }
        q2 q2Var2 = new q2(list, i);
        this.a.put(str, q2Var2);
        return q2Var2;
    }
}
