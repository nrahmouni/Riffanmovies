package vc;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapLuminanceSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a extends w5.d {
    public byte[] c;

    public byte[] b() {
        return this.c;
    }

    public byte[] c(int i, byte[] bArr) {
        System.arraycopy(this.c, i * d(), bArr, 0, d());
        return bArr;
    }

    public a(Bitmap bitmap) {
        super(bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth() * bitmap.getHeight();
        int[] iArr = new int[width];
        this.c = new byte[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(iArr, 0, d(), 0, 0, d(), a());
        for (int i = 0; i < width; i++) {
            this.c[i] = (byte) iArr[i];
        }
    }
}
