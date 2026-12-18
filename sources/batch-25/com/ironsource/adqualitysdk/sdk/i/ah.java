package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class ah {

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f55 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f56 = 5;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f57;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private int f60;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private long f61;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Boolean f62 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private long f63;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private long f64;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private long f65;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char[] f59 = {'T', 'i', 'm', 'e', 's', 't', 'a', 'p', 'S', 'y', 'n', 'c', 'h', 'r', 'o', 'z', 'E', ' ', 'g', 'v', 'd', 'u', 'U', 'V', 'W'};

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static long f58 = -5009144474268521418L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m55(JSONObject jSONObject) {
        if (!jSONObject.has(m62("욉웼藙ꦛ䄌ᤏㅎ", TextUtils.indexOf((CharSequence) "", '0') + 1).intern())) {
            int i = f57 + 31;
            f55 = i % 128;
            int i2 = i % 2;
            if (!jSONObject.has(m62("ꙍ\ua639ﬁ흄\u206a硩ᠧ", View.MeasureSpec.getMode(0)).intern())) {
                int i3 = f55 + 1;
                f57 = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ long m56(ah ahVar, long j) {
        int i = f57 + 37;
        int i2 = i % 128;
        f55 = i2;
        int i3 = i % 2;
        ahVar.f65 = j;
        int i4 = i2 + 71;
        f57 = i4 % 128;
        if (i4 % 2 == 0) {
            return j;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ long m58(ah ahVar, long j) {
        int i = f57;
        int i2 = i + 33;
        f55 = i2 % 128;
        int i3 = i2 % 2;
        ahVar.f64 = j;
        int i4 = i + 9;
        f55 = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ long m60(ah ahVar) {
        int i = f57 + 45;
        int i2 = i % 128;
        f55 = i2;
        int i3 = i % 2;
        long j = ahVar.f65;
        int i4 = i2 + 59;
        f57 = i4 % 128;
        if ((i4 % 2 != 0 ? (char) 15 : 'W') != 15) {
            return j;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ long m64(ah ahVar) {
        int i = f57 + 31;
        int i2 = i % 128;
        f55 = i2;
        int i3 = i % 2;
        long j = ahVar.f63;
        int i4 = i2 + 97;
        f57 = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0076 */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m57(JSONObject jSONObject) {
        boolean z;
        long jOptLong;
        int i = f57 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f55 = i % 128;
        int i2 = i % 2;
        try {
            if (jSONObject.optInt(m54((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 58), "\u0000\u0002\u009e", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2).intern(), 1) == this.f60) {
                long jOptLong2 = jSONObject.optLong(m54((byte) (27 - ExpandableListView.getPackedPositionType(0L)), "\u0014\u0006", View.getDefaultSize(0, 0) + 2).intern()) + this.f61;
                jSONObject.put(m62("욉웼藙ꦛ䄌ᤏㅎ", View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), this.f61);
                z = true;
                jOptLong = jOptLong2;
            } else {
                if (!(m67(jSONObject))) {
                    jOptLong = jSONObject.optLong(m54((byte) (ExpandableListView.getPackedPositionGroup(0L) + 32), "\u0000\n\u0093", 4 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern()) + this.f64;
                    jSONObject.put(m62("ꙍ\ua639ﬁ흄\u206a硩ᠧ", ViewConfiguration.getMaximumFlingVelocity() >> 16).intern(), this.f64);
                    z = false;
                } else {
                    long jOptLong3 = jSONObject.optLong(m54((byte) (27 - ExpandableListView.getPackedPositionType(0L)), "\u0014\u0006", View.getDefaultSize(0, 0) + 2).intern()) + this.f61;
                    jSONObject.put(m62("욉웼藙ꦛ䄌ᤏㅎ", View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), this.f61);
                    z = true;
                    jOptLong = jOptLong3;
                }
            }
            jSONObject.put(ik.ﱟ, jOptLong);
            if ((!this.f62.booleanValue() ? (char) 3 : '>') != '>') {
                int i3 = f55 + 69;
                f57 = i3 % 128;
                int i4 = i3 % 2;
                jSONObject.put(m54((byte) (47 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), "\t\u0000¡", 3 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), false);
            }
            m66(jSONObject, z);
            m63(jSONObject, z);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ Boolean m59(ah ahVar, Boolean bool) {
        int i = f55;
        int i2 = i + 85;
        f57 = i2 % 128;
        int i3 = i2 % 2;
        ahVar.f62 = bool;
        int i4 = i + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f57 = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ long m61(ah ahVar, long j) {
        int i = f55;
        int i2 = i + 23;
        f57 = i2 % 128;
        int i3 = i2 % 2;
        ahVar.f61 = j;
        int i4 = i + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f57 = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ long m65(ah ahVar, long j) {
        int i = f57 + 49;
        f55 = i % 128;
        boolean z = i % 2 != 0;
        ahVar.f63 = j;
        if (z) {
            return j;
        }
        throw null;
    }

    public ah(int i) {
        this.f60 = i;
        as.m218().mo246(new at() { // from class: com.ironsource.adqualitysdk.sdk.i.ah.5

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f66 = 0;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f69 = 1;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static char[] f68 = {3172, 23914, 44603, 65484, 18575, 39355, 60259, 13368, 34264, 54952, 10167, 29039, 49719, 5071, 31880, 52642, 8046, 26682, 47580, 2716, 23486, 'E', 20801, 41492, 62454, 17598, 38367, 59227, 14347, 35256, 55980, 11163, 32069, 52752, 8190, 28836, 49562, 4880, 25616, 46579, 1723, 22410, 43338, 64016, 19381, 40124, 60818, 16195, 36868, 57831, 12979, 33691, 54592, 9744};

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static long f67 = 2545255649113166131L;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static String m69(int i2, int i3, char c) {
                String str;
                synchronized (a.ﻛ) {
                    char[] cArr = new char[i2];
                    a.ｋ = 0;
                    while (true) {
                        int i4 = a.ｋ;
                        if (i4 < i2) {
                            cArr[i4] = (char) ((((long) f68[i3 + i4]) ^ (((long) i4) * f67)) ^ ((long) c));
                            a.ｋ = i4 + 1;
                        } else {
                            str = new String(cArr);
                        }
                    }
                }
                return str;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0040 */
            /* JADX WARN: Code duplicated, block: B:16:0x0095 */
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m70() {
                ar arVarMo232;
                long jM209;
                int i2 = f66 + 75;
                f69 = i2 % 128;
                if (!(i2 % 2 == 0)) {
                    arVarMo232 = as.m218().mo232();
                    jM209 = arVarMo232.m209();
                    if ((jM209 == 0 ? '\\' : '0') != '0') {
                        int i3 = f66 + 7;
                        f69 = i3 % 128;
                        int i4 = i3 % 2;
                        ah.m59(ah.this, Boolean.FALSE);
                        jM209 = arVarMo232.m211();
                        kb.ﾇ(m69(21 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0), (char) (View.MeasureSpec.getMode(0) + 3120)).intern(), m69((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 33, 21 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), null, false);
                    } else {
                        ah.m59(ah.this, Boolean.TRUE);
                    }
                } else {
                    arVarMo232 = as.m218().mo232();
                    jM209 = arVarMo232.m209();
                    if (jM209 == 1) {
                        int i5 = f66 + 7;
                        f69 = i5 % 128;
                        int i6 = i5 % 2;
                        ah.m59(ah.this, Boolean.FALSE);
                        jM209 = arVarMo232.m211();
                        kb.ﾇ(m69(21 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0), (char) (View.MeasureSpec.getMode(0) + 3120)).intern(), m69((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 33, 21 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), null, false);
                    } else {
                        ah.m59(ah.this, Boolean.TRUE);
                    }
                }
                ah.m56(ah.this, arVarMo232.m208());
                ah.m65(ah.this, arVarMo232.m211());
                ah ahVar = ah.this;
                ah.m61(ahVar, jM209 - ah.m60(ahVar));
                ah ahVar2 = ah.this;
                ah.m58(ahVar2, jM209 - ah.m64(ahVar2));
            }
        });
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m66(JSONObject jSONObject, boolean z) {
        long jOptLong;
        long j;
        long jOptLong2;
        int i = f55 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f57 = i % 128;
        int i2 = i % 2;
        if (jSONObject.has(m54((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + R$styleable.AppCompatTheme_textAppearancePopupMenuHeader), "\u0000\tÝ", KeyEvent.keyCodeFromString("") + 3).intern())) {
            if (z) {
                int i3 = f55 + 37;
                f57 = i3 % 128;
                if ((i3 % 2 != 0 ? (char) 31 : '$') != 31) {
                    jOptLong = jSONObject.optLong(m62("溜滯훶蝹쌇鬟뻅", Color.alpha(0)).intern());
                    j = this.f61;
                    jOptLong2 = jOptLong + j;
                } else {
                    jOptLong2 = jSONObject.optLong(m62("溜滯훶蝹쌇鬟뻅", Color.alpha(1)).intern()) % this.f61;
                }
            } else {
                jOptLong = jSONObject.optLong(m54((byte) (View.resolveSize(0, 0) + R$styleable.AppCompatTheme_textAppearancePopupMenuHeader), "\u0000\tÝ", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 3).intern());
                j = this.f64;
                jOptLong2 = jOptLong + j;
            }
            try {
                jSONObject.put(m54((byte) (106 - (ViewConfiguration.getScrollBarSize() >> 8)), "\u0000\tÝ", Color.red(0) + 3).intern(), jOptLong2);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004b */
    /* JADX WARN: Code duplicated, block: B:25:0x004d */
    /* JADX WARN: Code duplicated, block: B:27:0x0050 */
    /* JADX WARN: Code duplicated, block: B:28:0x0051 */
    /* JADX WARN: Code duplicated, block: B:42:0x003c */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m68(JSONObject jSONObject) {
        int i;
        boolean z;
        int i2 = f57 + 13;
        f55 = i2 % 128;
        int i3 = i2 % 2;
        if (!(m55(jSONObject))) {
            int i4 = f57 + 81;
            f55 = i4 % 128;
            if ((i4 % 2 == 0 ? '?' : '-') != '?') {
                if (this.f62 != null) {
                    try {
                        m57(jSONObject);
                        i = f55 + 53;
                        f57 = i % 128;
                        if (i % 2 != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            return true;
                        }
                        int i5 = 95 / 0;
                        return true;
                    } catch (Exception e) {
                        kb.ﾇ(m54((byte) (33 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0000\t\u0007\u0001\b\t\u0005\u000e\f\r\u000e\n\u000b\u0000\u0012\u0000\u0092", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 21).intern(), m54((byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + R$styleable.AppCompatTheme_viewInflaterClass), "\u0012\u000b\u000e\n\f\u0012\t\u000e\u000b\f\r\u000e\n\u000b\u0000\u0010\u0000\u000b\u0013\u0012\u0004\u0012\u0000\rè", 25 - KeyEvent.keyCodeFromString("")).intern(), e, false);
                    }
                }
            } else {
                int i6 = 44 / 0;
                if (this.f62 != null) {
                    try {
                        m57(jSONObject);
                        i = f55 + 53;
                        f57 = i % 128;
                        if (i % 2 != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            return true;
                        }
                        int i7 = 95 / 0;
                        return true;
                    } catch (Exception e2) {
                        kb.ﾇ(m54((byte) (33 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0000\t\u0007\u0001\b\t\u0005\u000e\f\r\u000e\n\u000b\u0000\u0012\u0000\u0092", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 21).intern(), m54((byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + R$styleable.AppCompatTheme_viewInflaterClass), "\u0012\u000b\u000e\n\f\u0012\t\u000e\u000b\f\r\u000e\n\u000b\u0000\u0010\u0000\u000b\u0013\u0012\u0004\u0012\u0000\rè", 25 - KeyEvent.keyCodeFromString("")).intern(), e2, false);
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m54(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f59;
            char c = f56;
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
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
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
    private boolean m67(JSONObject jSONObject) {
        int i = f55 + 99;
        f57 = i % 128;
        int i2 = i % 2;
        if (!(Math.abs((this.f63 - this.f65) - (jSONObject.optLong(m54((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 32), "\u0000\n\u0093", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 4).intern()) - jSONObject.optLong(m54((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 27), "\u0014\u0006", TextUtils.indexOf((CharSequence) "", '0') + 3).intern()))) <= 10)) {
            return false;
        }
        int i3 = f55 + 55;
        f57 = i3 % 128;
        return (i3 % 2 != 0 ? 'Y' : (char) 2) != 'Y';
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m63(JSONObject jSONObject, boolean z) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(m62("ἶ\u1f5a⃰ಧ\uf3c1\ue85dꯞ沋꾺퇆ꋯ妒绮", ViewConfiguration.getJumpTapTimeout() >> 16).intern());
            if (jSONObjectOptJSONObject != null) {
                Long lValueOf = null;
                if (z) {
                    long jOptLong = jSONObjectOptJSONObject.optLong(m54((byte) (16 - KeyEvent.getDeadChar(0, 0)), "\u0085", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern());
                    if ((jOptLong > 0 ? 'S' : '3') != '3') {
                        lValueOf = Long.valueOf(jOptLong + this.f61);
                    }
                } else {
                    long jOptLong2 = jSONObjectOptJSONObject.optLong(m62("嶛巯梠夣跡", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
                    if (jOptLong2 > 0) {
                        int i = f55 + 75;
                        f57 = i % 128;
                        lValueOf = i % 2 == 0 ? Long.valueOf(jOptLong2 + this.f64) : Long.valueOf(jOptLong2 / this.f64);
                    }
                }
                if (lValueOf != null) {
                    int i2 = f55 + 93;
                    f57 = i2 % 128;
                    jSONObjectOptJSONObject.put(((i2 % 2 != 0 ? 'R' : (char) 28) != 28 ? m62("嶛巯梠夣跡", ViewConfiguration.getScrollBarSize() << 59) : m62("嶛巯梠夣跡", ViewConfiguration.getScrollBarSize() >> 8)).intern(), lValueOf);
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m62(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f58, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f58));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }
}
