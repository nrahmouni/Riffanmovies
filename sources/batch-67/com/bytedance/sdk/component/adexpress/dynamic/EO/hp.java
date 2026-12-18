package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class hp implements Bc {
    private com.bytedance.sdk.component.adexpress.vCE.ea IlO;

    public void IlO() {
        this.IlO.IlO();
    }

    public void MY() {
        this.IlO.MY();
    }

    /* JADX INFO: renamed from: tV, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.vCE.ea EO() {
        return this.IlO;
    }

    public hp(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        this.IlO = new com.bytedance.sdk.component.adexpress.vCE.ea(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(cc.getDynamicHeight(), cc.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.IlO.setLayoutParams(layoutParams);
    }
}
