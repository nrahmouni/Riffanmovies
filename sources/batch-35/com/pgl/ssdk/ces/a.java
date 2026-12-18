package com.pgl.ssdk.ces;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a {
    public static native Object meta(int i, Context context, Object obj);

    public static Object njss(int i, Object obj) {
        try {
            b bVarH = b.h();
            if (bVarH != null) {
                return bVarH.a(i, obj);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
