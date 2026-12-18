package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class N3 {
    public static String c;
    public static JSONObject f;
    public static Integer g;
    public static Float h;
    public static final O3 a = new O3(0, 2.0f, 0);
    public static final M3 b = new M3(0, 0);
    public static float d = -1.0f;
    public static boolean e = true;
    public static final boolean i = E3.a.F();

    public static String a() {
        Display displayA;
        Context contextD = Kb.d();
        if (contextD == null || (displayA = a(contextD)) == null) {
            return "0x0";
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append('x');
        sb.append(i3);
        return sb.toString();
    }

    public static float b() {
        Display displayA;
        if (d == -1.0f) {
            Context contextD = Kb.d();
            if (contextD == null || (displayA = a(contextD)) == null) {
                return 2.0f;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayA.getMetrics(displayMetrics);
            float f2 = displayMetrics.density;
            if (f2 == 0.0f) {
                return 2.0f;
            }
            d = f2;
        }
        return d;
    }

    public static HashMap c() {
        HashMap map = new HashMap();
        try {
            map.put("d-device-screen-density", String.valueOf(b()));
            O3 o3D = d();
            StringBuilder sb = new StringBuilder();
            sb.append(o3D.a);
            sb.append('X');
            sb.append(o3D.b);
            map.put("d-device-screen-size", sb.toString());
            map.put("d-density-dependent-screen-size", a());
            map.put("d-orientation", String.valueOf((int) g()));
            Float f2 = h;
            map.put("d-textsize", String.valueOf(f2 != null ? f2.floatValue() : 37.0f));
        } catch (Exception unused) {
            wh.p.f("N3", "TAG");
        }
        return map;
    }

    public static String e() {
        String string = null;
        if (e) {
            return null;
        }
        String str = c;
        if (str != null) {
            return str;
        }
        Context contextD = Kb.d();
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = e6.b;
            e6 e6VarA = d6.a(contextD, "display_info_store");
            wh.p.g("gesture_margin", "key");
            string = e6VarA.a.getString("gesture_margin", null);
        }
        c = string;
        return string;
    }

    public static O3 d() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return a;
        }
        Display displayA = a(contextD);
        if (displayA == null) {
            return a;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        return new O3((int) (displayMetrics.widthPixels / f2), f2, (int) (displayMetrics.heightPixels / f2));
    }

    public static Integer f() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return null;
        }
        int i2 = Settings.Secure.getInt(contextD.getContentResolver(), "navigation_mode", -1);
        if (i2 != 0 && i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            return 1;
        }
        return 0;
    }

    public static byte g() {
        Display displayA;
        int rotation;
        Context contextD = Kb.d();
        if (contextD == null || (displayA = a(contextD)) == null || (rotation = displayA.getRotation()) == 0) {
            return (byte) 1;
        }
        if (rotation == 1) {
            return (byte) 3;
        }
        if (rotation == 2) {
            return (byte) 2;
        }
        if (rotation != 3) {
            wh.p.f("N3", "TAG");
            return (byte) 1;
        }
        return (byte) 4;
    }

    public static O3 h() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return a;
        }
        Display displayA = a(contextD);
        if (displayA == null) {
            return a;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getRealMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        return new O3((int) (displayMetrics.widthPixels / f2), f2, (int) (displayMetrics.heightPixels / f2));
    }

    public static final void b(Context context) {
        Window window;
        WindowInsets rootWindowInsets;
        if (e || !(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return;
        }
        a(rootWindowInsets, context);
    }

    public static void a(WindowInsets windowInsets, Context context) {
        wh.p.g(windowInsets, "insets");
        if (e) {
            return;
        }
        Kb.a(new z6.p1(windowInsets, context));
    }

    public static Display a(Context context) {
        if (E3.a.E()) {
            Object systemService = context.getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager != null) {
                return displayManager.getDisplay(0);
            }
            return null;
        }
        Object systemService2 = context.getSystemService("window");
        WindowManager windowManager = systemService2 instanceof WindowManager ? (WindowManager) systemService2 : null;
        if (windowManager != null) {
            return windowManager.getDefaultDisplay();
        }
        return null;
    }

    public static final void b(WindowInsets windowInsets, Context context) {
        wh.p.g(windowInsets, "$insets");
        try {
            String string = androidx.core.view.r1.a(windowInsets).toString();
            wh.p.f(string, "toString(...)");
            String[] strArr = (String[]) new Regex("Insets").split(string, 0).toArray(new String[0]);
            StringBuffer stringBuffer = new StringBuffer();
            if (strArr.length > 1) {
                String[] strArr2 = (String[]) new Regex(",").split(new Regex("[^0-9,=a-zA-Z]*").replace(strArr[1], ""), 0).toArray(new String[0]);
                stringBuffer.append("{");
                int length = strArr2.length;
                for (int i2 = 0; i2 < length; i2++) {
                    String[] strArr3 = (String[]) new Regex("=").split(strArr2[i2], 0).toArray(new String[0]);
                    if (strArr3.length == 2) {
                        stringBuffer.append('\"' + strArr3[0] + '\"');
                        stringBuffer.append(":");
                        stringBuffer.append(y2.b(((float) Integer.parseInt(strArr3[1])) / b()));
                        if (i2 < strArr2.length - 1) {
                            stringBuffer.append(", ");
                        }
                    }
                }
                stringBuffer.append("}");
            }
            if (stringBuffer.length() > 0) {
                c = stringBuffer.toString();
                ConcurrentHashMap concurrentHashMap = e6.b;
                wh.p.d(context);
                e6.a(d6.a(context, "display_info_store"), "gesture_margin", stringBuffer.toString(), false, 4, null);
            }
        } catch (Exception unused) {
            wh.p.f("N3", "TAG");
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049 */
    /* JADX WARN: Code duplicated, block: B:27:0x0051 */
    public static int a(WindowInsets windowInsets) {
        wh.p.g(windowInsets, "insets");
        int i2 = 1;
        if (E3.a.z()) {
            I9 i9A = J9.a(g());
            Insets insetsA = androidx.core.view.x1.a(windowInsets, WindowInsetsCompat.Type.systemGestures());
            wh.p.f(insetsA, "getInsets(...)");
            int iOrdinal = i9A.ordinal();
            if (iOrdinal == 0) {
                if (insetsA.left == 0 && insetsA.right == 0) {
                    i2 = 0;
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        if (insetsA.right == 0 && insetsA.bottom == 0) {
                            i2 = 0;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (insetsA.left == 0) {
                    i2 = 0;
                }
            } else if (insetsA.left == 0 && insetsA.bottom == 0) {
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        wh.p.f("N3", "TAG");
        return i2;
    }

    public static void a(LinkedHashMap linkedHashMap) {
        wh.p.g(linkedHashMap, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        Kb.a(new z6.n1(linkedHashMap, contextD));
    }

    public static final void a(Map map, Context context) throws JSONException {
        wh.p.g(map, "$value");
        wh.p.g(context, "$context");
        wh.p.f("N3", "TAG");
        Objects.toString(map);
        if (f == null) {
            f = new JSONObject();
        }
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            JSONObject jSONObject = f;
            if (jSONObject != null) {
                jSONObject.put(String.valueOf(iIntValue), map.get(Integer.valueOf(iIntValue)));
            }
        }
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6 e6VarA = d6.a(context, "display_info_store");
        JSONObject jSONObject2 = f;
        e6.a(e6VarA, "safe_area", jSONObject2 != null ? jSONObject2.toString() : null, false, 4, null);
    }

    public static void a(Integer num) {
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        Kb.a(new z6.o1(num, contextD));
    }

    public static final void a(Integer num, Context context) {
        wh.p.g(context, "$context");
        wh.p.f("N3", "TAG");
        g = num;
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6.a(d6.a(context, "display_info_store"), "nav_bar_type", num != null ? num.intValue() : -1, false, 4, null);
    }
}
