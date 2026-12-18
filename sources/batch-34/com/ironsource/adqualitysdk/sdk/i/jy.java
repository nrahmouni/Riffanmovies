package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.ExpandableListView;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.zb;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class jy {

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f212 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f213;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static short[] f214;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f215;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static byte[] f216;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f217;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static JSONObject f218;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f219;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static JSONObject f220;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f221;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f222;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m245(JSONObject jSONObject) {
        int i = f212 + 85;
        f217 = i % 128;
        int i2 = i % 2;
        try {
            jSONObject.put(m257((byte) (8 - ExpandableListView.getPackedPositionType(0L)), "\u0001\u0002\u0003\u0004", TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0) + 4).intern(), m259());
            int i3 = f212 + 7;
            f217 = i3 % 128;
            if (!(i3 % 2 != 0)) {
                return;
            }
            int i4 = 60 / 0;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m246() {
        f221 = (char) 6;
        f219 = new char[]{'s', 'i', 'z', 'e', 'h', 'w', 'n', 'd', 'o', 'D', 'v', 'c', 'U', 't', 'l', 'E', 'r', ' ', 'g', 'p', 'a', 'y', 'M', 'f', 'm', 'x', 'b', 'j', ':', 'u', '{', '|', '}', '~', 127, 128};
        f222 = 322500770;
        f215 = 95;
        f213 = 76068327;
        f216 = new byte[]{-94, -47, 24, -23, -28, 24, -1, -63, 19, 22, -31, 16, -35, 66, -98, -23, -24, 23, 81, -72, -5, -27, -30, -23, 26, 3, -63, 19, 22, -31, 16, -35, 66, -92, -28, 16, -32, 11, 26, -23, 82, -99, 16, 84, -71, 14, -24, 11, 56, -87, -32, -42, 110, -40, 112, -52, -33, -91, -103, -6, -122, -91, 52, -127, -120, -91, -126, -119, -126, -67, 36, -15, 28, -60, 44, 28, 113, 99, -61, -65, -64, -58, 22, -119, 85, 21, -63, 17, -66, -53, 28, -125, 108, -65, 25, -66, -23, -60, -123, -35, 117, -123, 42, 74, 126, -40, 127, -40, -44, -116, 21, 67, -115, -46, 22, 48, -38, -46, 24, 62, 126, -38, -118, -41, -44, -123, 28, 53, -40, -126, -41, -78, -91, -66, -82, 82, -91, 102, 4, 93, -90, 5, 1, -99, -7, -91, 102, -118, 110, -91, 4, 18, -6, -91, 92, -78, 78, -62, 3, 4, -22, 12, 64, -84, -10, 81, -84, 4, -11, 0, 68, -74, -12, -2, 2, -18, -1, 72, -76, -12, 0, 0, -3, -2, 60, -85, -2, -8, -3, 40, -59, 108, 10, -120, 28, 111, 13, 26, 120, 105, 115, 39, 27, 37, 25, 27, 25, 10, 91, 118, 29, 109, 27, 33, 119, 114, 40, 112, -39, 97, 114, 113, 120, 37, 109, 40, -91, 72, 10, 25, -91, 74, 70, 100, -91, -16, -11, -110, -88, -124, -123, 31, -111, 22, -125, -91, -31, -31, 119, -90, -24, -106, -21, -15};
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static synchronized void m247(Activity activity) {
        int i = f212 + 17;
        f217 = i % 128;
        int i2 = i % 2;
        if (activity != null) {
            m255(activity.getApplicationContext());
        }
        int i3 = f212 + 67;
        f217 = i3 % 128;
        if ((i3 % 2 == 0 ? '\r' : (char) 2) != '\r') {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x002d */
    /* JADX WARN: Code duplicated, block: B:25:0x0033 */
    /* JADX WARN: Code duplicated, block: B:27:0x0043 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static boolean m253(int i, int i2) {
        if (i >= 0) {
            int i3 = f212 + 33;
            f217 = i3 % 128;
            if ((i3 % 2 != 0 ? '+' : (char) 20) != 20) {
                int i4 = 76 / 0;
                if (i2 >= 0) {
                    if (i <= m249()) {
                        int i5 = f212 + 91;
                        f217 = i5 % 128;
                        int i6 = i5 % 2;
                        if (i2 <= m243()) {
                            return true;
                        }
                    }
                }
            } else {
                if (i2 >= 0) {
                    if (i <= m249()) {
                        int i7 = f212 + 91;
                        f217 = i7 % 128;
                        int i9 = i7 % 2;
                        if (i2 <= m243()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m254() {
        int i = f212 + 111;
        f217 = i % 128;
        int i2 = i % 2;
        String str = Build.VERSION.RELEASE;
        int i3 = f217 + 51;
        f212 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static JSONObject m259() {
        int i = f212 + 39;
        f217 = i % 128;
        if ((i % 2 != 0 ? 'B' : 'V') == 'B') {
            kc.m295(m240());
            throw null;
        }
        JSONObject jSONObjectM295 = kc.m295(m240());
        int i2 = f217 + 71;
        f212 = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 16 : 'a') == 'a') {
            return jSONObjectM295;
        }
        int i3 = 80 / 0;
        return jSONObjectM295;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static synchronized JSONObject m240() {
        int i = f217 + 107;
        f212 = i % 128;
        int i2 = i % 2;
        if (f218 == null) {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            f218 = jSONObjectJsonObjectInit;
            try {
                jSONObjectJsonObjectInit.put(m258((byte) ((-113) - TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL)), (short) (153 - AndroidCharacter.getMirror('0')), AndroidCharacter.getMirror('0') - 144, (-322500771) - TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) - 76068208).intern(), -1);
                f218.put(m257((byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 8), "q", TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0) + 1).intern(), -1);
                int i3 = f217 + 5;
                f212 = i3 % 128;
                int i4 = i3 % 2;
            } catch (JSONException unused) {
            }
        }
        return f218;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static JSONObject m241() {
        int i = f212 + 29;
        f217 = i % 128;
        if ((i % 2 != 0 ? 'S' : ':') == 'S') {
            kc.m295(m242());
            throw null;
        }
        JSONObject jSONObjectM295 = kc.m295(m242());
        int i2 = f212 + 113;
        f217 = i2 % 128;
        if ((i2 % 2 != 0 ? 'b' : 'Z') == 'Z') {
            return jSONObjectM295;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static synchronized JSONObject m242() {
        JSONObject jSONObject;
        int i = f217 + 67;
        int i2 = i % 128;
        f212 = i2;
        int i3 = i % 2;
        jSONObject = f220;
        int i4 = i2 + 101;
        f217 = i4 % 128;
        if ((i4 % 2 != 0 ? '\"' : 'X') == '\"') {
            throw null;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m248(Context context, JSONObject jSONObject) {
        String strIntern;
        boolean z;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(m258((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 57), (short) (Color.red(0) + 92), View.resolveSizeAndState(0, 0, 0) - 96, TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL) - 322500721, (-76068230) - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern());
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            jSONObject.put(m258((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) - 63), (short) (59 - (ViewConfiguration.getScrollBarSize() >> 8)), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 96, Drawable.resolveOpacity(0, 0) - 322500713, ExpandableListView.getPackedPositionChild(0L) - 76068217).intern(), memoryInfo.availMem / 1048576);
            jSONObject.put(m258((byte) ((-88) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (short) (MotionEvent.axisFromString(RootConfig.DEFAULT_URL) + 32), (-96) - ((Process.getThreadPriority(0) + 20) >> 6), Color.alpha(0) - 322500709, (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) - 76068218).intern(), memoryInfo.threshold / 1048576);
            if ((memoryInfo.lowMemory ? '7' : '`') == '7') {
                int i = f212 + 41;
                f217 = i % 128;
                if ((i % 2 != 0 ? (char) 5 : (char) 0) != 0) {
                    strIntern = m257((byte) (20 >> (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, 1.0f) > 2.0f ? 1 : (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, 1.0f) == 2.0f ? 0 : -1))), "¿¿\u0011\u0002", 5 / (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern();
                    z = memoryInfo.lowMemory;
                } else {
                    strIntern = m257((byte) ((PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 82), "¿¿\u0011\u0002", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3).intern();
                    z = memoryInfo.lowMemory;
                }
                jSONObject.put(strIntern, z);
            }
            jSONObject.put(m258((byte) (ImageFormat.getBitsPerPixel(0) - 63), (short) (62 - View.MeasureSpec.getSize(0)), (-96) - (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 322500705, ExpandableListView.getPackedPositionChild(0L) - 76068217).intern(), memoryInfo.totalMem / 1048576);
            int i2 = f212 + 123;
            f217 = i2 % 128;
            int i3 = i2 % 2;
        } catch (Throwable th) {
            String strIntern2 = m257((byte) (TextUtils.getCapsMode(RootConfig.DEFAULT_URL, 0, 0) + 41), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0) + 12).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m258((byte) ((-47) - Color.red(0)), (short) (19 - Drawable.resolveOpacity(0, 0)), (-96) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (-322500701) - TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0, 0), (-76068259) - TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0)).intern());
            sb.append(th.getLocalizedMessage());
            n.ｋ(strIntern2, sb.toString());
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int m249() {
        int i = f212 + 45;
        f217 = i % 128;
        int i2 = i % 2;
        int iOptInt = m259().optInt(m258((byte) (TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0) - 112), (short) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 105), (-95) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (-322500771) - MotionEvent.axisFromString(RootConfig.DEFAULT_URL), (-76068208) - Color.argb(0, 0, 0, 0)).intern());
        int i3 = f212 + 103;
        f217 = i3 % 128;
        if (i3 % 2 == 0) {
            return iOptInt;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069 */
    /* JADX WARN: Code duplicated, block: B:31:0x0076 */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static synchronized void m255(Context context) {
        Rect bounds;
        int i = f212 + 93;
        f217 = i % 128;
        try {
            if (!(i % 2 == 0)) {
                throw null;
            }
            if (context != null) {
                WindowManager windowManager = (WindowManager) context.getSystemService(m257((byte) (95 - TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 0)), "\u0000\u0002\u0007\b\u000b\u0002", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 7).intern());
                if (windowManager != null) {
                    int i2 = f212 + 121;
                    f217 = i2 % 128;
                    if (i2 % 2 == 0) {
                        if ((Build.VERSION.SDK_INT >= 30 ? 'M' : 'C') == 'M') {
                            try {
                                bounds = androidx.window.layout.b.a(windowManager).getBounds();
                                if (bounds != null) {
                                    m260(bounds.height(), bounds.width());
                                    return;
                                } else {
                                    int i3 = f217 + 105;
                                    f212 = i3 % 128;
                                    int i4 = i3 % 2;
                                }
                            } catch (Throwable th) {
                                n.ﻛ(m257((byte) ((ViewConfiguration.getTapTimeout() >> 16) + 41), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", View.MeasureSpec.makeMeasureSpec(0, 0) + 11).intern(), m258((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 16), (short) (MotionEvent.axisFromString(RootConfig.DEFAULT_URL) + 6), (-97) - TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0), 1935 - AndroidCharacter.getMirror('0'), TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0) - 76068257).intern(), th);
                            }
                        }
                    } else if (Build.VERSION.SDK_INT >= 43) {
                        try {
                            bounds = androidx.window.layout.b.a(windowManager).getBounds();
                            if (bounds != null) {
                                m260(bounds.height(), bounds.width());
                                return;
                            } else {
                                int i5 = f217 + 105;
                                f212 = i5 % 128;
                                int i6 = i5 % 2;
                            }
                        } catch (Throwable th2) {
                            n.ﻛ(m257((byte) ((ViewConfiguration.getTapTimeout() >> 16) + 41), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", View.MeasureSpec.makeMeasureSpec(0, 0) + 11).intern(), m258((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 16), (short) (MotionEvent.axisFromString(RootConfig.DEFAULT_URL) + 6), (-97) - TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0), 1935 - AndroidCharacter.getMirror('0'), TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0) - 76068257).intern(), th2);
                        }
                    }
                }
                Resources resources = context.getResources();
                if ((resources != null ? '\f' : 'G') != 'G') {
                    m251(resources.getDisplayMetrics());
                }
            }
        } catch (Throwable th3) {
            n.ﻛ(m257((byte) (41 - View.MeasureSpec.makeMeasureSpec(0, 0)), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", Drawable.resolveOpacity(0, 0) + 11).intern(), m257((byte) (22 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), "\u0010\u0011\u000e\n\u0011\f\u0000\u0007\f\u0017\u0001\u000f\u0013\u0007\f\u0018\u000f\u000b\u0002\u0001\u0014\r\u0015\u0016\u0015\u0004\u000e\u0011\u0005\u0007\u0005\f\u0016\u0011\u0006\u001a\u0017\u0011\t\u0007\u000f\u0001\u001f\u0013", (-16777172) - Color.rgb(0, 0, 0)).intern(), th3);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m260(int i, int i2) {
        if ((i > 0 ? (char) 23 : 'L') != 23) {
            return;
        }
        if ((i2 > 0 ? 'D' : (char) 5) != 'D') {
            return;
        }
        int i3 = f217 + 11;
        f212 = i3 % 128;
        int i4 = i3 % 2;
        try {
            JSONObject jSONObjectM240 = m240();
            jSONObjectM240.put(m258((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) - 113), (short) (KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL) + 105), (ViewConfiguration.getTouchSlop() >> 8) - 96, (-322500770) - (ViewConfiguration.getEdgeSlop() >> 16), (-76068208) - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), i2);
            jSONObjectM240.put(m257((byte) (9 - (ViewConfiguration.getTouchSlop() >> 8)), "q", View.combineMeasuredStates(0, 0) + 1).intern(), i);
            int i5 = f217 + 115;
            f212 = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            n.ﻛ(m257((byte) (41 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", 12 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), m257((byte) (69 - (Process.myPid() >> 22)), "\u0010\u0011\u000e\n\u0011\f\u0001\u0004¹¹\u0000\u0007\u0017\f\u0005\u0006\u000f\u0004\u0000\t\f\u0005\u0002\u0003ª", 24 - ExpandableListView.getPackedPositionChild(0L)).intern(), th);
        }
    }

    static {
        char c;
        m246();
        f218 = null;
        int i = f212 + 9;
        f217 = i % 128;
        if (i % 2 != 0) {
            c = '!';
        } else {
            c = 'P';
        }
        if (c != 'P') {
            int i2 = 62 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int m243() {
        int i = f212 + 9;
        f217 = i % 128;
        int i2 = i % 2;
        int iOptInt = m259().optInt(m257((byte) (8 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), "q", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
        int i3 = f217 + 19;
        f212 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return iOptInt;
        }
        int i4 = 40 / 0;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m250(Application application) {
        int i = f217;
        int i2 = i + 107;
        f212 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            int i3 = 59 / 0;
            if ((application != null ? (char) 4 : 'Y') != 4) {
                return;
            }
        } else if (application == null) {
            return;
        }
        int i4 = i + 37;
        f212 = i4 % 128;
        int i5 = i4 % 2;
        m255(application.getApplicationContext());
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m244(Context context, JSONObject jSONObject, boolean z) {
        int i = f212 + 15;
        f217 = i % 128;
        int i2 = i % 2;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m257((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 74), "\u0006\t¸¸\u0005\t\u0013\u0007\u0007\u0004\u000f\u0013", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 11).intern());
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m257((byte) (120 - Color.red(0)), "\u0016\u0001\t\u0007Ý", TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL) + 5).intern());
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            if (!(networkInfo == null)) {
                int i3 = f217 + 71;
                f212 = i3 % 128;
                int i4 = i3 % 2;
                jSONObject.put(m258((byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 49), (short) (114 - ((Process.getThreadPriority(0) + 20) >> 6)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 96, (-322500638) - Color.green(0), (-76068219) - ImageFormat.getBitsPerPixel(0)).intern(), networkInfo.getState());
                if ((networkInfo.getState() == NetworkInfo.State.CONNECTED ? '\n' : 'R') != 'R') {
                    int i5 = f217 + 21;
                    f212 = i5 % 128;
                    int i6 = i5 % 2;
                    jSONObject.put(m257((byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), "\u0019\u001b\u0013\u0019i", 5 - KeyEvent.normalizeMetaState(0)).intern(), networkInfo.getType());
                    jSONObject.put(m258((byte) (69 - (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))), (short) (83 - Color.green(0)), (-96) - KeyEvent.getDeadChar(0, 0), ((Process.getThreadPriority(0) + 20) >> 6) - 322500634, (-76068218) - TextUtils.getCapsMode(RootConfig.DEFAULT_URL, 0, 0)).intern(), networkInfo.getTypeName());
                    jSONObject.put(m258((byte) (TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0, 0) + 68), (short) ((-72) - (ViewConfiguration.getScrollDefaultDelay() >> 16)), View.resolveSize(0, 0) - 96, (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 322500630, (-76068218) - (Process.myPid() >> 22)).intern(), networkInfo.getSubtype());
                    jSONObject.put(m258((byte) (TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0') - 102), (short) ((-2) - (ViewConfiguration.getPressedStateDuration() >> 16)), (-96) - (ViewConfiguration.getScrollBarSize() >> 8), (-322500625) - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getTapTimeout() >> 16) - 76068218).intern(), networkInfo.getSubtypeName());
                    jSONObject.put(m257((byte) (120 - ExpandableListView.getPackedPositionType(0L)), "\u0019\u001b\u0007\t", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 4).intern(), telephonyManager.getNetworkOperator());
                    jSONObject.put(m258((byte) (5 - (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))), (short) (KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL) - 10), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 96, ((Process.getThreadPriority(0) + 20) >> 6) - 322500621, (-76068218) - TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 0)).intern(), telephonyManager.getNetworkOperatorName());
                    jSONObject.put(m257((byte) ((TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 1), "\u0019\u001bdd", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 4).intern(), telephonyManager.getNetworkCountryIso());
                    if (z) {
                        int i7 = f217 + 113;
                        f212 = i7 % 128;
                        int i9 = i7 % 2;
                        jSONObject.put(m257((byte) (View.combineMeasuredStates(0, 0) + 77), "\u0019\u001b\u0002\u0006", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 5).intern(), telephonyManager.getSimOperator());
                        jSONObject.put(m258((byte) (36 - (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))), (short) ((KeyEvent.getMaxKeyCode() >> 16) - 125), ((byte) KeyEvent.getModifierMetaStateMask()) - 95, TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 0) - 322500617, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 76068217).intern(), telephonyManager.getSimOperatorName());
                    }
                }
            }
        } catch (Throwable th) {
            n.ﻛ(m257((byte) (41 - View.resolveSize(0, 0)), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", 11 - Color.blue(0)).intern(), m258((byte) ((PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) - 127), (short) (TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0) - 123), (-96) - ((Process.getThreadPriority(0) + 20) >> 6), (-322500613) - Color.red(0), (KeyEvent.getMaxKeyCode() >> 16) - 76068258).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m261(Context context, JSONObject jSONObject) {
        int i = f217 + 113;
        f212 = i % 128;
        int i2 = i % 2;
        try {
            if ((jw.m221(context, m258((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + (-47)), (short) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + (-73)), (-96) - (ViewConfiguration.getFadingEdgeLength() >> 16), (-322500580) - (Process.myPid() >> 22), Color.red(0) + (-76068230)).intern()) ? zb.T : (char) 18) != 18) {
                int i3 = f217 + 113;
                f212 = i3 % 128;
                int i4 = i3 % 2;
                WifiInfo connectionInfo = ((WifiManager) context.getSystemService(m258((byte) (29 - ((Process.getThreadPriority(0) + 20) >> 6)), (short) ((-43) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 96, (Process.myPid() >> 22) - 322500544, (-76068208) - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())).getConnectionInfo();
                jSONObject.put(m258((byte) (TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0) - 5), (short) (TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0) - 79), (-95) - (ViewConfiguration.getScrollFriction() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (ViewConfiguration.getScrollFriction() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)), (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) - 322500540, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 76068208).intern(), connectionInfo.getSupplicantState());
                if (connectionInfo.getSupplicantState() != SupplicantState.COMPLETED) {
                    return;
                }
                int i5 = f212 + 105;
                f217 = i5 % 128;
                int i6 = i5 % 2;
                jSONObject.put(m258((byte) (ImageFormat.getBitsPerPixel(0) + 56), (short) (70 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) - 96, (-322500536) - Color.blue(0), (-92845424) - Color.rgb(0, 0, 0)).intern(), connectionInfo.getRssi());
                jSONObject.put(m257((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 85), "\u000b\u001d\u0001\u0012", (KeyEvent.getMaxKeyCode() >> 16) + 4).intern(), connectionInfo.getLinkSpeed());
            }
        } catch (Throwable th) {
            n.ﻛ(m257((byte) (41 - (ViewConfiguration.getPressedStateDuration() >> 16)), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 10).intern(), m257((byte) ((TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 81), "\u0010\u0011\u000e\n\u0011\f\u0013\b\r\u0007\f\u0018\u0017\u000b\u0005\u0013\u0005\r\u0000\u0007\u0014\u000b\f\u000e\u000b\u000e\u0004\t\u0000\tÅ", 31 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m251(DisplayMetrics displayMetrics) {
        int i = f212 + 67;
        f217 = i % 128;
        if (i % 2 != 0) {
            int i2 = 88 / 0;
            if (displayMetrics == null) {
                return;
            }
        } else {
            if ((displayMetrics != null ? ' ' : (char) 7) == 7) {
                return;
            }
        }
        m260(displayMetrics.heightPixels, displayMetrics.widthPixels);
        int i3 = f212 + 85;
        f217 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m252(JSONObject jSONObject) {
        int i = f212 + 117;
        f217 = i % 128;
        try {
            if (i % 2 == 0) {
                long totalRxBytes = TrafficStats.getTotalRxBytes();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if ((totalRxBytes != -1 ? 'L' : (char) 15) != 15) {
                    long totalRxBytes2 = TrafficStats.getTotalRxBytes();
                    jSONObject.put(m257((byte) (87 - View.resolveSize(0, 0)), "\u000b\u0000\u0001\u0012", 5 - (ViewConfiguration.getScrollFriction() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (ViewConfiguration.getScrollFriction() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))).intern(), Math.round((totalRxBytes2 - totalRxBytes) * (1000.0f / (jCurrentTimeMillis2 - jCurrentTimeMillis))));
                    jSONObject.put(m257((byte) (117 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), "\u000b\u0000\r\u001c", TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0) + 5).intern(), totalRxBytes2);
                }
                int i2 = f212 + 27;
                f217 = i2 % 128;
                int i3 = i2 % 2;
                return;
            }
            TrafficStats.getTotalRxBytes();
            System.currentTimeMillis();
            System.currentTimeMillis();
            throw null;
        } catch (Throwable th) {
            n.ﻛ(m257((byte) (Gravity.getAbsoluteGravity(0, 0) + 41), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 10).intern(), m258((byte) ((-87) - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (short) ((-45) - (ViewConfiguration.getScrollFriction() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (ViewConfiguration.getScrollFriction() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 96, TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 0) - 322500673, (ViewConfiguration.getScrollDefaultDelay() >> 16) - 76068258).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m256(JSONObject jSONObject) {
        int i = f212 + 9;
        f217 = i % 128;
        if (i % 2 == 0) {
            JSONObject jSONObjectM241 = m241();
            if (jSONObjectM241 != null) {
                kc.m287(jSONObject, jSONObjectM241);
            }
            int i2 = f212 + 123;
            f217 = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            } else {
                throw null;
            }
        }
        m241();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m262(Intent intent) {
        int intExtra;
        int intExtra2;
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        boolean z = true;
        if (intent != null) {
            try {
                if ((intent.hasExtra(m258((byte) ((Process.myPid() >> 22) + 77), (short) (TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL) + 46), View.resolveSize(0, 0) + (-96), (-322500532) - Color.blue(0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + (-76068216)).intern()) ? 'U' : '\t') != '\t') {
                    intExtra = intent.getIntExtra(m258((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 77), (short) (46 - Gravity.getAbsoluteGravity(0, 0)), View.MeasureSpec.getSize(0) - 96, (-322500532) - TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0), TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0') - 76068214).intern(), -1);
                    int i = f217 + 89;
                    f212 = i % 128;
                    int i2 = i % 2;
                } else {
                    intExtra = -1;
                }
                jSONObjectJsonObjectInit.put(m258((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 65), (short) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 37), (-96) - Color.green(0), (-322500524) - (ViewConfiguration.getScrollFriction() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (ViewConfiguration.getScrollFriction() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)), (-76068228) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), intExtra);
                if (!(intent.hasExtra(m257((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 41), "\u000f\u0002\t\u0004\u0095", 5 - (ViewConfiguration.getTapTimeout() >> 16)).intern()))) {
                    intExtra2 = -1;
                } else {
                    int i3 = f212 + 15;
                    f217 = i3 % 128;
                    int i4 = i3 % 2;
                    intExtra2 = intent.getIntExtra(m257((byte) (View.getDefaultSize(0, 0) + 41), "\u000f\u0002\t\u0004\u0095", TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL) + 5).intern(), -1);
                }
                if (!intent.hasExtra(m258((byte) (91 - TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0)), (short) ((-70) - (ViewConfiguration.getTouchSlop() >> 8)), View.MeasureSpec.makeMeasureSpec(0, 0) - 96, KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL) - 322500521, TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL) - 76068212).intern())) {
                    z = false;
                }
                jSONObjectJsonObjectInit.put(m257((byte) (8 - ImageFormat.getBitsPerPixel(0)), "\u0019\u000e\u0010\b", Drawable.resolveOpacity(0, 0) + 4).intern(), Math.round((intExtra2 * 100.0f) / (z ? intent.getIntExtra(m258((byte) (91 - Color.red(0)), (short) ((-70) - Color.green(0)), (-96) - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getScrollBarSize() >> 8) - 322500521, (-76068213) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), -1) : -1)));
            } catch (Throwable th) {
                String strIntern = m257((byte) (TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL) + 41), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r\u009c", AndroidCharacter.getMirror('0') - '%').intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m257((byte) (107 - TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0')), "\u0010\u0011\u000e\n\u0011\f\u0013\b\r\u0007\f\u0018\u000e\u001d\u0013\u000e\u000f\u0001\u000f\u0016\f\u000f\u0004\t\u0002\u000f\u0005\f\u000e\u0007\u000f\u001d\u0002\u0006\n\u0018\u008c", 37 - Color.blue(0)).intern());
                sb.append(th.getLocalizedMessage());
                n.ｋ(strIntern, sb.toString());
            }
        }
        m263(jSONObjectJsonObjectInit);
        int i5 = f212 + 115;
        f217 = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static synchronized void m263(JSONObject jSONObject) {
        int i = f212;
        int i2 = i + 21;
        f217 = i2 % 128;
        int i3 = i2 % 2;
        f220 = jSONObject;
        int i4 = i + 79;
        f217 = i4 % 128;
        if ((i4 % 2 != 0 ? (char) 22 : ']') != 22) {
            return;
        }
        int i5 = 72 / 0;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m257(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f219;
            char c = f221;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i9 = i.ﾒ;
                            cArr3[i9] = cArr2[i6];
                            cArr3[i9 + 1] = cArr2[i7];
                        } else {
                            int i10 = (i.ｋ * c) + i.ﮐ;
                            int i11 = (i.ﻐ * c) + i.ﱟ;
                            int i12 = i.ﾒ;
                            cArr3[i12] = cArr2[i10];
                            cArr3[i12 + 1] = cArr2[i11];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m258(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f215;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f216;
                if (bArr != null) {
                    i5 = (byte) (bArr[f222 + i2] + i4);
                } else {
                    i5 = (short) (f214[f222 + i2] + i4);
                }
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f222 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f213);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f216;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f214;
                        int i7 = k.ｋ;
                        k.ｋ = i7 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((short) (sArr[i7] + s)) ^ k.ﻐ));
                    }
                    sb.append(k.ﾇ);
                    k.ﻛ = k.ﾇ;
                    k.ﾒ++;
                }
            }
            string = sb.toString();
        }
        return string;
    }
}
