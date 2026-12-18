package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vCE.AXM;
import com.bytedance.sdk.component.adexpress.vCE.vAh;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class vCE extends cl<com.bytedance.sdk.component.adexpress.vCE.vCE> {
    public void tV() {
    }

    private void IlO(int i, int i2, int i3, JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        int iUvo;
        ((cl) this).IlO = new com.bytedance.sdk.component.adexpress.vCE.vCE(((cl) this).MY, i, i2, i3, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((cl) this).MY, 300.0f));
        layoutParams.gravity = 81;
        Context context = ((cl) this).MY;
        if (bc.uvo() > 0) {
            iUvo = bc.uvo();
        } else {
            iUvo = com.bytedance.sdk.component.adexpress.tV.MY() ? 0 : 120;
        }
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, iUvo);
        ((cl) this).IlO.setLayoutParams(layoutParams);
        ((cl) this).IlO.setClipChildren(false);
        ((cl) this).IlO.setSlideText(((cl) this).tV.fdM());
        vAh vah = ((cl) this).IlO;
        if (vah instanceof com.bytedance.sdk.component.adexpress.vCE.vCE) {
            ((com.bytedance.sdk.component.adexpress.vCE.vCE) vah).setShakeText(((cl) this).tV.Jz());
            final AXM shakeView = ((com.bytedance.sdk.component.adexpress.vCE.vCE) ((cl) this).IlO).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new com.bytedance.sdk.component.adexpress.vCE.xF.IlO() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EO.vCE.1
                });
                shakeView.setOnClickListener((View.OnClickListener) ((cl) this).EO.getDynamicClickListener());
            }
        }
    }

    public vCE(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc, int i, int i2, int i3, JSONObject jSONObject) {
        super(context, cc, bc);
        ((cl) this).MY = context;
        ((cl) this).tV = bc;
        ((cl) this).EO = cc;
        IlO(i, i2, i3, jSONObject, bc);
    }
}
