package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.BS;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class lEW extends com.bytedance.sdk.openadsdk.core.MY.IlO {
    public com.bytedance.sdk.openadsdk.core.model.NV IlO(float f, float f2, float f3, float f5, SparseArray<com.bytedance.sdk.openadsdk.core.MY.EO.IlO> sparseArray, long j, long j2, View view, View view2, String str, float f6, int i, float f7, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        float f8;
        float f9;
        float f10;
        float fMY;
        int i3;
        int i4;
        int i5;
        long j3;
        long j4;
        char c;
        int iMY;
        int iMY2;
        int[] iArrIlO = BS.IlO(view);
        int i6 = 0;
        if (iArrIlO == null || iArrIlO.length != 2) {
            f8 = f;
            f9 = f2;
            f10 = f3;
            fMY = f5;
            i3 = 0;
            i4 = 0;
        } else {
            i3 = iArrIlO[0];
            i4 = iArrIlO[1];
            if (((com.bytedance.sdk.openadsdk.core.MY.MY) this).xF == 0) {
                float fMY2 = (BS.MY(((com.bytedance.sdk.openadsdk.core.MY.MY) this).tV, f) + i3) - 0.5f;
                float fMY3 = (BS.MY(((com.bytedance.sdk.openadsdk.core.MY.MY) this).tV, f2) + i4) - 0.5f;
                float fMY4 = (BS.MY(((com.bytedance.sdk.openadsdk.core.MY.MY) this).tV, f3) + i3) - 0.5f;
                fMY = (BS.MY(((com.bytedance.sdk.openadsdk.core.MY.MY) this).tV, f5) + i4) - 0.5f;
                f10 = fMY4;
                f8 = fMY2;
                f9 = fMY3;
            } else {
                f8 = f;
                f9 = f2;
                f10 = f3;
                fMY = f5;
            }
        }
        int[] iArrIlO2 = new int[2];
        int[] iArrEO = new int[2];
        com.bytedance.sdk.openadsdk.core.model.bWL bwl = ((com.bytedance.sdk.openadsdk.core.MY.MY) this).Cc;
        if (bwl != null) {
            j3 = bwl.Cc;
            j4 = bwl.vCE;
            if (((com.bytedance.sdk.openadsdk.core.MY.MY) this).xF == 0) {
                iArrIlO2[0] = BS.MY(((com.bytedance.sdk.openadsdk.core.MY.MY) this).tV, bwl.Bc) + i3;
                iArrIlO2[1] = BS.MY(((com.bytedance.sdk.openadsdk.core.MY.MY) this).tV, ((com.bytedance.sdk.openadsdk.core.MY.MY) this).Cc.lEW) + i4;
                iMY = BS.MY(((com.bytedance.sdk.openadsdk.core.MY.MY) this).tV, ((com.bytedance.sdk.openadsdk.core.MY.MY) this).Cc.DmF);
                iMY2 = BS.MY(((com.bytedance.sdk.openadsdk.core.MY.MY) this).tV, ((com.bytedance.sdk.openadsdk.core.MY.MY) this).Cc.NV);
                c = 0;
                i5 = 1;
            } else {
                c = 0;
                iArrIlO2[0] = bwl.Bc;
                i5 = 1;
                iArrIlO2[1] = bwl.lEW;
                iMY = bwl.DmF;
                iMY2 = bwl.NV;
            }
            iArrEO[c] = iMY;
            iArrEO[i5] = iMY2;
            if (iMY == 0 && iMY2 == 0 && view2 != null) {
                iArrIlO2 = BS.IlO(view2);
                iArrEO = BS.EO(view2);
            }
            i6 = 0;
        } else {
            i5 = 1;
            j3 = j;
            j4 = j2;
        }
        ((com.bytedance.sdk.openadsdk.core.MY.MY) this).xF = i6;
        return new com.bytedance.sdk.openadsdk.core.model.NV.IlO().vCE(f8).Cc(f9).tV(f10).EO(fMY).MY(j3).IlO(j4).MY(iArrIlO).IlO(iArrIlO2).EO(BS.EO(view)).tV(iArrEO).tV(((com.bytedance.sdk.openadsdk.core.MY.EO) this).OOq).Cc(((com.bytedance.sdk.openadsdk.core.MY.EO) this).wPn).vCE(((com.bytedance.sdk.openadsdk.core.MY.EO) this).oc).MY(com.bytedance.sdk.openadsdk.core.DmF.MY().IlO() ? i5 : 2).IlO(sparseArray).IlO(str).IlO(f6).EO(i).MY(f7).IlO(i2).IlO(jSONObject).MY(jSONObject2).IlO();
    }

    public lEW(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.oeT oet, @NonNull String str, int i) {
        super(context, oet, str, i);
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.bWL bwl) {
        ((com.bytedance.sdk.openadsdk.core.MY.MY) this).Cc = bwl;
    }
}
