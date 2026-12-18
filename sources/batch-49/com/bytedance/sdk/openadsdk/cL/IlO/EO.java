package com.bytedance.sdk.openadsdk.cL.IlO;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.utils.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO {
    private Bitmap Cc;
    private byte[] EO;
    public int IlO;
    private Drawable MY;
    private Bitmap tV;

    public EO(Drawable drawable, int i) {
        this.EO = null;
        this.tV = null;
        this.Cc = null;
        this.MY = drawable;
        this.IlO = i;
    }

    public boolean Cc() {
        if (this.tV != null || this.MY != null) {
            return true;
        }
        byte[] bArr = this.EO;
        return bArr != null && bArr.length > 0;
    }

    public byte[] EO() {
        try {
            if (this.EO == null) {
                this.EO = com.bytedance.sdk.component.utils.tV.IlO(this.tV);
            }
        } catch (OutOfMemoryError e) {
            oeT.EO("GifRequestResult", e.getMessage());
        }
        return this.EO;
    }

    public Bitmap IlO() {
        return this.tV;
    }

    public Bitmap MY() {
        return this.Cc;
    }

    public Drawable tV() {
        return this.MY;
    }

    public EO(byte[] bArr, int i) {
        this.MY = null;
        this.tV = null;
        this.Cc = null;
        this.EO = bArr;
        this.IlO = i;
    }

    public EO(Bitmap bitmap, Bitmap bitmap2, int i) {
        this.MY = null;
        this.EO = null;
        this.Cc = bitmap2;
        this.tV = bitmap;
        this.IlO = i;
    }
}
