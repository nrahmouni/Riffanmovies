package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.AnyThread;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ae extends jr {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f15 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f17 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private int f19;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private int f20;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private int f21;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Handler f22;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f23;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char[] f16 = {'0', 'j', 'q', 'p', 'Y', 'W', 'g', 'f', 'r', 'v', 'n', 'f', 'k', '\\', ']', 'm', 'i', 'q', ']', 'V', 'i', 'i', 'k', 'h', 208, 208, 127, 254, 247, 'w', 239, 234, 225, 'R', 168, 175, 171, '7', 'G', 'B', 'm', 'm', 'i', 'q', 'l', 'k', 'r', 'p', 'p', 'I', '@', 'b', 'd', 'f', 'k', 'j', 'C', 'F', 'f', 'j', 's', 'q', 'r', 'l', 'e', 'D', 'J'};

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int[] f18 = {-1775547570, 1813934593, 1637258599, -904922357, 84575895, -302187843, 281493292, -1462392017, 401982253, 1694198887, 172949857, -1996040061, -658238262, -685119123, 235142022, 1371329026, 203992488, 14372833};

    public interface b {
        void onEventGenerated(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private int m26() {
        int i = this.f19;
        if (i != 0) {
            return i;
        }
        int i2 = f15;
        int i3 = i2 + 93;
        f17 = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 27;
        f17 = i5 % 128;
        int i6 = i5 % 2;
        return 1;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ int m28(ae aeVar) {
        int i = f15 + 77;
        int i2 = i % 128;
        f17 = i2;
        int i3 = i % 2;
        int i4 = aeVar.f21;
        int i5 = i2 + 69;
        f15 = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ int m30(ae aeVar) {
        int i;
        int i2;
        int i3 = f17 + 7;
        f15 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 17 : 'M') != 17) {
            i = aeVar.f21;
            i2 = i + 1;
        } else {
            i = aeVar.f21;
            i2 = i >>> 0;
        }
        aeVar.f21 = i2;
        return i;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ int m25(ae aeVar) {
        int i;
        int i2;
        int i3 = f15;
        int i4 = i3 + 27;
        f17 = i4 % 128;
        if ((i4 % 2 == 0 ? '`' : (char) 23) != '`') {
            i = aeVar.f19;
            i2 = i + 1;
        } else {
            i = aeVar.f19;
            i2 = i % 0;
        }
        aeVar.f19 = i2;
        int i5 = i3 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f17 = i5 % 128;
        if (i5 % 2 != 0) {
            return i;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m31(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f18.clone();
            d.ﻛ = 0;
            while (true) {
                int i2 = d.ﻛ;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    char c = (char) (i3 >> 16);
                    cArr[0] = c;
                    char c2 = (char) i3;
                    cArr[1] = c2;
                    char c3 = (char) (iArr[i2 + 1] >> 16);
                    cArr[2] = c3;
                    char c4 = (char) iArr[i2 + 1];
                    cArr[3] = c4;
                    d.ﾒ = (c << 16) + c2;
                    d.ｋ = (c3 << 16) + c4;
                    d.ﾒ(iArr2);
                    for (int i4 = 0; i4 < 16; i4++) {
                        int i5 = d.ﾒ ^ iArr2[i4];
                        d.ﾒ = i5;
                        d.ｋ = d.ｋ(i5) ^ d.ｋ;
                        int i6 = d.ﾒ;
                        d.ﾒ = d.ｋ;
                        d.ｋ = i6;
                    }
                    int i7 = d.ﾒ;
                    d.ﾒ = d.ｋ;
                    d.ｋ = i7;
                    d.ｋ = i7 ^ iArr2[16];
                    d.ﾒ ^= iArr2[17];
                    int i8 = d.ﻛ;
                    int i9 = d.ﾒ;
                    cArr[0] = (char) (i9 >>> 16);
                    cArr[1] = (char) i9;
                    int i10 = d.ｋ;
                    cArr[2] = (char) (i10 >>> 16);
                    cArr[3] = (char) i10;
                    d.ﾒ(iArr2);
                    int i11 = d.ﻛ;
                    cArr2[i11 << 1] = cArr[0];
                    cArr2[(i11 << 1) + 1] = cArr[1];
                    cArr2[(i11 << 1) + 2] = cArr[2];
                    cArr2[(i11 << 1) + 3] = cArr[3];
                    d.ﻛ = i11 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m34(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final boolean z, final b bVar) {
        this.f22.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.2

            /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
            private static short[] f24 = null;

            /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
            private static int f25 = 1;

            /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
            private static int f26 = 0;

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f27 = 119;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f28 = 1481966248;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f29 = -272795983;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static byte[] f30 = {66, 81, -83, 65, 84, -84, 64, 78, -78, 84, -81, -68, 111, -101, 100, -113, 104, 98, -97, -99, 98, 98, -113, -98, -114, -122, 120, -118, 122, -124, -117, 110, 125, 0, 0, 0, 0, 0, 0};

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m35(byte b2, short s, int i, int i2, int i3) {
                String string;
                synchronized (k.ﮐ) {
                    StringBuilder sb = new StringBuilder();
                    int i4 = f27;
                    int i5 = i + i4;
                    boolean z2 = i5 == -1;
                    if (z2) {
                        byte[] bArr = f30;
                        i5 = bArr != null ? (byte) (bArr[f29 + i2] + i4) : (short) (f24[f29 + i2] + i4);
                    }
                    if (i5 > 0) {
                        k.ｋ = ((i2 + i5) - 2) + f29 + (z2 ? 1 : 0);
                        k.ﻐ = b2;
                        char c = (char) (i3 + f28);
                        k.ﾇ = c;
                        sb.append(c);
                        k.ﻛ = k.ﾇ;
                        k.ﾒ = 1;
                        while (k.ﾒ < i5) {
                            byte[] bArr2 = f30;
                            if (bArr2 != null) {
                                int i6 = k.ｋ;
                                k.ｋ = i6 - 1;
                                k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                            } else {
                                short[] sArr = f24;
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

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m36() throws Exception {
                int i = f25 + 5;
                f26 = i % 128;
                int i2 = i % 2;
                if ((str.equals(m35((byte) (64 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (short) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + (-1)), KeyEvent.normalizeMetaState(0) + (-106), TextUtils.lastIndexOf("", '0') + 272795984, (-1481966133) - MotionEvent.axisFromString("")).intern()) ? '+' : 'B') != 'B') {
                    ae.m25(ae.this);
                }
                int iM28 = ae.m28(ae.this);
                ae.m30(ae.this);
                JSONObject jSONObject3 = kc.ｋ(jSONObject);
                jSONObject3.put(m35((byte) (ImageFormat.getBitsPerPixel(0) - 104), (short) View.resolveSizeAndState(0, 0, 0), (-115) - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 272795995 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), Gravity.getAbsoluteGravity(0, 0) - 1481966138).intern(), str);
                jSONObject3.put(m35((byte) ((KeyEvent.getMaxKeyCode() >> 16) - 122), (short) ((-1) - MotionEvent.axisFromString("")), View.resolveSize(0, 0) - 117, 272795998 - Color.blue(0), TextUtils.indexOf("", "", 0, 0) - 1481966147).intern(), iM28);
                String strIntern = m35((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 96), (short) (ViewConfiguration.getDoubleTapTimeout() >> 16), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 111, 272795998 - ExpandableListView.getPackedPositionChild(0L), (-1498743348) - Color.rgb(0, 0, 0)).intern();
                JSONObject jSONObject4 = jSONObject2;
                if (jSONObject4 != null) {
                    int i3 = f26 + 89;
                    f25 = i3 % 128;
                    int i4 = i3 % 2;
                    strIntern = jSONObject4.optString(ik.ｋ);
                    String str2 = ik.ᖭ;
                    jSONObject3.put(str2, jSONObject2.optString(str2, null));
                }
                if ((TextUtils.isEmpty(strIntern) ? 'Q' : '\'') != '\'') {
                    strIntern = m35((byte) (TextUtils.getOffsetAfter("", 0) + R$styleable.AppCompatTheme_windowFixedHeightMinor), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), TextUtils.getOffsetAfter("", 0) - 115, 272796007 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.lastIndexOf("", '0', 0, 0) - 1481966137).intern();
                }
                jSONObject3.put(ik.ﾇ, strIntern);
                if ((!jSONObject3.has(ik.ﾒ) ? (char) 11 : (char) 4) != 4) {
                    jSONObject3.put(ik.ﾒ, strIntern);
                    int i5 = f26 + 93;
                    f25 = i5 % 128;
                    int i6 = i5 % 2;
                }
                final JSONObject jSONObject5 = ae.this.ﻛ(jSONObject3, z, true, str.equals(m35((byte) ((-127) - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), (short) ((Process.getThreadPriority(0) + 20) >> 6), (-112) - TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 272796009, (-1481966132) - KeyEvent.getDeadChar(0, 0)).intern()));
                s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.2.2
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m37() {
                        bVar.onEventGenerated(jSONObject5);
                    }
                });
            }
        });
        int i = f15 + 89;
        f17 = i % 128;
        int i2 = i % 2;
    }

    public ae(Context context, ao aoVar, int i, String str, long j) {
        super(context, aoVar, j);
        this.f20 = i;
        this.f19 = 0;
        this.f21 = 1;
        this.f23 = str;
        HandlerThread handlerThread = new HandlerThread(m27(false, new int[]{0, 23, 0, 4}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern());
        handlerThread.start();
        this.f22 = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private synchronized void m29(JSONObject jSONObject) {
        int i = f17 + 79;
        f15 = i % 128;
        int i2 = i % 2;
        ig igVar = jg.ﻛ().ﻐ();
        try {
            jSONObject.put(m31(new int[]{1881426697, -1246825777, 1152286980, -2120030735, 1584954684, 1092498528}, 9 - KeyEvent.keyCodeFromString("")).intern(), kc.ｋ(igVar.ﾒ(), igVar.ﻐ(), igVar.ﾇ(), igVar.ｋ()));
            int i3 = f15 + 79;
            f17 = i3 % 128;
            int i4 = i3 % 2;
        } catch (JSONException e) {
            n.ﻛ(m27(false, new int[]{0, 23, 0, 4}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern(), m27(false, new int[]{37, 30, 0, 7}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000").intern(), e);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m33(final JSONArray jSONArray, final boolean z, final b bVar) {
        this.f22.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.5

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f39 = 1;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static boolean f40 = true;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f41 = 248;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static boolean f42 = true;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f43;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static char[] f44 = {349, 366, 358, 364, 363, 313, 345, 356, 369, 353, 347, 317, 319, 362, 359, 280, 351, 325};

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m39() throws Exception {
                int i = f39 + 33;
                f43 = i % 128;
                int i2 = i % 2;
                final JSONObject jSONObject = ae.this.ﻛ(null, z, false, false);
                try {
                    jSONObject.put(m38(null, null, 128 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "\u0085\u0084\u0083\u0081\u0082\u0081").intern(), jSONArray);
                } catch (JSONException e) {
                    n.ﻛ(m38(null, null, 127 - KeyEvent.keyCodeFromString(""), "\u008e\u008f\u0084\u0087\u008e\u0081\u0083\u0081\u008d\u0084\u0083\u0081\u0082\u008c\u0085\u008b\u008a\u0084\u0089\u0088\u0087\u0083\u0086").intern(), m38(null, null, Color.argb(0, 0, 0, 0) + 127, "\u0087\u0084\u0081\u0092\u0084\u0083\u0081\u0082\u0081\u0090\u0091\u0083\u008a\u0084\u0087\u0081\u008e\u008b\u0090\u008e\u008f\u008e\u008e\u008c").intern(), e);
                }
                s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.5.1
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m40() {
                        bVar.onEventGenerated(jSONObject);
                    }
                });
                int i3 = f43 + R$styleable.AppCompatTheme_windowActionModeOverlay;
                f39 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m38(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
                Object bytes = str2;
                if (str2 != null) {
                    bytes = str2.getBytes("ISO-8859-1");
                }
                byte[] bArr = (byte[]) bytes;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (o.ｋ) {
                    char[] cArr2 = f44;
                    int i2 = f41;
                    if (f42) {
                        int length = bArr.length;
                        o.ﾇ = length;
                        char[] cArr3 = new char[length];
                        o.ﾒ = 0;
                        while (o.ﾒ < o.ﾇ) {
                            int i3 = o.ﾒ;
                            int i4 = o.ﾇ - 1;
                            int i5 = o.ﾒ;
                            cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                            o.ﾒ = i5 + 1;
                        }
                        return new String(cArr3);
                    }
                    if (f40) {
                        int length2 = cArr.length;
                        o.ﾇ = length2;
                        char[] cArr4 = new char[length2];
                        o.ﾒ = 0;
                        while (o.ﾒ < o.ﾇ) {
                            int i6 = o.ﾒ;
                            int i7 = o.ﾇ - 1;
                            int i8 = o.ﾒ;
                            cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                            o.ﾒ = i8 + 1;
                        }
                        return new String(cArr4);
                    }
                    int length3 = iArr.length;
                    o.ﾇ = length3;
                    char[] cArr5 = new char[length3];
                    o.ﾒ = 0;
                    while (o.ﾒ < o.ﾇ) {
                        int i9 = o.ﾒ;
                        int i10 = o.ﾇ - 1;
                        int i11 = o.ﾒ;
                        cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                        o.ﾒ = i11 + 1;
                    }
                    return new String(cArr5);
                }
            }
        });
        int i = f17 + R$styleable.AppCompatTheme_switchStyle;
        f15 = i % 128;
        if ((i % 2 != 0 ? (char) 14 : 'C') != 14) {
        } else {
            throw null;
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final JSONObject m32(JSONObject jSONObject, boolean z, boolean z2, boolean z3) throws JSONException {
        long j;
        long j2;
        synchronized (this) {
            j = ju.ﾇ();
            j2 = ju.ｋ();
        }
        JSONObject jSONObject2 = super.ﻛ(jSONObject, z, z2, z3);
        try {
            long jOptLong = jSONObject2.optLong(ik.ﱟ);
            jSONObject2.remove(ik.ﱟ);
            if (jOptLong != 0) {
                long j3 = j2 - (j - jOptLong);
                jSONObject2.put(m27(true, new int[]{23, 3, 93, 0}, "\u0000\u0001\u0001").intern(), j);
                jSONObject2.put(m31(new int[]{-688261995, -2133399678}, 3 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), j2);
                j = jOptLong;
                j2 = j3;
            }
            jSONObject2.put(m27(true, new int[]{26, 3, 139, 3}, "\u0000\u0001\u0000").intern(), j);
            jSONObject2.put(m31(new int[]{-453316355, -1513630756}, TextUtils.lastIndexOf("", '0', 0) + 3).intern(), j2);
            jSONObject2.put(m27(false, new int[]{29, 4, R$styleable.AppCompatTheme_windowFixedWidthMinor, 0}, "\u0000\u0000\u0000\u0001").intern(), this.f23);
            jSONObject2.put(m31(new int[]{780141435, -1976720724}, 2 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), this.f20);
            jSONObject2.put(m31(new int[]{1092876006, 914032371}, 3 - TextUtils.indexOf("", "", 0)).intern(), m26());
            if (as.m218().mo220()) {
                jSONObject2.put(m27(true, new int[]{33, 4, 64, 0}, "\u0000\u0000\u0001\u0000").intern(), true);
            }
            ap apVarMo230 = as.m218().mo230();
            if (apVarMo230 != null) {
                String strM203 = apVarMo230.m203();
                if (!TextUtils.isEmpty(strM203)) {
                    jSONObject2.put(m31(new int[]{-416082115, -1912498526}, 2 - TextUtils.lastIndexOf("", '0', 0)).intern(), strM203);
                }
            }
            if (z2) {
                m29(jSONObject2);
            }
        } catch (JSONException e) {
            n.ﻛ(m27(false, new int[]{0, 23, 0, 4}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern(), m31(new int[]{-1048044710, -315042332, 1867122777, -1528357297, -2052038045, -991913034, -1752676282, -1434972918, -1506674057, -588642044, -1623435471, 1955719307}, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 24).intern(), e);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m27(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f16, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }
}
