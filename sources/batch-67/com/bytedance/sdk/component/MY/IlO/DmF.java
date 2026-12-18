package com.bytedance.sdk.component.MY.IlO;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class DmF {
    private String IlO;
    private String MY;

    public static DmF IlO(String str) {
        return new DmF(str);
    }

    public String IlO() {
        return this.IlO;
    }

    private DmF(String str) {
        this.IlO = str;
    }

    public Charset IlO(Charset charset) {
        try {
            String str = this.MY;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
