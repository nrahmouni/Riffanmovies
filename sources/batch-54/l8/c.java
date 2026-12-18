package l8;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: BitmapUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c {
    public static int[] b(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return new int[]{-1, -1};
        }
        int iA = a(i, i2);
        long jC = c();
        int i3 = -1;
        boolean z = false;
        int i4 = -1;
        while (!z) {
            i3 = i / iA;
            i4 = i2 / iA;
            if (i3 * i4 * 4 > jC) {
                iA *= 2;
            } else {
                z = true;
            }
        }
        return new int[]{i3, i4};
    }

    public static int d(Context context, String str) {
        ExifInterface exifInterface;
        int i;
        InputStream inputStreamA = null;
        try {
            try {
                if (x7.d.c(str)) {
                    inputStreamA = w7.e.a(context, Uri.parse(str));
                    exifInterface = new ExifInterface(inputStreamA);
                } else {
                    exifInterface = new ExifInterface(str);
                }
                int attributeInt = exifInterface.getAttributeInt("Orientation", 1);
                if (attributeInt == 3) {
                    i = 180;
                } else if (attributeInt == 6) {
                    i = 90;
                } else {
                    if (attributeInt != 8) {
                        k.a(inputStreamA);
                        return 0;
                    }
                    i = 270;
                }
                k.a(inputStreamA);
                return i;
            } catch (Exception e) {
                e.printStackTrace();
                k.a(inputStreamA);
                return 0;
            }
        } catch (Throwable th) {
            k.a(inputStreamA);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    public static void e(Context context, String str) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        Bitmap bitmapF;
        Exception e;
        FileOutputStream fileOutputStream2;
        ?? r3;
        ?? r4;
        InputStream inputStream;
        Bitmap bitmapDecodeFile;
        InputStream inputStream2;
        ?? r0 = 0;
        fileOutputStream = null;
        FileOutputStream fileOutputStream3 = null;
        InputStream inputStream3 = null;
        r0 = 0;
        try {
            int iD = d(context, str);
            if (iD > 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                boolean zC = x7.d.c(str);
                try {
                    if (zC) {
                        InputStream inputStreamA = w7.e.a(context, Uri.parse(str));
                        BitmapFactory.decodeStream(inputStreamA, null, options);
                        inputStream = inputStreamA;
                    } else {
                        BitmapFactory.decodeFile(str, options);
                        inputStream = null;
                    }
                    options.inSampleSize = a(options.outWidth, options.outHeight);
                    options.inJustDecodeBounds = false;
                    if (x7.d.c(str)) {
                        InputStream inputStreamA2 = w7.e.a(context, Uri.parse(str));
                        bitmapDecodeFile = BitmapFactory.decodeStream(inputStreamA2, null, options);
                        inputStream2 = inputStreamA2;
                    } else {
                        bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
                        inputStream2 = inputStream;
                    }
                    if (bitmapDecodeFile != null) {
                        try {
                            bitmapF = f(bitmapDecodeFile, iD);
                            try {
                                fileOutputStream3 = x7.d.c(str) ? (FileOutputStream) w7.e.b(context, Uri.parse(str)) : new FileOutputStream(str);
                                g(bitmapF, fileOutputStream3);
                                fileOutputStream2 = fileOutputStream3;
                            } catch (Exception e2) {
                                e = e2;
                                fileOutputStream = fileOutputStream3;
                                r4 = inputStream2;
                                r0 = r4;
                                try {
                                    e.printStackTrace();
                                    k.a(r0);
                                    k.a(fileOutputStream);
                                    if (bitmapF == null || bitmapF.isRecycled()) {
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    k.a(r0);
                                    k.a(fileOutputStream);
                                    if (bitmapF != null && !bitmapF.isRecycled()) {
                                        bitmapF.recycle();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = fileOutputStream3;
                                r3 = inputStream2;
                                r0 = r3;
                                k.a(r0);
                                k.a(fileOutputStream);
                                if (bitmapF != null) {
                                    bitmapF.recycle();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream = null;
                            bitmapF = bitmapDecodeFile;
                            r4 = inputStream2;
                        } catch (Throwable th4) {
                            th = th4;
                            fileOutputStream = null;
                            bitmapF = bitmapDecodeFile;
                            r3 = inputStream2;
                        }
                    } else {
                        fileOutputStream2 = null;
                        bitmapF = bitmapDecodeFile;
                    }
                    inputStream3 = inputStream2;
                } catch (Exception e4) {
                    e = e4;
                    fileOutputStream = null;
                    bitmapF = null;
                    r4 = zC;
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                    bitmapF = null;
                    r3 = zC;
                }
            } else {
                fileOutputStream2 = null;
                bitmapF = null;
            }
            k.a(inputStream3);
            k.a(fileOutputStream2);
            if (bitmapF == null || bitmapF.isRecycled()) {
                return;
            }
        } catch (Exception e5) {
            e = e5;
            fileOutputStream = null;
            bitmapF = null;
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
            bitmapF = null;
        }
        bitmapF.recycle();
    }

    public static void g(Bitmap bitmap, FileOutputStream fileOutputStream) throws Throwable {
        Throwable th;
        Exception e;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
                    fileOutputStream.write(byteArrayOutputStream2.toByteArray());
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    k.a(fileOutputStream);
                    k.a(byteArrayOutputStream2);
                } catch (Exception e2) {
                    e = e2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    e.printStackTrace();
                    k.a(fileOutputStream);
                    k.a(byteArrayOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    k.a(fileOutputStream);
                    k.a(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static int a(int i, int i2) {
        if (i % 2 == 1) {
            i++;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        int iMax = Math.max(i, i2);
        float fMin = Math.min(i, i2) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d));
            }
            int i3 = iMax / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    public static Bitmap f(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static long c() {
        long j4 = Runtime.getRuntime().totalMemory();
        if (j4 > 104857600) {
            return 104857600L;
        }
        return j4;
    }
}
