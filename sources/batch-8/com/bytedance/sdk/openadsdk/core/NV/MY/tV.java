package com.bytedance.sdk.openadsdk.core.NV.MY;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class tV extends com.bytedance.adsdk.ugeno.MY.EO<FrameLayout> {
    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public FrameLayout IlO() {
        FrameLayout frameLayout = new FrameLayout(((com.bytedance.adsdk.ugeno.MY.EO) this).MY);
        com.bytedance.sdk.openadsdk.core.model.MY my = new com.bytedance.sdk.openadsdk.core.model.MY();
        my.IlO(true);
        PAGLogoView pAGLogoView = new PAGLogoView(((com.bytedance.adsdk.ugeno.MY.EO) this).MY);
        pAGLogoView.initData(my);
        frameLayout.addView(pAGLogoView);
        return frameLayout;
    }

    public tV(Context context) {
        super(context);
    }

    public void MY() {
        super.MY();
    }
}
