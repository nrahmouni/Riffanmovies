package com.bytedance.sdk.openadsdk.kBB.MY;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.dY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class vCE {
    public static boolean IlO(View view, int i) {
        return IlO(view, false, i);
    }

    public static boolean IlO(View view, boolean z, int i) {
        if (view == null) {
            return false;
        }
        return dY.IlO(view, z ? 30 : 50, i, false);
    }
}
