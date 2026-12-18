package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zPa;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DmF extends NV {
    public boolean IlO() {
        return false;
    }

    public DmF(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        super(ilO);
    }

    public void IlO(int i, int i2) {
        super.IlO(i, i2);
        if (oeT.Cc(((NV) this).tV) && ((NV) this).tV.DM() == 3 && ((NV) this).tV.zLG() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) ((NV) this).EO.zLG.findViewById(zPa.NV);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (((NV) this).tV.BES() == 1) {
                    int iMY = BS.MY(cl.IlO(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = iMY;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
