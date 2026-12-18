package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class IlO implements Bc {
    private com.bytedance.sdk.component.adexpress.vCE.MY IlO;

    public ViewGroup EO() {
        return this.IlO;
    }

    public void IlO() {
        this.IlO.IlO();
    }

    public void MY() {
        this.IlO.MY();
    }

    public IlO(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        double dPFe = bc.pFe();
        dPFe = dPFe == 0.0d ? 1.0d : dPFe;
        double dHg = bc.Hg();
        double d = dHg != 0.0d ? dHg : 1.0d;
        int dynamicWidth = (int) (((double) cc.getDynamicWidth()) * 0.32d * dPFe);
        int dynamicWidth2 = (int) (((double) cc.getDynamicWidth()) * 0.32d * d);
        this.IlO = new com.bytedance.sdk.component.adexpress.vCE.MY(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, bc.HTA() - 7);
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, bc.Tx() - 3);
        this.IlO.setLayoutParams(layoutParams);
    }
}
