package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ja {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f71 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f72 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f73 = 113;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final String f74;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final String f75;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final int f76;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final je f77;

    public interface d {
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        void m133(List<jd> list);
    }

    public interface e {
        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        void m134(int i);
    }

    public ja(String str, String str2, je jeVar) {
        this(str, str2, jeVar, (byte) 0);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m108(ja jaVar) {
        int i = f71 + 3;
        f72 = i % 128;
        int i2 = i % 2;
        String strM116 = jaVar.m116();
        int i3 = f71 + 69;
        f72 = i3 % 128;
        int i4 = i3 % 2;
        return strM116;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ je m110(ja jaVar) {
        int i = f72;
        int i2 = i + 117;
        f71 = i2 % 128;
        int i3 = i2 % 2;
        je jeVar = jaVar.f77;
        int i4 = i + 73;
        f71 = i4 % 128;
        int i5 = i4 % 2;
        return jeVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ int m111(ja jaVar) {
        int i = f71;
        int i2 = i + 17;
        f72 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = i + 105;
        f72 = i4 % 128;
        int i5 = i4 % 2;
        return 10000;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static jd m115(JSONObject jSONObject) {
        jd jdVar = new jd(jSONObject);
        int i = f71 + 55;
        f72 = i % 128;
        int i2 = i % 2;
        return jdVar;
    }

    private ja(String str, String str2, je jeVar, byte b) {
        this.f75 = str2;
        this.f76 = 10000;
        this.f74 = str;
        this.f77 = jeVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m109(ja jaVar, jd jdVar) {
        int i = f72 + 27;
        f71 = i % 128;
        int i2 = i % 2;
        String strM114 = jaVar.m114(jdVar);
        int i3 = f71 + 59;
        f72 = i3 % 128;
        int i4 = i3 % 2;
        return strM114;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m113(ja jaVar, String str) {
        int i = f71 + 89;
        f72 = i % 128;
        int i2 = i % 2;
        String strM117 = jaVar.m117(str);
        int i3 = f72 + 67;
        f71 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 1 : 'A') != 1) {
            return strM117;
        }
        int i4 = 84 / 0;
        return strM117;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String m117(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f75);
        sb.append(str);
        String string = sb.toString();
        int i = f71 + 51;
        f72 = i % 128;
        int i2 = i % 2;
        return string;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m121(final jd jdVar) {
        je.m148().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m125() {
                ja.m110(ja.this).m161(ja.m109(ja.this, jdVar));
            }
        });
        int i = f71 + 23;
        f72 = i % 128;
        if ((i % 2 != 0 ? '\n' : 'K') == 'K') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String m114(jd jdVar) {
        int i = f71 + 17;
        f72 = i % 128;
        char c = i % 2 != 0 ? (char) 28 : '&';
        String strM146 = jdVar.m146();
        if (c == 28) {
            m117(strM146);
            throw null;
        }
        String strM117 = m117(strM146);
        int i2 = f72 + 123;
        f71 = i2 % 128;
        int i3 = i2 % 2;
        return strM117;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String m116() {
        StringBuilder sb = new StringBuilder();
        sb.append(m112(5 - TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 13, 203 - TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL), "\u0007\r\u000bￆￎ￩\u0007\t\u000e\u000b\ufff9\u001a\u0015\u0018", false).intern());
        sb.append(this.f74);
        sb.append(m112((ViewConfiguration.getFadingEdgeLength() >> 16) + 1, 1 - (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 153, "\u0000", true).intern());
        String string = sb.toString();
        int i = f71 + 109;
        f72 = i % 128;
        if ((i % 2 != 0 ? (char) 25 : 'F') != 25) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m118(final int i, final d dVar) {
        je.m148().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.4

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f98 = 1;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int[] f99 = {2114469033, -701801935, 1139412422, 1117300153, -1083517301, 546845775, 2121995300, -1722557606, -1026288556, 655273921, -1152333528, -249166585, 1027513480, 118010114, -185438119, 955159485, -892202635, 4139106};

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f100;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m129(Throwable th) {
                super.ﻐ(th);
                s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.4.3
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m132() {
                        dVar.m133(new ArrayList());
                    }
                });
                int i2 = f100 + 41;
                f98 = i2 % 128;
                if (i2 % 2 != 0) {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m130() {
                final ArrayList arrayList = new ArrayList();
                for (String str : ja.m110(ja.this).m160(ja.m113(ja.this, m128(new int[]{1151739420, 1201243436}, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1).intern()), i).values()) {
                    try {
                        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
                        arrayList.add(new jd(jSONObjectJsonObjectInit.getJSONObject(m128(new int[]{-2039094168, 713968856, -293446750, 243139766}, TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0') + 9).intern()), jSONObjectJsonObjectInit.optString(m128(new int[]{942557588, -911721130}, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 3).intern())));
                    } catch (Exception unused) {
                        String strM108 = ja.m108(ja.this);
                        String strIntern = m128(new int[]{321531419, -953259377, -28936939, 768449305, 824790181, -530358991}, 12 - TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0)).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m128(new int[]{-177340433, 1389150828, 1787241840, -1690170208, 436999526, -261860651, -997025699, -1343535973, -845402261, 951623830, -1697902839, 555541639, -1444894826, -1528441724, 1440912641, 672812732, -1039438322, 2136976290, -815342212, 847001957, -1228559492, 1227931435}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 44).intern());
                        sb.append(str);
                        n.ｋ(strM108, strIntern, sb.toString(), true);
                    }
                }
                s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.4.1
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m131() {
                        dVar.m133(arrayList);
                    }
                });
                int i2 = f98 + 77;
                f100 = i2 % 128;
                if ((i2 % 2 != 0 ? '+' : '1') != '1') {
                    int i3 = 94 / 0;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m128(int[] iArr, int i2) {
                String str;
                synchronized (com.ironsource.adqualitysdk.sdk.i.d.ﾇ) {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f99.clone();
                    com.ironsource.adqualitysdk.sdk.i.d.ﻛ = 0;
                    while (true) {
                        int i3 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                        if (i3 < iArr.length) {
                            int i4 = iArr[i3];
                            char c = (char) (i4 >> 16);
                            cArr[0] = c;
                            char c2 = (char) i4;
                            cArr[1] = c2;
                            char c3 = (char) (iArr[i3 + 1] >> 16);
                            cArr[2] = c3;
                            char c4 = (char) iArr[i3 + 1];
                            cArr[3] = c4;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ = (c << 16) + c2;
                            com.ironsource.adqualitysdk.sdk.i.d.ｋ = (c3 << 16) + c4;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ(iArr2);
                            for (int i5 = 0; i5 < 16; i5++) {
                                int i6 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ ^ iArr2[i5];
                                com.ironsource.adqualitysdk.sdk.i.d.ﾒ = i6;
                                com.ironsource.adqualitysdk.sdk.i.d.ｋ = com.ironsource.adqualitysdk.sdk.i.d.ｋ(i6) ^ com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                                int i7 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                                com.ironsource.adqualitysdk.sdk.i.d.ﾒ = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                                com.ironsource.adqualitysdk.sdk.i.d.ｋ = i7;
                            }
                            int i9 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                            com.ironsource.adqualitysdk.sdk.i.d.ｋ = i9;
                            com.ironsource.adqualitysdk.sdk.i.d.ｋ = i9 ^ iArr2[16];
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ ^= iArr2[17];
                            int i10 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                            int i11 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                            cArr[0] = (char) (i11 >>> 16);
                            cArr[1] = (char) i11;
                            int i12 = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                            cArr[2] = (char) (i12 >>> 16);
                            cArr[3] = (char) i12;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ(iArr2);
                            int i13 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                            cArr2[i13 << 1] = cArr[0];
                            cArr2[(i13 << 1) + 1] = cArr[1];
                            cArr2[(i13 << 1) + 2] = cArr[2];
                            cArr2[(i13 << 1) + 3] = cArr[3];
                            com.ironsource.adqualitysdk.sdk.i.d.ﻛ = i13 + 2;
                        } else {
                            str = new String(cArr2, 0, i2);
                        }
                    }
                }
                return str;
            }
        });
        int i2 = f72 + 93;
        f71 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m120(final jd jdVar, final it itVar) {
        boolean z;
        je.m148().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.3

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f91 = 1;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f92;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static char[] f93 = {'*', 63028, 33228, 6560, 37265, 10618, 41318, 14623, 45294, 18645, 49340, 22676, 53324, 'T', 30642, 61405, 26621, 57160, 22315, 53103, 18134, 48818, 14027, 44768, 9855, 40472, 5713, 36237, 1448, 32135, 62734, 28020, 58697, 23917, 54422, 19612, 50405, 15364, 46117, 11350, 41887, 7103, 37847, 2988, 33549, 64293, 29539, 60116, 25256, 56007, 21232, 51836, 16985, 47730, 12672, 43425, 8701, 39180, 1516, 29204, 60024, 25161, 55982, 21123, 51924, 17273, 47888, 13159, 43841, 9108, 39924, 5065, 34937};

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static long f94 = 6598787220456372186L;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m126(int i, int i2, char c) {
                String str;
                synchronized (a.ﻛ) {
                    char[] cArr = new char[i];
                    a.ｋ = 0;
                    while (true) {
                        int i3 = a.ｋ;
                        if (i3 < i) {
                            cArr[i3] = (char) ((((long) f93[i2 + i3]) ^ (((long) i3) * f94)) ^ ((long) c));
                            a.ｋ = i3 + 1;
                        } else {
                            str = new String(cArr);
                        }
                    }
                }
                return str;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m127() {
                if (ja.m110(ja.this).m153(ja.m113(ja.this, m126(-TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0'), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + (-1), (char) ((ViewConfiguration.getScrollFriction() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (ViewConfiguration.getScrollFriction() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + (-1))).intern())) <= ja.m111(ja.this)) {
                    int i = f92 + 115;
                    f91 = i % 128;
                    if (i % 2 == 0) {
                        TextUtils.isEmpty(ja.m109(ja.this, jdVar));
                        try {
                            throw null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    String strM109 = ja.m109(ja.this, jdVar);
                    if ((TextUtils.isEmpty(strM109) ? ')' : 'E') == ')') {
                        int i2 = f92 + 77;
                        f91 = i2 % 128;
                        int i3 = i2 % 2;
                        n.ｋ(ja.m108(ja.this), m126(11 - Process.getGidForName(RootConfig.DEFAULT_URL), 1 - View.combineMeasuredStates(0, 0), (char) (63095 - Gravity.getAbsoluteGravity(0, 0))).intern(), m126(45 - (ViewConfiguration.getKeyRepeatDelay() >> 16), KeyEvent.normalizeMetaState(0) + 13, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), true);
                        int i4 = f91 + 31;
                        f92 = i4 % 128;
                        if (i4 % 2 != 0) {
                            int i5 = 83 / 0;
                            return;
                        }
                        return;
                    }
                    try {
                        String string = jdVar.m145().toString();
                        int i6 = f91 + 13;
                        f92 = i6 % 128;
                        int i7 = i6 % 2;
                        n.ﻛ(ja.m108(ja.this), m126(12 - (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)), KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL) + 1, (char) (ExpandableListView.getPackedPositionGroup(0L) + 63095)).intern(), m126((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 15, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 58, (char) (1455 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)))).intern(), string, true);
                        ja.m110(ja.this).m162(strM109, string);
                    } catch (JSONException unused) {
                        return;
                    }
                }
                it itVar2 = itVar;
                if ((itVar2 != null ? 'P' : '4') != 'P') {
                    return;
                }
                int i9 = f92 + 67;
                f91 = i9 % 128;
                int i10 = i9 % 2;
                s.ｋ(itVar2);
            }
        });
        int i = f71 + 123;
        f72 = i % 128;
        if (i % 2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m112(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f73);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i9 = b.ｋ;
                    if (i9 >= i2) {
                        break;
                    }
                    cArr4[i9] = cArr2[(i2 - i9) - 1];
                    b.ｋ = i9 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m119(final e eVar) {
        je.m148().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.1

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static short[] f78 = null;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static byte[] f79 = {0};

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f80 = 0;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f81 = 1;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f82 = 38;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f83 = -1441564111;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f84 = -2012364511;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m123() {
                final int iM153 = ja.m110(ja.this).m153(ja.m113(ja.this, m122((byte) ((-65) - TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0)), (short) KeyEvent.normalizeMetaState(0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 38, 2012364511 - (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)), 1441564153 - (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))).intern()));
                s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.1.1
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m124() {
                        eVar.m134(iM153);
                    }
                });
                int i = f80 + 119;
                f81 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m122(byte b, short s, int i, int i2, int i3) {
                String string;
                synchronized (k.ﮐ) {
                    StringBuilder sb = new StringBuilder();
                    int i4 = f82;
                    int i5 = i + i4;
                    boolean z = i5 == -1;
                    if (z) {
                        byte[] bArr = f79;
                        if (bArr != null) {
                            i5 = (byte) (bArr[f84 + i2] + i4);
                        } else {
                            i5 = (short) (f78[f84 + i2] + i4);
                        }
                    }
                    if (i5 > 0) {
                        k.ｋ = ((i2 + i5) - 2) + f84 + (z ? 1 : 0);
                        k.ﻐ = b;
                        char c = (char) (i3 + f83);
                        k.ﾇ = c;
                        sb.append(c);
                        k.ﻛ = k.ﾇ;
                        k.ﾒ = 1;
                        while (k.ﾒ < i5) {
                            byte[] bArr2 = f79;
                            if (bArr2 != null) {
                                int i6 = k.ｋ;
                                k.ｋ = i6 - 1;
                                k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                            } else {
                                short[] sArr = f78;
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
        });
        int i = f71 + 19;
        f72 = i % 128;
        int i2 = i % 2;
    }
}
