package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.input.InputManager;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class y {
    private static int a;
    private static int b;
    private static int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f5d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f6e;
    private static int f;
    private static boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static InputManager f7h;

    public static class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ int b;

        public a(Context context, int i) {
            this.a = context;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputManager inputManagerB = y.b(this.a);
            if (inputManagerB == null) {
                return;
            }
            InputDevice inputDevice = inputManagerB.getInputDevice(this.b);
            y.h();
            if (inputDevice == null) {
                y.b();
                y.c();
                y.c("nihc");
            } else if (inputDevice.isVirtual()) {
                y.d();
                y.e();
                y.c("vihc");
            } else {
                if (Build.VERSION.SDK_INT < 29 || !f1.a(inputDevice)) {
                    return;
                }
                y.f();
                y.g();
                y.c("eihc");
            }
        }
    }

    public static /* synthetic */ int b() {
        int i = c;
        c = i + 1;
        return i;
    }

    public static /* synthetic */ int c() {
        int i = f;
        f = i + 1;
        return i;
    }

    public static int b(String str) {
        h();
        str.hashCode();
        switch (str) {
            case "eic":
                return b;
            case "nic":
                return c;
            case "vic":
                return a;
            case "eihc":
                return f6e;
            case "nihc":
                return f;
            case "vihc":
                return f5d;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str) {
        try {
            SharedPreferences sharedPreferencesA = w0.a(z.b());
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putInt(str, sharedPreferencesA.getInt(str, 0) + 1).apply();
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ int d() {
        int i = a;
        a = i + 1;
        return i;
    }

    public static /* synthetic */ int e() {
        int i = f5d;
        f5d = i + 1;
        return i;
    }

    public static /* synthetic */ int f() {
        int i = b;
        b = i + 1;
        return i;
    }

    public static /* synthetic */ int g() {
        int i = f6e;
        f6e = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h() {
        if (g) {
            return;
        }
        try {
            SharedPreferences sharedPreferencesA = w0.a(z.b());
            if (sharedPreferencesA != null) {
                f = sharedPreferencesA.getInt("nihc", 0);
                f6e = sharedPreferencesA.getInt("eihc", 0);
                f5d = sharedPreferencesA.getInt("vihc", 0);
                g = true;
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(MotionEvent motionEvent, Context context) {
        if (motionEvent == null || context == null) {
            return;
        }
        if (motionEvent.getRawX() > 0.0f || motionEvent.getRawY() > 0.0f) {
            q0.b(new a(context, motionEvent.getDeviceId()));
        }
    }

    public static void a(JSONObject jSONObject) {
        h();
        try {
            jSONObject.put("vihc", f5d);
            jSONObject.put("eihc", f6e);
            jSONObject.put("nihc", f);
            jSONObject.put("vic", a);
            jSONObject.put("nic", c);
            jSONObject.put("eic", b);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputManager b(Context context) {
        if (f7h == null) {
            f7h = (InputManager) context.getSystemService("input");
        }
        return f7h;
    }
}
