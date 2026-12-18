package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vCE.vAh;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Cc extends cl<com.bytedance.sdk.component.adexpress.vCE.Bc> {
    private void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        ((cl) this).IlO = new com.bytedance.sdk.component.adexpress.vCE.lEW(((cl) this).MY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        ((cl) this).IlO.setLayoutParams(layoutParams);
        vAh vah = ((cl) this).IlO;
        if (vah instanceof com.bytedance.sdk.component.adexpress.vCE.lEW) {
            ((com.bytedance.sdk.component.adexpress.vCE.lEW) vah).setButtonText(((cl) this).tV.fdM());
        }
    }

    public void tV() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.Bc
    public void MY() {
        ((cl) this).IlO.MY();
    }

    public Cc(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        super(context, cc, bc);
        IlO(bc);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.Bc
    public void IlO() {
        ((cl) this).IlO.IlO();
    }
}
