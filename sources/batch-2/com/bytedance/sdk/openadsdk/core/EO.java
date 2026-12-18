package com.bytedance.sdk.openadsdk.core;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class EO {
    private static volatile EO IlO;

    public static EO IlO(Context context) {
        if (IlO == null) {
            synchronized (EO.class) {
                if (IlO == null) {
                    IlO = new EO();
                }
            }
        }
        return IlO;
    }

    public String MY(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("ttopenadsdk", str, str2);
    }

    public int MY(String str, int i) {
        return com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, i);
    }

    private EO() {
    }

    public Long MY(String str, long j) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, j));
    }

    public void IlO(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, str2);
    }

    public void IlO(String str, int i) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, Integer.valueOf(i));
    }

    public void IlO(String str, long j) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("ttopenadsdk", str, Long.valueOf(j));
    }
}
