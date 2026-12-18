package com.bytedance.adsdk.MY.tV;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum EO {
    JSON(".json"),
    ZIP(".zip");

    public final String EO;

    public String IlO() {
        return ".temp" + this.EO;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.EO;
    }

    EO(String str) {
        this.EO = str;
    }
}
