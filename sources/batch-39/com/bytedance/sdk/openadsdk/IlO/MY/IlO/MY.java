package com.bytedance.sdk.openadsdk.IlO.MY.IlO;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IlO.MY.lEW;
import com.bytedance.sdk.openadsdk.core.lEW.es;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY extends EO {
    @Override // com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO
    public void IlO() {
        es esVar = new es(this.lEW, ((lEW) this).MY, this.DmF, this.EV, false);
        this.NV = esVar;
        ((lEW) this).IlO.IlO(esVar.getVideoController());
        EO();
    }

    public com.bytedance.sdk.openadsdk.multipro.MY.IlO MY() {
        xF xFVar = this.NV;
        if (xFVar != null) {
            return ((es) xFVar).getVideoModel();
        }
        return null;
    }

    public MY(@NonNull Context context, oeT oet, AdSlot adSlot) {
        super(context, oet, adSlot);
    }
}
