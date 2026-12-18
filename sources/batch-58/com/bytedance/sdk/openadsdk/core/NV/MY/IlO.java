package com.bytedance.sdk.openadsdk.core.NV.MY;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.pP;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IlO extends com.bytedance.adsdk.ugeno.DmF.vCE.MY {
    public IlO(Context context) {
        super(context);
    }

    public void Bc(String str) {
        super.Bc(str);
        if (TextUtils.isEmpty(str) || TextUtils.equals("null", str)) {
            return;
        }
        try {
            String str2 = String.format(pP.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY, "tt_comment_num"), Integer.valueOf(Integer.parseInt(str)));
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setText("(" + str2 + ")");
        } catch (Exception unused) {
        }
    }
}
