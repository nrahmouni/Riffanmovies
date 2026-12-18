package com.bytedance.sdk.component.adexpress.IlO.MY;

import com.safedk.android.internal.partials.PangleVideoBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lEW {
    private static com.bytedance.sdk.component.adexpress.IlO.EO.IlO IlO;

    public static void IlO() {
        FileInputStream fileInputStream = null;
        try {
            File file = new File(Cc.lEW(), "temp_pkg_info.json");
            Long lValueOf = Long.valueOf(file.length());
            if (lValueOf.longValue() > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[lValueOf.intValue()];
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileInputStream2.read(bArr);
                    com.bytedance.sdk.component.adexpress.IlO.EO.IlO IlO2 = com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO(PangleVideoBridge.jsonObjectInit(new String(bArr, "utf-8")));
                    if (IlO2 != null) {
                        IlO = IlO2;
                        IlO.EO();
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            return;
                        } catch (IOException unused2) {
                            return;
                        }
                    }
                    return;
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public static synchronized com.bytedance.sdk.component.adexpress.IlO.EO.IlO MY() {
        return IlO;
    }

    public static boolean MY(com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO) {
        return EO.EO(MY(), ilO);
    }

    public static void EO() {
        EO.IlO(Cc.lEW(), MY(), "temp_pkg_info.json");
    }

    public static void tV() {
        EO.MY(Cc.lEW(), MY(), "temp_pkg_info.json");
        IlO = null;
    }

    public static synchronized void IlO(com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO) {
        if (ilO != null) {
            if (ilO.lEW()) {
                IlO = ilO;
            }
        }
    }

    public static boolean IlO(String str) {
        return EO.IlO(MY(), str);
    }
}
