package com.bytedance.adsdk.MY.EO;

import com.bytedance.adsdk.MY.bWL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Cc {
    private static final Cc IlO = new Cc();
    private final bWL<String, com.bytedance.adsdk.MY.Bc> MY = new bWL<>(20);

    public static Cc IlO() {
        return IlO;
    }

    public com.bytedance.adsdk.MY.Bc IlO(String str) {
        if (str == null) {
            return null;
        }
        return (com.bytedance.adsdk.MY.Bc) this.MY.IlO(str);
    }

    public void IlO(String str, com.bytedance.adsdk.MY.Bc bc2) {
        if (str == null) {
            return;
        }
        this.MY.IlO(str, bc2);
    }
}
