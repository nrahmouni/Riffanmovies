package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class kc {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f234 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f235 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f233 = {49311, 51258, 53730, 55983, 57968, 60173, 62676, 64925, 34118, 33948, 35863, 38355, 40578, 42587, 44885, 45255, 47516, 49493, 51756, 54245, 58540, 60541, 62780, 65279, 1978, 3897, 4303, 6546, 8514, 10759, 34682, 36806, 38402, 40264, 42448, 44170, 45897, 47646, 49879, 51625, 53368, 59173, 61408, 63217, 'x', 'y', 32518, 40222, 42795, 44960, 46692, 48437, 34284, 36066, 37733, 39480, 58091, 59795, 61506, 50963, 53200, 54917, 56582, 9222, 11471, 13153, 14882, 718, 2481, 4215, 26405, 28642, 30446, 32088, 17413, 19669, 21392};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f232 = 6625329886171302076L;

    public interface b<T> {
        /* JADX INFO: renamed from: ｋ */
        T mo303(JSONArray jSONArray, int i);
    }

    public interface c<T> {
        /* JADX INFO: renamed from: ﻛ */
        T mo302(JSONObject jSONObject, String str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static JSONObject m284(JSONObject jSONObject, boolean z) {
        int i = f234 + 61;
        f235 = i % 128;
        if ((i % 2 == 0 ? 'K' : 'J') != 'J') {
            throw null;
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(jSONObject.toString());
                if (!(!z)) {
                    int i2 = f234 + 9;
                    f235 = i2 % 128;
                    int i3 = i2 % 2;
                    jSONObjectJsonObjectInit.remove(ik.ﱟ);
                }
                int i4 = f235 + 99;
                f234 = i4 % 128;
                int i5 = i4 % 2;
                return jSONObjectJsonObjectInit;
            } catch (JSONException unused) {
            }
        }
        return IronSourceVideoBridge.jsonObjectInit();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<String> m289(JSONArray jSONArray) {
        if ((jSONArray == null ? (char) 27 : '1') != '1') {
            int i = f235 + 121;
            f234 = i % 128;
            int i2 = i % 2;
            return null;
        }
        List<String> listM297 = m297(jSONArray);
        int i3 = f235 + 83;
        f234 = i3 % 128;
        int i4 = i3 % 2;
        return listM297;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static JSONObject m295(JSONObject jSONObject) {
        int i = f235 + 57;
        f234 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM284 = m284(jSONObject, false);
        int i3 = f235 + 27;
        f234 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 11 : '2') == '2') {
            return jSONObjectM284;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m299(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if ((jSONObject != null ? ';' : '\'') != '\'' && jSONObject2 != null) {
            int i = f234 + 39;
            f235 = i % 128;
            int i2 = i % 2;
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject.put(next, jSONObject2.opt(next));
                } catch (JSONException unused) {
                }
            }
            if (z) {
                int i3 = f235 + 109;
                f234 = i3 % 128;
                if (i3 % 2 != 0) {
                    jSONObject.remove(ik.ﱟ);
                    throw null;
                }
                jSONObject.remove(ik.ﱟ);
            }
        }
        int i4 = f235 + 75;
        f234 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0052 */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m301(JSONObject jSONObject, int i, List<String> list) {
        int i2 = f234 + 69;
        f235 = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                jSONObject.names();
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            JSONArray jSONArrayNames = jSONObject.names();
            if (!(jSONArrayNames != null)) {
                return;
            }
            for (int i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                int i4 = f235 + 17;
                f234 = i4 % 128;
                if (i4 % 2 != 0) {
                    jSONArrayNames.optString(i3);
                    try {
                        throw null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                String strOptString = jSONArrayNames.optString(i3);
                if ((list != null ? '\'' : 'Q') != 'Q') {
                    int i5 = f235 + 25;
                    f234 = i5 % 128;
                    int i6 = i5 % 2;
                    if (!list.contains(strOptString)) {
                        m291(jSONObject, strOptString, i);
                    }
                } else {
                    m291(jSONObject, strOptString, i);
                }
            }
        } catch (JSONException e) {
            n.ﻛ(m288(TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0) + 10, ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) (ExpandableListView.getPackedPositionChild(0L) + 49366)).intern(), m288((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 20, 9 - View.resolveSize(0, 0), (char) (TextUtils.getCapsMode(RootConfig.DEFAULT_URL, 0, 0) + 34009)).intern(), e);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<String> m290(JSONObject jSONObject, String str, List<String> list) {
        int i = f234 + 105;
        f235 = i % 128;
        int i2 = i % 2;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            return m289(jSONArrayOptJSONArray);
        }
        int i3 = f235 + 61;
        f234 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004b */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static <T> List<T> m292(JSONArray jSONArray, b<T> bVar) {
        T tMo303;
        int i = f234 + 69;
        f235 = i % 128;
        if (!(i % 2 != 0)) {
            throw null;
        }
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= jSONArray.length()) {
                return arrayList;
            }
            int i3 = f234 + 1;
            f235 = i3 % 128;
            if (i3 % 2 == 0) {
                tMo303 = bVar.mo303(jSONArray, i2);
                int i4 = 77 / 0;
                if (tMo303 != null) {
                    arrayList.add(tMo303);
                }
            } else {
                tMo303 = bVar.mo303(jSONArray, i2);
                if (!(tMo303 == null)) {
                    arrayList.add(tMo303);
                }
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m291(JSONObject jSONObject, String str, int i) throws JSONException {
        int i2 = f234 + 121;
        f235 = i2 % 128;
        int i3 = i2 % 2;
        String strM296 = m296(jSONObject.opt(str), i);
        if (!(strM296 == null)) {
            if (strM296.equals(RootConfig.DEFAULT_URL)) {
                int i4 = f235 + 39;
                f234 = i4 % 128;
                int i5 = i4 % 2;
                strM296 = null;
            }
            jSONObject.put(str, strM296);
        }
        int i6 = f234 + 41;
        f235 = i6 % 128;
        if ((i6 % 2 == 0 ? '\b' : '*') != '\b') {
            return;
        }
        int i7 = 98 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static <T> List<T> m297(JSONArray jSONArray) {
        List<T> listM292 = m292(jSONArray, new b<T>() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.4
            @Override // com.ironsource.adqualitysdk.sdk.i.kc.b
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final T mo303(JSONArray jSONArray2, int i) {
                return (T) jSONArray2.opt(i);
            }
        });
        int i = f234 + 39;
        f235 = i % 128;
        if (!(i % 2 == 0)) {
            return listM292;
        }
        int i2 = 35 / 0;
        return listM292;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m298(JSONObject jSONObject, int i) {
        int i2 = f235 + 111;
        f234 = i2 % 128;
        boolean z = i2 % 2 != 0;
        m301(jSONObject, i, null);
        if (z) {
            throw null;
        }
        int i3 = f234 + 15;
        f235 = i3 % 128;
        if ((i3 % 2 == 0 ? '4' : '@') == '@') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m287(JSONObject jSONObject, JSONObject jSONObject2) {
        int i = f235 + 33;
        f234 = i % 128;
        int i2 = i % 2;
        m299(jSONObject, jSONObject2, false);
        int i3 = f235 + 41;
        f234 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            int i4 = 63 / 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0026 */
    /* JADX WARN: Code duplicated, block: B:19:0x002d */
    /* JADX WARN: Code duplicated, block: B:21:0x0033 */
    /* JADX WARN: Code duplicated, block: B:22:0x0035 */
    /* JADX WARN: Code duplicated, block: B:24:0x0039 */
    /* JADX WARN: Code duplicated, block: B:26:0x003d */
    /* JADX WARN: Code duplicated, block: B:27:0x003f */
    /* JADX WARN: Code duplicated, block: B:29:0x0042 */
    /* JADX WARN: Code duplicated, block: B:31:0x004c */
    /* JADX WARN: Code duplicated, block: B:32:0x004e */
    /* JADX WARN: Code duplicated, block: B:34:0x0051 */
    /* JADX WARN: Code duplicated, block: B:40:0x005f */
    /* JADX WARN: Code duplicated, block: B:44:0x009f */
    /* JADX WARN: Code duplicated, block: B:51:? */
    /* JADX WARN: Code duplicated, block: B:52:? */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m296(Object obj, int i) throws JSONException {
        char c2;
        boolean z;
        int i2;
        boolean z2;
        String str;
        int i3 = f235 + 45;
        int i4 = i3 % 128;
        f234 = i4;
        if (!(i3 % 2 == 0)) {
            int i5 = 33 / 0;
            if (!(!(obj instanceof JSONObject))) {
                m298((JSONObject) obj, i);
            } else {
                if (obj instanceof JSONArray) {
                    c2 = 'A';
                } else {
                    c2 = 'F';
                }
                if (c2 != 'A') {
                    if (obj instanceof String) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        i2 = i4 + 17;
                        f235 = i2 % 128;
                        if (i2 % 2 == 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            str = (String) obj;
                            int i6 = 36 / 0;
                            if (str.length() <= i) {
                                return str;
                            }
                        } else {
                            str = (String) obj;
                            if (str.length() <= i) {
                                return str;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(str.substring(0, i));
                        sb.append(m288(((byte) KeyEvent.getModifierMetaStateMask()) + 15, TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0) + 30, (char) (34645 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern());
                        return sb.toString();
                    }
                } else {
                    m285((JSONArray) obj, i);
                }
            }
        } else if (obj instanceof JSONObject) {
            m298((JSONObject) obj, i);
        } else {
            if (obj instanceof JSONArray) {
                c2 = 'A';
            } else {
                c2 = 'F';
            }
            if (c2 != 'A') {
                if (obj instanceof String) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    i2 = i4 + 17;
                    f235 = i2 % 128;
                    if (i2 % 2 == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        str = (String) obj;
                        int i7 = 36 / 0;
                        if (str.length() <= i) {
                            return str;
                        }
                    } else {
                        str = (String) obj;
                        if (str.length() <= i) {
                            return str;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.substring(0, i));
                    sb2.append(m288(((byte) KeyEvent.getModifierMetaStateMask()) + 15, TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0) + 30, (char) (34645 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern());
                    return sb2.toString();
                }
            } else {
                m285((JSONArray) obj, i);
            }
        }
        int i9 = f234 + 91;
        f235 = i9 % 128;
        int i10 = i9 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m285(JSONArray jSONArray, int i) throws JSONException {
        int i2 = f235 + 31;
        f234 = i2 % 128;
        int i3 = i2 % 2;
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            int i5 = f234 + 47;
            f235 = i5 % 128;
            int i6 = i5 % 2;
            m286(jSONArray, i4, i);
        }
        int i7 = f234 + 19;
        f235 = i7 % 128;
        if ((i7 % 2 == 0 ? '\r' : '%') != '%') {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m288(int i, int i2, char c2) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f233[i2 + i3]) ^ (((long) i3) * f232)) ^ ((long) c2));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m286(JSONArray jSONArray, int i, int i2) throws JSONException {
        String strM296 = m296(jSONArray.opt(i), i2);
        if (strM296 == null) {
            return;
        }
        int i3 = f234 + 93;
        f235 = i3 % 128;
        int i4 = i3 % 2;
        jSONArray.put(i, strM296);
        if (i4 == 0) {
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        } else {
            int i5 = f235 + 23;
            f234 = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static <T> Map<String, T> m293(JSONObject jSONObject, c<T> cVar) {
        int i = f235 + 91;
        f234 = i % 128;
        int i2 = i % 2;
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        int i3 = f234 + 39;
        f235 = i3 % 128;
        int i4 = i3 % 2;
        while (true) {
            if (!itKeys.hasNext()) {
                return map;
            }
            int i5 = f235 + 49;
            f234 = i5 % 128;
            int i6 = i5 % 2;
            String next = itKeys.next();
            map.put(next, cVar.mo302(jSONObject, next));
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Map<String, String> m300(JSONObject jSONObject) {
        Map<String, String> mapM293 = m293(jSONObject, new c<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.1
            @Override // com.ironsource.adqualitysdk.sdk.i.kc.c
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ String mo302(JSONObject jSONObject2, String str) {
                return jSONObject2.optString(str, null);
            }
        });
        int i = f235 + 19;
        f234 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        return mapM293;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static JSONObject m294(int i, int i2, long j, long j2) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            if (j <= -1) {
                jSONObjectJsonObjectInit.put(m288((AudioTrack.getMinVolume() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (AudioTrack.getMinVolume() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 1, 44 - ExpandableListView.getPackedPositionType(0L), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)))).intern(), -1);
                jSONObjectJsonObjectInit.put(m288(1 - (ViewConfiguration.getDoubleTapTimeout() >> 16), KeyEvent.normalizeMetaState(0) + 45, (char) Color.red(0)).intern(), -1);
                jSONObjectJsonObjectInit.put(m288(1 - (ViewConfiguration.getFadingEdgeLength() >> 16), 46 - (ViewConfiguration.getTouchSlop() >> 8), (char) (View.resolveSizeAndState(0, 0, 0) + 32626)).intern(), -1);
                jSONObjectJsonObjectInit.put(m288(1 - Color.red(0), 48 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (40299 - ExpandableListView.getPackedPositionType(0L))).intern(), -1);
                int i3 = f235 + 19;
                f234 = i3 % 128;
                int i4 = i3 % 2;
            } else {
                int i5 = f234 + 63;
                f235 = i5 % 128;
                int i6 = i5 % 2;
                jSONObjectJsonObjectInit.put(m288((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 44 - TextUtils.getCapsMode(RootConfig.DEFAULT_URL, 0, 0), (char) ((-1) - TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0))).intern(), i);
                jSONObjectJsonObjectInit.put(m288(1 - TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL), TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0') + 46, (char) (TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0) + 1)).intern(), i2);
                jSONObjectJsonObjectInit.put(m288(Color.green(0) + 1, 46 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0) + 32627)).intern(), j);
                jSONObjectJsonObjectInit.put(m288(1 - (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 47, (char) (40298 - MotionEvent.axisFromString(RootConfig.DEFAULT_URL))).intern(), j2);
            }
        } catch (JSONException e) {
            n.ﻛ(m288(ImageFormat.getBitsPerPixel(0) + 10, TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL), (char) (TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0) + 49366)).intern(), m288(29 - TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0), 48 - View.MeasureSpec.getSize(0), (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 42862)).intern(), e);
        }
        return jSONObjectJsonObjectInit;
    }
}
