package com.bytedance.sdk.component.Cc.tV.EO.IlO.IlO;

import com.bytedance.sdk.component.Cc.EO;
import com.bytedance.sdk.component.utils.NV;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY implements EO {
    private int IlO;
    private IlO MY;

    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public boolean MY(String str) {
        try {
            InputStream inputStreamIlO = this.MY.IlO(str);
            boolean z = inputStreamIlO != null;
            NV.IlO(inputStreamIlO);
            return z;
        } catch (Throwable th) {
            try {
                th.getMessage();
                return false;
            } finally {
                NV.IlO(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.sdk.component.Cc.tV.EO.IlO.IlO.IlO] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public byte[] IlO(String str) throws Throwable {
        Throwable th;
        InputStream inputStreamIlO;
        ?? byteArrayOutputStream = this.MY;
        if (byteArrayOutputStream != 0 && str != null) {
            try {
                inputStreamIlO = byteArrayOutputStream.IlO(str);
                try {
                    if (inputStreamIlO != null) {
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = inputStreamIlO.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        } catch (IOException unused) {
                            byteArrayOutputStream = 0;
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = 0;
                            NV.IlO(inputStreamIlO);
                            NV.IlO(byteArrayOutputStream);
                            throw th;
                        }
                    } else {
                        byteArrayOutputStream = 0;
                    }
                    if (byteArrayOutputStream != 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        NV.IlO(inputStreamIlO);
                        NV.IlO(byteArrayOutputStream);
                        return byteArray;
                    }
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException unused3) {
                inputStreamIlO = null;
                byteArrayOutputStream = 0;
            } catch (Throwable th4) {
                byteArrayOutputStream = 0;
                th = th4;
                inputStreamIlO = null;
            }
            NV.IlO(inputStreamIlO);
            NV.IlO(byteArrayOutputStream);
        }
        return null;
    }

    public MY(File file, long j2) {
        int i = (int) j2;
        this.IlO = i;
        this.MY = IlO.IlO(i, file);
    }

    public InputStream IlO(String str) {
        IlO ilO = this.MY;
        if (ilO == null) {
            return null;
        }
        return ilO.IlO(str);
    }

    public boolean IlO(String str, byte[] bArr) {
        IlO ilO = this.MY;
        if (ilO == null || bArr == null || str == null) {
            return false;
        }
        return ilO.IlO(str, bArr);
    }
}
