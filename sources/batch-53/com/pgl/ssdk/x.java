package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraManager;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class x {
    public static int a = -1;
    public static int b = -1;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            x.b = x.b(z.b());
            SharedPreferences sharedPreferencesA = w0.a(z.b());
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putInt("camera_count", x.b).apply();
            }
        }
    }

    public static int a() {
        int i;
        int i2 = b;
        if (i2 != -1) {
            return i2;
        }
        SharedPreferences sharedPreferencesA = w0.a(z.b());
        if (sharedPreferencesA == null || (i = sharedPreferencesA.getInt("camera_count", -1)) == -1) {
            q0.b(new a());
            return -1;
        }
        b = i;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Context context) {
        int i = b;
        if (i != -1) {
            return i;
        }
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                b = cameraManager.getCameraIdList().length;
            } catch (Throwable unused) {
                b = -1;
            }
        } else {
            b = -2;
        }
        return b;
    }

    public static int c(Context context) {
        TelephonyManager telephonyManager;
        if (a == -1 && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            a = telephonyManager.getSimState();
        }
        return a;
    }
}
