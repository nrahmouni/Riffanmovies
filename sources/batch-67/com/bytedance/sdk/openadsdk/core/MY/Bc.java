package com.bytedance.sdk.openadsdk.core.MY;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class Bc extends EO {
    private EO EO;
    private final String IlO;
    private final com.bytedance.sdk.openadsdk.core.EV.IlO MY;

    public Bc(String str, com.bytedance.sdk.openadsdk.core.EV.IlO ilO) {
        this(str, ilO, null);
    }

    public void IlO(EO eo) {
        this.EO = eo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.EO, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/MY/Bc;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
        return safedk_Bc_onTouch_eb3417506311eae07a33ab8aa553a0fd(view, motionEvent);
    }

    public Bc(String str, com.bytedance.sdk.openadsdk.core.EV.IlO ilO, EO eo) {
        this.IlO = str;
        this.MY = ilO;
        this.EO = eo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.EO
    public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        com.bytedance.sdk.openadsdk.core.EV.IlO ilO = this.MY;
        if (ilO != null) {
            ilO.Cc(this.IlO);
        }
        if (view != null) {
            if (view.getId() == zPa.EO) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == zPa.Bc) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.IlO);
            }
        }
        EO eo = this.EO;
        if (eo != null) {
            eo.pP = this.pP;
            eo.tl = this.tl;
            eo.OOq = this.OOq;
            int i = this.OOq;
            eo.wPn = i;
            eo.oc = i;
            eo.IlO(view, f, f2, f3, f4, sparseArray, z);
        }
    }

    public boolean safedk_Bc_onTouch_eb3417506311eae07a33ab8aa553a0fd(View p0, MotionEvent p1) {
        return super.onTouch(p0, p1);
    }
}
