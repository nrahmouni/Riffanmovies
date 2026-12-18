package com.bytedance.sdk.component.Cc.tV.EO.IlO.MY;

import com.bytedance.sdk.component.Cc.es;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MY implements es {
    private int EO;
    private long IlO = 1048576L;
    private int MY;
    private com.bytedance.sdk.component.Cc.tV.EO.IlO.EO<String, byte[]> tV;

    public boolean MY(String str) {
        try {
            if (this.tV.IlO(str) != null) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
        }
    }

    public MY(int i, int i2) {
        this.EO = i;
        this.MY = i2;
        this.tV = new com.bytedance.sdk.component.Cc.tV.EO.IlO.EO<>(i2);
    }

    public boolean IlO(String str, byte[] bArr) {
        if (str != null && bArr != null) {
            try {
                if (bArr.length > this.IlO) {
                    return false;
                }
                this.tV.IlO(str, bArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public byte[] IlO(String str) {
        try {
            return (byte[]) this.tV.IlO(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
