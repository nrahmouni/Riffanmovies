package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
class ea implements TTClientBidding {
    private final lEW IlO;

    public lEW IlO() {
        return this.IlO;
    }

    public void MY() {
        this.IlO.IlO();
    }

    public void loss(Double d, String str, String str2) {
        this.IlO.loss(d, str, str2);
    }

    public void win(Double d) {
        this.IlO.win(d);
    }

    public ea(Context context, com.bytedance.sdk.openadsdk.core.model.IlO ilO, AdSlot adSlot) {
        this.IlO = new lEW(context, ilO, adSlot);
    }
}
