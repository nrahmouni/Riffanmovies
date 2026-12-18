package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Bc {
    private static long EO = 0;
    public static int IlO = -1;
    public static float MY;

    private static void IlO(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            IlO = 1;
        } else {
            IlO = 0;
        }
        MY = (intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1);
    }

    public static class IlO {
        public final int IlO;
        public final float MY;

        public IlO(int i, float f) {
            this.IlO = i;
            this.MY = f;
        }
    }

    @NonNull
    public static IlO IlO() {
        if (EO == 0 || SystemClock.elapsedRealtime() - EO > 60000) {
            Intent intentRegisterReceiver = com.bytedance.sdk.openadsdk.core.cl.IlO().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(intentRegisterReceiver)));
            if (intentRegisterReceiver != null) {
                IlO(intentRegisterReceiver);
                EO = SystemClock.elapsedRealtime();
            }
        }
        return new IlO(IlO, MY);
    }
}
