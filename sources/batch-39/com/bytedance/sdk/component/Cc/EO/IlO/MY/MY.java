package com.bytedance.sdk.component.Cc.EO.IlO.MY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY implements cl {
    private com.bytedance.sdk.component.Cc.EO.IlO.EO<String, Bitmap> EO;
    private int IlO;
    private int MY;

    public boolean MY(String str) {
        return this.EO.IlO(str) != null;
    }

    public MY(int i, int i2) {
        this.MY = i;
        this.IlO = i2;
        this.EO = new com.bytedance.sdk.component.Cc.EO.IlO.EO<String, Bitmap>(i) { // from class: com.bytedance.sdk.component.Cc.EO.IlO.MY.MY.1
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public int MY(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return MY.IlO(bitmap);
            }
        };
    }

    public boolean IlO(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.EO.IlO(str, bitmap);
        return true;
    }

    public Bitmap IlO(String str) {
        return (Bitmap) this.EO.IlO(str);
    }

    public static int IlO(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
