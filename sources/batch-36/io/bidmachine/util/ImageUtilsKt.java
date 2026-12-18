package io.bidmachine.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import ih.s;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.io.OutputStream;
import wh.p;

/* JADX INFO: compiled from: ImageUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ImageUtilsKt {
    public static final boolean compressSafely(Bitmap bitmap, OutputStream outputStream, Bitmap.CompressFormat compressFormat, int i) {
        boolean z;
        p.g(bitmap, "<this>");
        p.g(outputStream, "outputStream");
        p.g(compressFormat, "compressFormat");
        try {
            bitmap.compress(compressFormat, i, outputStream);
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        recycleSafely(bitmap);
        return z;
    }

    public static /* synthetic */ boolean compressSafely$default(Bitmap bitmap, OutputStream outputStream, Bitmap.CompressFormat compressFormat, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        if ((i2 & 4) != 0) {
            i = 85;
        }
        return compressSafely(bitmap, outputStream, compressFormat, i);
    }

    public static final Bitmap createDownscaledBitmapSafely(Bitmap bitmap, double d) {
        Bitmap bitmapCreateScaledBitmap;
        p.g(bitmap, "<this>");
        if (d <= 1.0d) {
            return bitmap;
        }
        try {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (((double) bitmap.getWidth()) / d), (int) (((double) bitmap.getHeight()) / d), true);
        } catch (Throwable unused) {
            bitmapCreateScaledBitmap = null;
        }
        return bitmapCreateScaledBitmap == null ? bitmap : bitmapCreateScaledBitmap;
    }

    public static final Bitmap decodeToBitmap(File file, BitmapFactory.Options options) throws Throwable {
        p.g(file, "<this>");
        p.g(options, "bitmapFactoryOptions");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getPath(), options);
        p.f(bitmapDecodeFile, "decodeFile(path, bitmapFactoryOptions)");
        return bitmapDecodeFile;
    }

    public static final Bitmap decodeToBitmapSafely(File file, BitmapFactory.Options options) {
        p.g(file, "<this>");
        p.g(options, "bitmapFactoryOptions");
        if (!FileUtilsKt.hasContent(file)) {
            return null;
        }
        try {
            return decodeToBitmap(file, options);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final void recycleSafely(Bitmap bitmap) {
        p.g(bitmap, "<this>");
        try {
            bitmap.recycle();
            s sVar = s.a;
        } catch (Throwable unused) {
        }
    }
}
