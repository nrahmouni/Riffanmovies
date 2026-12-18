package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import com.bytedance.sdk.component.utils.oeT;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class DmF {
    private static final AtomicInteger IlO = new AtomicInteger(1);

    public static boolean IlO() {
        return IlO.get() == 1;
    }

    public static void IlO(int i) {
        Throwable th;
        boolean z = true;
        if (i == 1 || i == 2) {
            try {
                AtomicInteger atomicInteger = IlO;
                if (atomicInteger.get() != i) {
                    try {
                        atomicInteger.set(i);
                    } catch (Throwable th2) {
                        th = th2;
                        oeT.EO("SdkSwitch", th.getMessage());
                    }
                } else {
                    z = false;
                }
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
            if (z) {
                Log.e("SdkSwitch", "switch status changed: " + IlO());
                if (IlO()) {
                    com.bytedance.sdk.openadsdk.tV.IlO.tV.MY();
                } else {
                    com.bytedance.sdk.openadsdk.tV.IlO.tV.EO();
                }
            }
        }
    }
}
