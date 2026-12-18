package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.cl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class tV {
    public static String IlO = "com.bytedance.openadsdk";
    public static String MY = "content://" + IlO + ".TTMultiProvider";

    static {
        IlO();
    }

    public static void IlO() {
        if (cl.IlO() != null) {
            IlO = cl.IlO().getPackageName();
            MY = "content://" + IlO + ".TTMultiProvider";
        }
    }
}
