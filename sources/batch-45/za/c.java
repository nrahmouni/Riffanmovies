package za;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: compiled from: SVGABitmapDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class c<T> {
    public abstract Bitmap b(T t, BitmapFactory.Options options);

    public final Bitmap a(T t, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = i > 0 && i2 > 0;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapB = b(t, options);
        if (!options.inJustDecodeBounds) {
            return bitmapB;
        }
        options.inSampleSize = a.a.a(options, i, i2);
        options.inJustDecodeBounds = false;
        return b(t, options);
    }
}
