package com.bytedance.sdk.openadsdk.multipro;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.webkit.internal.k;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.vAh;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EO {
    private static boolean IlO = true;
    private static final AtomicBoolean MY = new AtomicBoolean(false);

    public static void IlO(Context context) {
        if (context != null && IlO && MY.compareAndSet(false, true)) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    if (vAh.IlO(context)) {
                        MY(context);
                        return;
                    }
                    String strMY = vAh.MY(context);
                    try {
                        if (TextUtils.isEmpty(strMY)) {
                            strMY = context.getPackageName() + Process.myPid();
                        }
                        k.a(strMY);
                    } catch (IllegalStateException unused) {
                        IlO(strMY);
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th) {
                oeT.EO(th.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0091 */
    /* JADX WARN: Code duplicated, block: B:71:0x0087 */
    /* JADX WARN: Code duplicated, block: B:80:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.RandomAccessFile] */
    private static void MY(Context context) throws Throwable {
        Throwable th;
        ?? r1;
        FileChannel channel;
        Throwable th2;
        ?? r2;
        String strMY = MY();
        ?? randomAccessFile = "webview_data.lock";
        File file = new File(context.getDir(TextUtils.isEmpty(strMY) ? "webview" : "webview_".concat(String.valueOf(strMY)), 0).getPath(), "webview_data.lock");
        file.getAbsolutePath();
        if (!file.exists()) {
            return;
        }
        FileChannel fileChannel = null;
        fileChannel = null;
        fileChannel = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    channel = randomAccessFile.getChannel();
                    try {
                        FileLock fileLockTryLock = channel != null ? channel.tryLock() : null;
                        if (fileLockTryLock != null) {
                            fileLockTryLock.close();
                        } else {
                            IlO(file);
                        }
                        if (channel != null) {
                            try {
                                channel.close();
                            } catch (Throwable th3) {
                                th3.getMessage();
                            }
                        }
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th4) {
                            th4.getMessage();
                        }
                    } catch (Exception unused) {
                        fileChannel = channel;
                        IlO(file);
                        if (fileChannel != null) {
                            try {
                                fileChannel.close();
                            } catch (Throwable th5) {
                                th5.getMessage();
                            }
                        }
                        if (randomAccessFile != 0) {
                            try {
                                randomAccessFile.close();
                            } catch (Throwable th6) {
                                th6.getMessage();
                            }
                        }
                    } catch (Throwable th7) {
                        th2 = th7;
                        r2 = randomAccessFile;
                        if (channel != null) {
                            try {
                                channel.close();
                            } catch (Throwable th8) {
                                th8.getMessage();
                            }
                        }
                        if (r2 == 0) {
                            throw th2;
                        }
                        try {
                            r2.close();
                            throw th2;
                        } catch (Throwable th9) {
                            th9.getMessage();
                            throw th2;
                        }
                    }
                } catch (Exception unused2) {
                }
            } catch (Throwable th10) {
                th = th10;
                channel = fileChannel;
                r1 = randomAccessFile;
                th2 = th;
                r2 = r1;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (Throwable th11) {
                        th11.getMessage();
                    }
                }
                if (r2 == 0) {
                    throw th2;
                }
                try {
                    r2.close();
                    throw th2;
                } catch (Throwable th12) {
                    th12.getMessage();
                    throw th2;
                }
            }
        } catch (Exception unused3) {
            randomAccessFile = 0;
        } catch (Throwable th13) {
            th = th13;
            r1 = 0;
            channel = null;
            th2 = th;
            r2 = r1;
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable th14) {
                    th14.getMessage();
                }
            }
            if (r2 == 0) {
                throw th2;
            }
            try {
                r2.close();
                throw th2;
            } catch (Throwable th15) {
                th15.getMessage();
                throw th2;
            }
        }
    }

    public static void IlO() {
        IlO = false;
    }

    private static void IlO(String str) {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            Field field = (Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix");
            field.setAccessible(true);
            if (TextUtils.isEmpty((String) field.get(cls))) {
                field.set(cls, str);
            }
        } catch (Throwable unused) {
        }
    }

    private static void IlO(File file) {
        IlO(file, file.exists() ? file.delete() : false);
    }

    private static void IlO(File file, boolean z) {
        if (!z || file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            oeT.EO("TTAD.TTMultiInitHelper", e.getMessage());
        }
    }

    private static String MY() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            return (String) ((Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix")).get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }
}
