package com.bytedance.sdk.openadsdk.ea.EO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class tV implements MY {
    private static volatile tV IlO;

    public void IlO(com.bytedance.sdk.openadsdk.ea.MY my) {
    }

    public void IlO(com.bytedance.sdk.openadsdk.ea.MY my, boolean z) {
    }

    public static tV IlO() {
        if (IlO == null) {
            synchronized (tV.class) {
                if (IlO == null) {
                    IlO = new tV();
                }
            }
        }
        return IlO;
    }

    private tV() {
    }
}
