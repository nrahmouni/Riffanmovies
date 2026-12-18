package com.safedk.android.utils;

import android.util.Base64;
import com.safedk.android.analytics.reporters.CrashReporter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class h {
    private static final String a = "SerializingUtils";

    public static String a(Object obj) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e2;
        ObjectOutputStream objectOutputStream;
        String strEncodeToString = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            synchronized (obj) {
                                objectOutputStream.writeObject(obj);
                            }
                            objectOutputStream.flush();
                            strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                            try {
                                if (objectOutputStream != null) {
                                    objectOutputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (IOException e4) {
                                Logger.e(a, "failed during closing serialization streams with object: " + obj, e4);
                            }
                        } catch (IOException e6) {
                            e2 = e6;
                            Logger.e(a, "failed during serialization object: " + obj + " : " + e2.getMessage(), e2);
                            try {
                                if (objectOutputStream != null) {
                                    objectOutputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (IOException e7) {
                                Logger.e(a, "failed during closing serialization streams with object: " + obj, e7);
                            }
                        }
                    } catch (IOException e9) {
                        e2 = e9;
                        objectOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            if (0 != 0) {
                                strEncodeToString.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                        } catch (IOException e10) {
                            Logger.e(a, "failed during closing serialization streams with object: " + obj, e10);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e11) {
                e2 = e11;
                objectOutputStream = null;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th5) {
            Logger.e(a, "failed during serializing object : " + th5.getMessage() + " for object : " + obj, th5);
            new CrashReporter().caughtException(th5);
        }
        return strEncodeToString;
    }

    public static Object a(String str) throws Throwable {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        ObjectInputStream objectInputStream;
        try {
            byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 2));
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    try {
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                    } catch (IOException e2) {
                        Logger.e(a, "failed while closing serialization stream", e2);
                    }
                    return object;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                    } catch (IOException e4) {
                        Logger.e(a, "failed while closing serialization stream", e4);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayInputStream = null;
            objectInputStream = null;
        }
    }
}
