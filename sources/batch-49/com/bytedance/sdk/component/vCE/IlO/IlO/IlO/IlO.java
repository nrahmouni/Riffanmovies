package com.bytedance.sdk.component.vCE.IlO.IlO.IlO;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO extends MY {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile IlO IlO;

    public /* bridge */ /* synthetic */ MY.MY IlO() {
        return super.IlO();
    }

    public static IlO IlO(Context context) {
        if (IlO == null) {
            synchronized (IlO.class) {
                if (IlO == null) {
                    IlO = new IlO(context);
                }
            }
        }
        return IlO;
    }

    private IlO(Context context) {
        super(context);
    }
}
