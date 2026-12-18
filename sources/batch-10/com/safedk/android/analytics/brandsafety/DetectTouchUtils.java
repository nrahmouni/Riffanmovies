package com.safedk.android.analytics.brandsafety;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DetectTouchUtils {
    private static final String a = "DetectTouchUtils";
    private static final HashMap<String, u> b = new HashMap<>();
    private static final HashMap<String, u> c = new HashMap<>();
    private static String d = null;
    private static boolean e = false;
    private static final ExecutorService f = Executors.newSingleThreadExecutor();

    public static u a(String str) {
        Logger.d(a, "getLastTouchEvent is latestTouchEventBySdkMap contains " + str + "? " + b.containsKey(str) + ", map = " + b);
        if (!b.containsKey(str) || b.get(str) == null) {
            return null;
        }
        Logger.d(a, "getLastTouchEvent returns " + b.get(str));
        return b.get(str);
    }

    public static u a(String str, String str2) {
        return c.get(str + "_" + str2);
    }

    public static void activityOnTouch(String sdkPackageName, MotionEvent me2) {
        try {
            if (me2.getAction() == 0) {
                Logger.d(a, "activity on touch started, sdk: " + sdkPackageName + ", motion event: " + me2 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                if ((0 != me2.getEventTime()) && me2.getActionMasked() != 2) {
                    b(null, sdkPackageName);
                }
            }
        } catch (Throwable th) {
            Logger.d(a, "error in activity on touch", th);
        }
    }

    public static void viewOnTouch(String sdkPackage, View view, MotionEvent me2) {
        Throwable th;
        try {
            if (me2.getAction() == 0) {
                Logger.d(a, "view on touch, started, sdkPackage = " + sdkPackage + ", View = " + view + ", MotionEvent = " + me2);
                if (sdkPackage.equals("com.applovin") && (view instanceof MaxNativeAdView)) {
                    String sdkPackage2 = NativeFinder.b((MaxNativeAdView) view);
                    if (sdkPackage2 == null) {
                        sdkPackage2 = BannerFinder.a((MaxNativeAdView) view);
                    }
                    if (sdkPackage2 != null) {
                        try {
                            Logger.d(a, "view on touch, translate Max native ad view to sdk: " + sdkPackage2 + ", view: " + view + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                            sdkPackage = sdkPackage2;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        Logger.d(a, "view on touch, failed to translate Max native ad view to sdk, view: " + view);
                    }
                } else if (view instanceof WebView) {
                    Logger.d(a, "web view on touch, sdk: " + sdkPackage + ", view: " + view + ", motion event: " + me2);
                } else if (view instanceof ViewGroup) {
                    Logger.d(a, "view group on touch, sdk: " + sdkPackage + ", view: " + view + ", motion event: " + me2);
                } else {
                    Logger.d(a, "view on touch, sdk: " + sdkPackage + ", view: " + view + ", motion event: " + me2);
                }
                b(view != null ? BrandSafetyUtils.a(view) : null, sdkPackage);
                return;
            }
            return;
        } catch (Throwable th3) {
            th = th3;
        }
        Logger.d(a, "error in view on touch", th);
    }

    public static void b(final String str, final String str2) {
        if (com.safedk.android.utils.k.c()) {
            f.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.DetectTouchUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    DetectTouchUtils.d(str, str2);
                }
            });
        } else {
            d(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(String str, String str2) {
        if (SafeDK.P() && (e || (d != null && str != null && d.contains(str)))) {
            Logger.d(a, "ignore touch event, sdk: " + str2 + ", view address: " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            return;
        }
        u uVar = new u(Long.valueOf(SystemClock.elapsedRealtime()), Long.valueOf(System.currentTimeMillis()), str);
        b.put(str2, uVar);
        Logger.d(a, "Set latest touch event, setting sdk: " + str2 + ", details: " + uVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (str != null) {
            String str3 = str2 + "_" + str;
            c.put(str3, uVar);
            Logger.d(a, "Set latest touch event, setting key: " + str3 + ", details: " + uVar);
        }
    }

    public static void b(final String str) {
        if (com.safedk.android.utils.k.c()) {
            f.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.DetectTouchUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    DetectTouchUtils.e(str);
                }
            });
        } else {
            e(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(String str) {
        if (SafeDK.P()) {
            d = str;
            Logger.d(a, "set ignore next touch event: " + d + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            new Timer("RedirectSimulationTimer").schedule(new TimerTask() { // from class: com.safedk.android.analytics.brandsafety.DetectTouchUtils.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    String unused = DetectTouchUtils.d = null;
                    Logger.d(DetectTouchUtils.a, "timeout ignore next touch event");
                }
            }, SafeDK.getInstance().f());
        }
    }

    public static void a() {
        d = null;
        Logger.d(a, "reset ignore next touch event");
    }

    public static boolean b() {
        e = !e;
        Logger.d(a, "toggle ignore touch events: " + e);
        return e;
    }
}
