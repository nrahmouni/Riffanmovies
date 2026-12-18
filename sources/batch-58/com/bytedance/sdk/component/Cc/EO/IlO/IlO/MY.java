package com.bytedance.sdk.component.Cc.EO.IlO.IlO;

import android.util.Log;
import com.bytedance.sdk.component.utils.NV;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY implements com.bytedance.sdk.component.Cc.EO {
    private long IlO;
    private IlO MY;

    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public boolean MY(String str) {
        try {
            try {
                IlO.EO eoIlO = this.MY.IlO(str);
                boolean z = eoIlO != null;
                NV.IlO(eoIlO);
                return z;
            } catch (IOException e) {
                Log.w("LruCountDiskCache", e.getMessage());
                NV.IlO(null);
                return false;
            }
        } catch (Throwable th) {
            NV.IlO(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public byte[] IlO(String str) throws Throwable {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        IlO ilO = this.MY;
        ?? r1 = 0;
        if (ilO != null) {
            try {
                if (str != 0) {
                    try {
                        IlO.EO eoIlO = ilO.IlO(str);
                        if (eoIlO == null) {
                            NV.IlO(null);
                            NV.IlO(null);
                            return null;
                        }
                        str = eoIlO.IlO(0);
                        try {
                            if (str != 0) {
                                try {
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i = str.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    byteArrayOutputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    byteArrayOutputStream = null;
                                    r1 = str;
                                    NV.IlO(r1);
                                    NV.IlO(byteArrayOutputStream);
                                    throw th;
                                }
                            } else {
                                byteArrayOutputStream = null;
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            NV.IlO(str);
                            NV.IlO(byteArrayOutputStream);
                            return byteArray;
                        } catch (IOException e3) {
                            e = e3;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        str = 0;
                        byteArrayOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream = null;
                        NV.IlO(r1);
                        NV.IlO(byteArrayOutputStream);
                        throw th;
                    }
                    Log.w("LruCountDiskCache", e.toString());
                    NV.IlO(str);
                    NV.IlO(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return null;
    }

    public MY(File file, long j, ExecutorService executorService) {
        this.IlO = j;
        try {
            this.MY = IlO.IlO(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.toString());
        }
    }

    @Override // com.bytedance.sdk.component.Cc.EO
    public InputStream IlO(String str) {
        IlO ilO = this.MY;
        if (ilO == null) {
            return null;
        }
        try {
            IlO.EO eoIlO = ilO.IlO(str);
            if (eoIlO != null) {
                return eoIlO.IlO(0);
            }
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    public boolean IlO(String str, byte[] bArr) throws Throwable {
        IOException e;
        Throwable th;
        IlO ilO = this.MY;
        if (ilO == null || bArr == null || str == null) {
            return false;
        }
        IlO.IlO ilO2 = null;
        Closeable closeable = null;
        try {
            try {
                IlO.IlO ilOMY = ilO.MY(str);
                try {
                    if (ilOMY == null) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                        NV.IlO(null);
                        return false;
                    }
                    OutputStream outputStreamIlO = ilOMY.IlO(0);
                    if (outputStreamIlO == IlO.EO) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                        NV.IlO(outputStreamIlO);
                        return false;
                    }
                    outputStreamIlO.write(bArr);
                    ilOMY.IlO();
                    this.MY.IlO();
                    NV.IlO(outputStreamIlO);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    ilO2 = ilOMY;
                    try {
                        Log.w("LruCountDiskCache", e.toString());
                        if (ilO2 != null) {
                            try {
                                ilO2.MY();
                            } catch (IOException unused) {
                            }
                        }
                        NV.IlO(0);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = null;
                        NV.IlO(closeable);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                NV.IlO(closeable);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }
}
