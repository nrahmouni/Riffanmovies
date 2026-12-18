package com.bytedance.sdk.component.adexpress.dynamic.MY;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.tV.Bc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO {
    public static int IlO(Bc bc) {
        if (bc == null) {
            return 0;
        }
        String strDM = bc.DM();
        String strKBB = bc.kBB();
        if (TextUtils.isEmpty(strKBB) || TextUtils.isEmpty(strDM) || !strKBB.equals("creative")) {
            return 0;
        }
        if (strDM.equals("shake")) {
            return 2;
        }
        if (strDM.equals("twist")) {
            return 3;
        }
        if (strDM.equals("slide")) {
            return 1;
        }
        return 0;
    }
}
