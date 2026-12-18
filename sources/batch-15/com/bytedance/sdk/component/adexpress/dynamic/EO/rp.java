package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class rp implements Bc {
    private com.bytedance.sdk.component.adexpress.vCE.bWL IlO;

    public ViewGroup EO() {
        return this.IlO;
    }

    public void IlO() {
        this.IlO.IlO();
    }

    public void MY() {
        this.IlO.MY();
    }

    public rp(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        this.IlO = new com.bytedance.sdk.component.adexpress.vCE.bWL(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, 180.0f));
        layoutParams.gravity = 17;
        this.IlO.setLayoutParams(layoutParams);
        this.IlO.setGuideText(bc.fdM());
    }
}
