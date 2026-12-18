package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.IlO.cl;
import com.bytedance.sdk.openadsdk.component.reward.IlO.xF;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class vCE {
    private boolean Cc;
    private boolean EO;
    private final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO IlO;

    @Nullable
    private RFEndCardBackUpLayout MY;
    private xF tV;

    public void IlO() {
        if (this.EO) {
            return;
        }
        this.EO = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.IlO.zLG.findViewById(zPa.uI);
        this.MY = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.IlO);
        }
        if (this.IlO.MY.xJ()) {
            this.tV = new xF(this.IlO);
        }
    }

    public void MY() {
        this.Cc = true;
        BS.IlO(this.MY, 0);
    }

    public boolean Cc() {
        xF xFVar = this.tV;
        if (xFVar != null) {
            return xFVar.EO();
        }
        return false;
    }

    public void EO() {
        xF xFVar = this.tV;
        if (xFVar != null) {
            xFVar.IlO();
        }
    }

    public void tV() {
        xF xFVar = this.tV;
        if (xFVar != null) {
            xFVar.MY();
        }
    }

    public boolean vCE() {
        return this.Cc;
    }

    public vCE(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        this.IlO = ilO;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.Cc cc2) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.MY;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        BS.IlO(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.vCE.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/vCE$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_vCE$1_onClick_94a5739a3ef3487be2fc811194fb6b8e(view);
            }

            public void safedk_vCE$1_onClick_94a5739a3ef3487be2fc811194fb6b8e(View p0) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        xF xFVar = this.tV;
        if (xFVar != null) {
            xFVar.IlO(cc2);
        }
    }

    public boolean IlO(cl clVar) {
        this.Cc = true;
        xF xFVar = this.tV;
        if (xFVar == null || !xFVar.IlO(clVar)) {
            return false;
        }
        BS.IlO(this.MY, 0);
        return true;
    }

    public void IlO(int i) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.MY;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i);
    }
}
