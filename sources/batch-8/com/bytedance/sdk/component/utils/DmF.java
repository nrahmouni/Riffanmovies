package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DmF {
    private static volatile Handler IlO;

    public static Handler MY() {
        if (IlO == null) {
            synchronized (DmF.class) {
                if (IlO == null) {
                    IlO = new Handler(Looper.getMainLooper());
                }
            }
        }
        return IlO;
    }

    public static Handler IlO() {
        return com.bytedance.sdk.component.lEW.IlO.IlO.IlO().MY();
    }
}
