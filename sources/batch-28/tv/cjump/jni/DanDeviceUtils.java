package tv.cjump.jni;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class DanDeviceUtils {
    public static ARCH a = ARCH.Unknown;

    public enum ARCH {
        Unknown,
        ARM,
        X86,
        MIPS,
        ARM64
    }

    public static String c() {
        try {
            Field declaredField = Build.class.getDeclaredField("CPU_ABI2");
            if (declaredField == null) {
                return null;
            }
            Object obj = declaredField.get(null);
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static synchronized ARCH a() {
        IOException e;
        FileNotFoundException e2;
        Throwable th;
        IOException e3;
        byte[] bArr = new byte[20];
        File file = new File(Environment.getRootDirectory(), "lib/libc.so");
        if (file.canRead()) {
            ?? r3 = 0;
            RandomAccessFile randomAccessFile = null;
            RandomAccessFile randomAccessFile2 = null;
            try {
                try {
                    RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "r");
                    try {
                        randomAccessFile3.readFully(bArr);
                        ?? r4 = 8;
                        r4 = 8;
                        r4 = 8;
                        r4 = 8;
                        int i = bArr[18] | (bArr[19] << 8);
                        if (i == 3) {
                            a = ARCH.X86;
                        } else if (i == 8) {
                            a = ARCH.MIPS;
                        } else if (i == 40) {
                            a = ARCH.ARM;
                        } else if (i != 183) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("libc.so is unknown arch: ");
                            sb.append(Integer.toHexString(i));
                            Log.e("NativeBitmapFactory", sb.toString());
                            r4 = sb;
                        } else {
                            a = ARCH.ARM64;
                        }
                        try {
                            randomAccessFile3.close();
                            r3 = r4;
                        } catch (IOException e4) {
                            e3 = e4;
                            e3.printStackTrace();
                        }
                    } catch (FileNotFoundException e5) {
                        e2 = e5;
                        randomAccessFile = randomAccessFile3;
                        e2.printStackTrace();
                        r3 = randomAccessFile;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                                r3 = randomAccessFile;
                            } catch (IOException e6) {
                                e3 = e6;
                                e3.printStackTrace();
                            }
                        }
                    } catch (IOException e7) {
                        e = e7;
                        randomAccessFile2 = randomAccessFile3;
                        e.printStackTrace();
                        r3 = randomAccessFile2;
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                                r3 = randomAccessFile2;
                            } catch (IOException e8) {
                                e3 = e8;
                                e3.printStackTrace();
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = randomAccessFile3;
                        if (r3 != 0) {
                            try {
                                r3.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (FileNotFoundException e10) {
                e2 = e10;
            } catch (IOException e11) {
                e = e11;
            }
        }
        return a;
    }

    public static String b() {
        return Build.CPU_ABI;
    }

    public static boolean d() {
        return Build.MANUFACTURER.equalsIgnoreCase("MagicBox") && Build.PRODUCT.equalsIgnoreCase("MagicBox");
    }

    public static boolean e() {
        return Build.MANUFACTURER.equalsIgnoreCase("Xiaomi") && Build.PRODUCT.equalsIgnoreCase("dredd");
    }

    public static boolean f() {
        if (!e() && !d()) {
            return false;
        }
        return true;
    }

    public static boolean g() {
        ARCH archA = a();
        if ((i("armeabi-v7a") || i("armeabi")) && ARCH.ARM.equals(archA)) {
            return true;
        }
        return false;
    }

    public static boolean h() {
        ARCH archA = a();
        if (!i("x86") && !ARCH.X86.equals(archA)) {
            return false;
        }
        return true;
    }

    public static boolean i(String str) {
        String strB = b();
        if (!TextUtils.isEmpty(strB) && strB.equalsIgnoreCase(str)) {
            return true;
        }
        if (!TextUtils.isEmpty(c()) && strB.equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }
}
