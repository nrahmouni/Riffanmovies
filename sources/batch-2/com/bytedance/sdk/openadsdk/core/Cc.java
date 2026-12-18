package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Cc extends vCE {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Cc IlO;

    public /* bridge */ /* synthetic */ vCE.EO IlO() {
        return super.IlO();
    }

    public static Cc IlO(Context context) {
        if (IlO == null) {
            synchronized (Cc.class) {
                if (IlO == null) {
                    IlO = new Cc(context);
                }
            }
        }
        return IlO;
    }

    private Cc(Context context) {
        super(context);
    }
}
