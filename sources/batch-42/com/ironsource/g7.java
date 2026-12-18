package com.ironsource;

import com.ironsource.mediationsdk.model.BasePlacement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g7 extends BasePlacement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(int i, String str, boolean z, pp ppVar) {
        super(i, str, z, ppVar);
        wh.p.g(str, wp.d);
    }

    public String toString() {
        return super.toString() + ", placementId: " + getPlacementId();
    }
}
