package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class lMM implements Thread.UncaughtExceptionHandler {
    public static volatile boolean IlO;
    private String EO;
    private final Thread.UncaughtExceptionHandler MY = Thread.getDefaultUncaughtExceptionHandler();

    public static lMM IlO() {
        return new lMM();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        IlO = true;
        com.bytedance.sdk.component.lEW.DmF.sCrashHappened = true;
        com.bytedance.sdk.component.lEW.EO.tV.EO = true;
        boolean zContains = false;
        com.bytedance.sdk.component.lEW.vCE.IlO(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            IlO(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.MY;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    private void EO() {
        try {
            Method methodIlO = com.bytedance.sdk.component.utils.oc.IlO("com.bytedance.sdk.openadsdk.TTC2Proxy", "a", Context.class);
            if (methodIlO != null) {
                methodIlO.invoke(null, com.bytedance.sdk.openadsdk.core.cl.IlO());
            }
        } catch (Throwable unused) {
        }
        try {
            Method methodIlO2 = com.bytedance.sdk.component.utils.oc.IlO("com.bytedance.sdk.openadsdk.TTC3Proxy", "a", Context.class);
            if (methodIlO2 != null) {
                methodIlO2.invoke(null, com.bytedance.sdk.openadsdk.core.cl.IlO());
            }
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.hp.aP().IlO();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.component.adexpress.IlO.MY.MY.MY();
        } catch (Throwable unused4) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? */
    /* JADX WARN: Code duplicated, block: B:80:0x00df */
    /* JADX WARN: Code duplicated, block: B:87:0x00e4 */
    /* JADX WARN: Multi-variable type inference failed */
    private void IlO(Thread thread, Throwable th) {
        Throwable th2;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        Object[] objArr;
        int i;
        FileInputStream fileInputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream = null;
        FileInputStream fileInputStream2 = null;
        fileInputStream = null;
        try {
            if (TextUtils.isEmpty(this.EO)) {
                MY();
            }
            if (TextUtils.isEmpty(this.EO)) {
                return;
            }
            File file = new File(this.EO, "tt_crash_count.properties");
            if (file.exists() && file.isFile() && file.canRead()) {
                Properties properties = new Properties();
                FileInputStream fileInputStream3 = new FileInputStream(file);
                try {
                    properties.load(fileInputStream3);
                    String property = properties.getProperty("crash_count", "0");
                    String property2 = properties.getProperty("crash_last_time", "0");
                    int iIntValue = Integer.valueOf(property).intValue();
                    if (System.currentTimeMillis() - Long.valueOf(property2).longValue() < 300000) {
                        i = iIntValue + 1;
                        objArr = false;
                    } else {
                        objArr = true;
                        i = 1;
                    }
                    boolean z = i >= 3;
                    int i2 = z ? 0 : i;
                    if (z) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    } else {
                        properties.setProperty("crash_count", String.valueOf(i2));
                        if (objArr != false) {
                            properties.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                        }
                        FileOutputStream fileOutputStreamFileOutputStreamCtor2 = PangleFilesBridge.fileOutputStreamCtor(file);
                        try {
                            properties.store(fileOutputStreamFileOutputStreamCtor2, "tt_crash_info");
                            fileOutputStream = fileOutputStreamFileOutputStreamCtor2;
                        } catch (Throwable th3) {
                            fileOutputStreamFileOutputStreamCtor = fileOutputStreamFileOutputStreamCtor2;
                            th2 = th3;
                            fileInputStream = fileInputStream3;
                            try {
                                com.bytedance.sdk.component.utils.oeT.IlO("TTCrashHandler", "crash count error", th2);
                                if (fileOutputStreamFileOutputStreamCtor != null) {
                                    try {
                                        return;
                                    } catch (Throwable unused2) {
                                        return;
                                    }
                                }
                                return;
                            } finally {
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (fileOutputStreamFileOutputStreamCtor != null) {
                                    try {
                                        fileOutputStreamFileOutputStreamCtor.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                            }
                        }
                    }
                    if (z) {
                        EO();
                    }
                    fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                    fileInputStream2 = fileInputStream3;
                } catch (Throwable th4) {
                    th2 = th4;
                    fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                }
            } else {
                Properties properties2 = new Properties();
                properties2.setProperty("crash_count", "1");
                properties2.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(file);
                try {
                    properties2.store(fileOutputStreamFileOutputStreamCtor, "tt_crash_info");
                } catch (Throwable th5) {
                    th2 = th5;
                    try {
                        com.bytedance.sdk.component.utils.oeT.IlO("TTCrashHandler", "crash count error", th2);
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                return;
                            } catch (Throwable unused5) {
                                return;
                            }
                        }
                        return;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused6) {
                            }
                        }
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                fileOutputStreamFileOutputStreamCtor.close();
                            } catch (Throwable unused7) {
                            }
                        }
                    }
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Throwable unused8) {
                }
            }
            if (fileOutputStreamFileOutputStreamCtor != null) {
                try {
                    fileOutputStreamFileOutputStreamCtor.close();
                } catch (Throwable unused9) {
                }
            }
        } catch (Throwable th6) {
            th2 = th6;
            fileOutputStreamFileOutputStreamCtor = null;
        }
    }

    private lMM() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        MY();
    }

    private void MY() {
        Context contextIlO = com.bytedance.sdk.openadsdk.core.cl.IlO();
        if (contextIlO == null) {
            return;
        }
        try {
            File file = new File(contextIlO.getFilesDir(), "TTCache");
            file.mkdirs();
            this.EO = file.getPath();
        } catch (Throwable unused) {
        }
    }
}
