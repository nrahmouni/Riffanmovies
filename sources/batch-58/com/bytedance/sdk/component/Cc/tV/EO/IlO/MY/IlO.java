package com.bytedance.sdk.component.Cc.tV.EO.IlO.MY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IlO implements cl {
    private int EO;
    private long IlO = 4194304L;
    private int MY;
    private com.bytedance.sdk.component.Cc.tV.EO.IlO.EO<String, Bitmap> tV;

    public boolean MY(String str) {
        try {
            if (this.tV.IlO(str) != null) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
        }
    }

    public IlO(int i, int i2) {
        this.MY = i2;
        this.EO = i;
        this.tV = new com.bytedance.sdk.component.Cc.tV.EO.IlO.EO<>(i2);
    }

    public boolean IlO(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            try {
                int iIlO = IlO(bitmap);
                if (iIlO <= this.IlO && iIlO != 0) {
                    this.tV.IlO(str, bitmap);
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public Bitmap IlO(String str) {
        try {
            return (Bitmap) this.tV.IlO(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int IlO(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
