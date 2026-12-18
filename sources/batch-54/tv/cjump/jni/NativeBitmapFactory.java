package tv.cjump.jni;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class NativeBitmapFactory {
    public static Field a;
    public static boolean b;
    public static boolean c;

    private static native Bitmap createBitmap(int i, int i2, int i3, boolean z);

    public static int d(Bitmap.Config config) {
        try {
            Field field = a;
            if (field == null) {
                return 0;
            }
            return field.getInt(config);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    private static native boolean init();

    private static native boolean release();

    public static Bitmap a(int i, int i2, Bitmap.Config config) {
        return b(i, i2, config, config.equals(Bitmap.Config.ARGB_4444) || config.equals(Bitmap.Config.ARGB_8888));
    }

    public static synchronized Bitmap b(int i, int i2, Bitmap.Config config, boolean z) {
        if (b && a != null) {
            return c(i, i2, config, z);
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    public static void e() {
        try {
            Field declaredField = Bitmap.Config.class.getDeclaredField("nativeInt");
            a = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            a = null;
            e.printStackTrace();
        }
    }

    public static void f() {
        if (c) {
            return;
        }
        if (!DanDeviceUtils.g() && !DanDeviceUtils.h()) {
            c = true;
            b = false;
            return;
        }
        if (b) {
            return;
        }
        try {
            c = true;
            b = false;
        } catch (Error e) {
            e.printStackTrace();
            c = true;
            b = false;
        } catch (Exception e2) {
            e2.printStackTrace();
            c = true;
            b = false;
        }
        if (b) {
            if (init()) {
                e();
                if (!h()) {
                    release();
                    c = true;
                    b = false;
                }
            } else {
                release();
                c = true;
                b = false;
            }
        }
        Log.e("NativeBitmapFactory", "loaded" + b);
    }

    public static synchronized void g() {
        boolean z = b;
        a = null;
        b = false;
        if (z) {
            release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068 */
    /* JADX WARN: Code duplicated, block: B:30:0x0085 */
    @SuppressLint({"NewApi"})
    public static boolean h() {
        if (a == null) {
            return false;
        }
        Bitmap bitmapC = null;
        try {
            bitmapC = c(2, 2, Bitmap.Config.ARGB_8888, true);
            boolean zIsPremultiplied = bitmapC != null && bitmapC.getWidth() == 2 && bitmapC.getHeight() == 2;
            if (zIsPremultiplied) {
                if (!bitmapC.isPremultiplied()) {
                    bitmapC.setPremultiplied(true);
                }
                Canvas canvas = new Canvas(bitmapC);
                Paint paint = new Paint();
                paint.setColor(-65536);
                paint.setTextSize(20.0f);
                canvas.drawRect(0.0f, 0.0f, bitmapC.getWidth(), bitmapC.getHeight(), paint);
                canvas.drawText("TestLib", 0.0f, 0.0f, paint);
                zIsPremultiplied = bitmapC.isPremultiplied();
            }
            return zIsPremultiplied;
        } catch (Exception e) {
            Log.e("NativeBitmapFactory", "exception:" + e.toString());
            return false;
        } catch (Error unused) {
            return false;
        } finally {
            if (bitmapC != null) {
                bitmapC.recycle();
            }
        }
    }

    public static Bitmap c(int i, int i2, Bitmap.Config config, boolean z) {
        return createBitmap(i, i2, d(config), z);
    }
}
