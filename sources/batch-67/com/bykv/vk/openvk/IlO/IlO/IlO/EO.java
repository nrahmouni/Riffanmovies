package com.bykv.vk.openvk.IlO.IlO.IlO;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.MY.IlO.EV;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class EO {
    private static EV Cc = null;
    private static String EO = null;
    public static boolean IlO = false;
    private static Context MY = null;
    private static boolean tV = false;
    private static int vCE = 1;

    public static Context IlO() {
        return MY;
    }

    public static boolean Cc() {
        return IlO;
    }

    public static boolean EO() {
        return tV;
    }

    public static void IlO(Context context, String str) {
        MY = context;
        EO = str;
    }

    public static String MY() {
        if (TextUtils.isEmpty(EO)) {
            try {
                File file = new File(IlO().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                EO = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return EO;
    }

    public static EV tV() {
        if (Cc == null) {
            EV.IlO ilO = new EV.IlO("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Cc = ilO.IlO(10000L, timeUnit).MY(10000L, timeUnit).EO(10000L, timeUnit).IlO();
        }
        return Cc;
    }

    public static int vCE() {
        return vCE;
    }

    public static void IlO(boolean z) {
        tV = z;
    }

    public static void IlO(EV ev) {
        Cc = ev;
    }

    public static void IlO(int i) {
        vCE = i;
    }
}
