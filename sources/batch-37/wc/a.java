package wc;

import a6.b;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Hashtable;
import w5.f;

/* JADX INFO: compiled from: CodeCreator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public static Bitmap a(String str, int i, int i2, Bitmap bitmap) {
        Bitmap bitmapCreateBitmap;
        int i3;
        int i4;
        int i5;
        int i6;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i7 = i / 2;
        int i8 = i2 / 2;
        if (bitmap != null) {
            Matrix matrix = new Matrix();
            float fMin = Math.min(((i * 1.0f) / 5.0f) / bitmap.getWidth(), ((i2 * 1.0f) / 5.0f) / bitmap.getHeight());
            matrix.postScale(fMin, fMin);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } else {
            bitmapCreateBitmap = null;
        }
        int i9 = 0;
        if (bitmapCreateBitmap != null) {
            int width = bitmapCreateBitmap.getWidth();
            int height = bitmapCreateBitmap.getHeight();
            i5 = width;
            i6 = height;
            i3 = (i - width) / 2;
            i4 = (i2 - height) / 2;
        } else {
            i3 = i7;
            i4 = i8;
            i5 = 0;
            i6 = 0;
        }
        Hashtable hashtable = new Hashtable();
        hashtable.put(EncodeHintType.CHARACTER_SET, "utf-8");
        hashtable.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
        hashtable.put(EncodeHintType.MARGIN, 0);
        try {
            b bVarA = new f().a(str, BarcodeFormat.QR_CODE, i, i2, hashtable);
            int[] iArr = new int[i * i2];
            int i10 = 0;
            while (i10 < i2) {
                for (int i11 = i9; i11 < i; i11++) {
                    int i12 = -16777216;
                    if (i11 >= i3 && i11 < i3 + i5 && i10 >= i4 && i10 < i4 + i6) {
                        int pixel = bitmapCreateBitmap.getPixel(i11 - i3, i10 - i4);
                        if (pixel != 0) {
                            i12 = pixel;
                        } else if (!bVarA.d(i11, i10)) {
                            i12 = -1;
                        }
                        iArr[(i10 * i) + i11] = i12;
                    } else if (bVarA.d(i11, i10)) {
                        iArr[(i10 * i) + i11] = -16777216;
                    } else {
                        iArr[(i10 * i) + i11] = -1;
                    }
                }
                i10++;
                i9 = 0;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap2.setPixels(iArr, 0, i, 0, 0, i, i2);
            return bitmapCreateBitmap2;
        } catch (WriterException e) {
            System.out.print(e);
            return null;
        }
    }
}
