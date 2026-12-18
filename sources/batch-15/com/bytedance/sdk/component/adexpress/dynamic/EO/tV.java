package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vCE.vAh;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class tV extends cl<com.bytedance.sdk.component.adexpress.vCE.Bc> {
    private void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        ((cl) this).IlO = new com.bytedance.sdk.component.adexpress.vCE.Bc(((cl) this).MY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((cl) this).MY, bc.uvo());
        ((cl) this).IlO.setLayoutParams(layoutParams);
        ((cl) this).IlO.setSlideText(((cl) this).tV.fdM());
        vAh vah = ((cl) this).IlO;
        if (vah instanceof com.bytedance.sdk.component.adexpress.vCE.Bc) {
            ((com.bytedance.sdk.component.adexpress.vCE.Bc) vah).setButtonText(((cl) this).tV.NV());
        }
    }

    public void tV() {
    }

    public void MY() {
        ((cl) this).IlO.MY();
    }

    public tV(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        super(context, cc, bc);
        IlO(bc);
    }

    public void IlO() {
        ((cl) this).IlO.IlO();
    }
}
