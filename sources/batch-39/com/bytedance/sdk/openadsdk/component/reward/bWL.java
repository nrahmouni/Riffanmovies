package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class bWL implements TTClientBidding {
    private final vCE IlO;

    public vCE IlO() {
        return this.IlO;
    }

    public void IlO(boolean z) {
        this.IlO.IlO(z);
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

    public bWL(Context context, com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        this.IlO = new vCE(context, ilO);
    }
}
