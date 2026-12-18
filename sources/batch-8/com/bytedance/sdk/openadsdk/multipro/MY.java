package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MY {
    public static Boolean IlO;

    public static boolean EO() {
        Boolean bool = IlO;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!bWL.Cc()) {
            return false;
        }
        if (IlO == null) {
            IlO = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_info", "is_support_multi_process", false));
        }
        return IlO.booleanValue();
    }

    public static void IlO() {
        Boolean bool = Boolean.TRUE;
        IlO = bool;
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_info", "is_support_multi_process", bool);
    }

    public static void MY() {
        IlO = Boolean.FALSE;
        BinderPoolService.IlO = true;
    }
}
