package com.bytedance.sdk.openadsdk.component.IlO;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.kBB.MY.Cc;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class IlO extends com.bytedance.sdk.openadsdk.core.MY.IlO {
    private final com.bytedance.sdk.openadsdk.component.lEW.IlO IlO;

    public IlO(@NonNull Context context, @NonNull oeT oet, @NonNull String str, int i, com.bytedance.sdk.openadsdk.component.lEW.IlO ilO) {
        super(context, oet, str, i);
        this.IlO = ilO;
    }

    public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        if (view.getTag() == "open_ad_click_button_tag") {
            IlO("click_bar");
        } else {
            IlO("click_material");
        }
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(this.IlO.EO()));
        IlO(map);
        super.IlO(view, f, f2, f3, f4, sparseArray, z);
        Cc.IlO(((com.bytedance.sdk.openadsdk.core.MY.MY) this).vCE, 9);
    }
}
