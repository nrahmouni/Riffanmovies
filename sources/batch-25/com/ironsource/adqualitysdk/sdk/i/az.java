package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.leaf.library.R$styleable;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class az {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f310 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f311 = 1;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static short[] f312 = null;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f313 = 75;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f314 = 1499730711;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f315 = 12;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static byte[] f316 = {17, 31, -20, -1, 3, -17, -6, 5, -1, -20, 24, 31, 31, -27, -23, 20, -12, 12, -10, -27, 57, 52, 56, -46, 55, -41, 45, -41, -60, -46, -40, 45, 44, -42, 44, 57, -58, 60, 47, 85, 70, -96, 87, 84, -85, -92, -85, -81, 65, -69, -88, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f317 = 1515977941;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Set<in> f318 = new HashSet();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Set<String> f319 = new HashSet();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ai f320;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Handler f321;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private ISAdQualityAdListener f322;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m330(az azVar, String str, JSONObject jSONObject) {
        int i = f311 + 13;
        f310 = i % 128;
        int i2 = i % 2;
        azVar.m332(str, jSONObject);
        int i3 = f311 + 87;
        f310 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ ai m331(az azVar) {
        int i = f310 + 49;
        f311 = i % 128;
        boolean z = i % 2 != 0;
        ai aiVar = azVar.f320;
        if (!z) {
            int i2 = 62 / 0;
        }
        return aiVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m337(JSONObject jSONObject) {
        int i = f311 + 99;
        f310 = i % 128;
        int i2 = i % 2;
        m343(m328((byte) ((-17) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (short) (ViewConfiguration.getDoubleTapTimeout() >> 16), (-64) - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1499730711, Gravity.getAbsoluteGravity(0, 0) - 1515977844).intern(), jSONObject);
        int i3 = f311 + 3;
        f310 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m340(JSONObject jSONObject) {
        int i = f311 + 79;
        f310 = i % 128;
        int i2 = i % 2;
        m343(m329(2 - KeyEvent.getDeadChar(0, 0), ExpandableListView.getPackedPositionType(0L) + 11, TextUtils.getCapsMode("", 0, 0) + R$styleable.AppCompatTheme_tooltipFrameBackground, "\ufffe�\ufffa￼\r\ufff8￼\u000b\ufffe\ufffa\r", false).intern(), jSONObject);
        int i3 = f311 + 23;
        f310 = i3 % 128;
        if (i3 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m327(String str, JSONObject jSONObject) {
        Iterator it = new HashSet(this.f318).iterator();
        while (true) {
            if ((it.hasNext() ? 'A' : 'Q') == 'Q') {
                break;
            }
            JSONObject jSONObject2 = ((in) it.next()).ﻛ(str, jSONObject);
            if (jSONObject2 != null) {
                kc.ﻐ(jSONObject, jSONObject2);
            }
            int i = f311 + R$styleable.AppCompatTheme_windowMinWidthMinor;
            f310 = i % 128;
            int i2 = i % 2;
        }
        int i3 = f311 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f310 = i3 % 128;
        if (i3 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final void m333(JSONObject jSONObject) {
        int i = f310 + 17;
        f311 = i % 128;
        int i2 = i % 2;
        m343(m328((byte) ((ViewConfiguration.getEdgeSlop() >> 16) - 86), (short) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getFadingEdgeLength() >> 16) - 62, View.MeasureSpec.getSize(0) - 1499730672, (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 1515977844).intern(), jSONObject);
        int i3 = f311 + 45;
        f310 = i3 % 128;
        if ((i3 % 2 != 0 ? '.' : '6') != '6') {
            int i4 = 76 / 0;
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final void m334(JSONObject jSONObject) {
        int i = f311 + 95;
        f310 = i % 128;
        int i2 = i % 2;
        m343(m328((byte) ((-58) - (ViewConfiguration.getFadingEdgeLength() >> 16)), (short) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (-65) - View.MeasureSpec.getSize(0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1499730692, (-1515977844) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), jSONObject);
        int i3 = f311 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f310 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return;
        }
        int i4 = 27 / 0;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final void m335(JSONObject jSONObject) {
        int i = f310 + 5;
        f311 = i % 128;
        int i2 = i % 2;
        m343(m328((byte) (45 - (Process.myPid() >> 22)), (short) (ViewConfiguration.getScrollBarSize() >> 8), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 63, (-1499730682) - ExpandableListView.getPackedPositionGroup(0L), (-1515977844) - ExpandableListView.getPackedPositionGroup(0L)).intern(), jSONObject);
        int i3 = f310 + 11;
        f311 = i3 % 128;
        if ((i3 % 2 == 0 ? '_' : '\f') == '\f') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final void m336(JSONObject jSONObject) {
        int i = f311 + 65;
        f310 = i % 128;
        m343((!(i % 2 == 0) ? m329(0 - View.MeasureSpec.makeMeasureSpec(1, 0), 80 << (ExpandableListView.getPackedPositionForGroup(1) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(1) == 0L ? 0 : -1)), 68 << (ViewConfiguration.getTouchSlop() >>> 127), "\ufff8￼\u000b\ufff8\u000b\n\ufff6\ufffb￼\r\ufff8\n\ufff6\u000b\ufffa", false) : m329(View.MeasureSpec.makeMeasureSpec(0, 0) + 1, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 15, (ViewConfiguration.getTouchSlop() >> 8) + R$styleable.AppCompatTheme_windowActionBar, "\ufff8￼\u000b\ufff8\u000b\n\ufff6\ufffb￼\r\ufff8\n\ufff6\u000b\ufffa", true)).intern(), jSONObject);
        int i2 = f311 + 17;
        f310 = i2 % 128;
        if ((i2 % 2 != 0 ? '\\' : '_') != '\\') {
            return;
        }
        int i3 = 5 / 0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m338(JSONObject jSONObject) {
        int i = f310 + 73;
        f311 = i % 128;
        int i2 = i % 2;
        int iOptInt = jSONObject.optInt(ik.ﻛ);
        ISAdQualityAdListener iSAdQualityAdListener = this.f322;
        if ((iSAdQualityAdListener != null ? '2' : 'V') != '2') {
            return;
        }
        iSAdQualityAdListener.adDisplayed(jSONObject.optString(ik.ｋ), ISAdQualityAdType.fromInt(iOptInt));
        int i3 = f310 + 63;
        f311 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m339(in inVar) {
        int i = f311 + 41;
        f310 = i % 128;
        if (i % 2 != 0) {
            this.f318.add(inVar);
            throw null;
        }
        this.f318.add(inVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m341(ISAdQualityAdListener iSAdQualityAdListener) {
        int i = f311;
        int i2 = i + 51;
        f310 = i2 % 128;
        int i3 = i2 % 2;
        this.f322 = iSAdQualityAdListener;
        int i4 = i + 61;
        f310 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m346(JSONObject jSONObject) {
        int i = f310 + 55;
        f311 = i % 128;
        int i2 = i % 2;
        m343(m328((byte) ((-25) - View.MeasureSpec.getMode(0)), (short) (TextUtils.indexOf((CharSequence) "", '0') + 1), (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 64, TextUtils.indexOf((CharSequence) "", '0') - 1499730700, (-1515977844) - View.MeasureSpec.getMode(0)).intern(), jSONObject);
        int i3 = f310 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f311 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            int i4 = 27 / 0;
        }
    }

    public az(Handler handler, ai aiVar) {
        this.f320 = aiVar;
        this.f321 = handler;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m329(int i, int i2, int i3, String str, boolean z) {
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
                cArr2[i5] = (char) (cArr2[i5] - f315);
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
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m332(final String str, JSONObject jSONObject) {
        m327(str, jSONObject);
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            String str2 = ik.ｋ;
            jSONObjectJsonObjectInit.put(str2, jSONObject.remove(str2));
            String str3 = ik.ᖭ;
            jSONObjectJsonObjectInit.put(str3, jSONObject.remove(str3));
            int i = f311 + 63;
            f310 = i % 128;
            int i2 = i % 2;
        } catch (JSONException unused) {
        }
        this.f320.m121(str, jSONObject, jSONObjectJsonObjectInit, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.az.2

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f323 = 59;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f324 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f325;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m348() {
                int i3 = f324 + 59;
                f325 = i3 % 128;
                if ((i3 % 2 != 0 ? '0' : (char) 4) == 4 ? str.equals(m347(TextUtils.indexOf((CharSequence) "", '0') + 5, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 8, TextUtils.indexOf((CharSequence) "", '0', 0) + 162, "\t\r\uffff\ufffe\ufffb\ufffe\ufff9�\u0006", false).intern()) : str.equals(m347(2 % TextUtils.indexOf((CharSequence) "", 'A'), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) * R$styleable.AppCompatTheme_windowMinWidthMajor, 31471 >> TextUtils.indexOf((CharSequence) "", (char) 20, 0), "\t\r\uffff\ufffe\ufffb\ufffe\ufff9�\u0006", false).intern())) {
                    s.ﾇ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.az.2.3
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m349() {
                            az.m331(az.this).m118();
                        }
                    });
                    int i4 = f325 + R$styleable.AppCompatTheme_toolbarStyle;
                    f324 = i4 % 128;
                    int i5 = i4 % 2;
                }
                int i6 = f325 + 51;
                f324 = i6 % 128;
                if ((i6 % 2 == 0 ? '_' : '`') == '`') {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m347(int i3, int i4, int i5, String str4, boolean z) {
                String str5;
                Object charArray = str4;
                if (str4 != null) {
                    charArray = str4.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (b.ﻛ) {
                    char[] cArr2 = new char[i4];
                    b.ｋ = 0;
                    while (true) {
                        int i6 = b.ｋ;
                        if (i6 >= i4) {
                            break;
                        }
                        b.ﻐ = cArr[i6];
                        cArr2[b.ｋ] = (char) (b.ﻐ + i5);
                        int i7 = b.ｋ;
                        cArr2[i7] = (char) (cArr2[i7] - f323);
                        b.ｋ = i7 + 1;
                    }
                    if (i3 > 0) {
                        b.ﾇ = i3;
                        char[] cArr3 = new char[i4];
                        System.arraycopy(cArr2, 0, cArr3, 0, i4);
                        int i8 = b.ﾇ;
                        System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                        int i9 = b.ﾇ;
                        System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                    }
                    if (z) {
                        char[] cArr4 = new char[i4];
                        b.ｋ = 0;
                        while (true) {
                            int i10 = b.ｋ;
                            if (i10 >= i4) {
                                break;
                            }
                            cArr4[i10] = cArr2[(i4 - i10) - 1];
                            b.ｋ = i10 + 1;
                        }
                        cArr2 = cArr4;
                    }
                    str5 = new String(cArr2);
                }
                return str5;
            }
        });
        int i3 = f310 + 19;
        f311 = i3 % 128;
        if (i3 % 2 != 0) {
        } else {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002c */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m344(JSONObject jSONObject) {
        int i = f310 + 83;
        f311 = i % 128;
        if (!(i % 2 != 0)) {
            int i2 = 50 / 0;
            if (!(this.f322 == null)) {
                this.f322.adClosed(jSONObject.optString(ik.ｋ), ISAdQualityAdType.fromInt(jSONObject.optInt(ik.ﻛ)));
            }
        } else {
            if (!(this.f322 == null)) {
                this.f322.adClosed(jSONObject.optString(ik.ｋ), ISAdQualityAdType.fromInt(jSONObject.optInt(ik.ﻛ)));
            }
        }
        int i3 = f311 + 93;
        f310 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static double m326() {
        int i = f310 + 17;
        f311 = i % 128;
        int i2 = i % 2;
        if ((!as.m218().mo234() ? 'V' : 'P') != 'V') {
            return 100.0d;
        }
        int i3 = f310 + 41;
        f311 = i3 % 128;
        if (i3 % 2 != 0) {
            return as.m218().mo236();
        }
        as.m218().mo236();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m345(String str, String str2, String str3, String str4) {
        int i = f310 + 21;
        f311 = i % 128;
        int i2 = i % 2;
        m342(str, str2, str3, str4, null, false);
        int i3 = f310 + 79;
        f311 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m343(final String str, final JSONObject jSONObject) {
        this.f321.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.az.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m350() {
                az.m330(az.this, str, jSONObject);
            }
        });
        int i = f310 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f311 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m342(String str, String str2, String str3, String str4, JSONObject jSONObject, boolean z) {
        synchronized (this.f319) {
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(m328((byte) (49 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), (short) (ViewConfiguration.getJumpTapTimeout() >> 16), (-74) - TextUtils.getTrimmedLength(""), (-1499730661) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1515977884).intern());
            sb.append(str2);
            String string = sb.toString();
            if (!this.f319.contains(string) || z || as.m218().mo241()) {
                this.f319.add(string);
                if (Math.random() * 100.0d < m326()) {
                    JSONObject jSONObjectM104 = ai.m104(str, str2, str3, str4, jSONObject);
                    m327(m329(1 - (ViewConfiguration.getWindowTouchSlop() >> 8), 8 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + R$styleable.AppCompatTheme_windowFixedHeightMajor, "\u0007\u0005\u0002\u0005\u0005\ufff8\ufff2\u0003", true).intern(), jSONObjectM104);
                    this.f320.m125(m329(1 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 9 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (Process.myTid() >> 22) + R$styleable.AppCompatTheme_windowFixedHeightMinor, "\u0007\u0005\u0002\u0005\u0005\ufff8\ufff2\u0003", true).intern(), jSONObjectM104);
                    return;
                }
                n.ﱡ(m329(2 - (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 11, TextUtils.getTrimmedLength("") + R$styleable.AppCompatTheme_tooltipForegroundColor, "\u0010\uffdf\f\uffff\ufffe\b\uffff￭\u000e\b\uffff", true).intern(), m329((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 24, (Process.myPid() >> 22) + 49, 107 - (ViewConfiguration.getScrollBarSize() >> 8), "\u0015\uffc1ￎ\uffc1\u0005\n\u0005\u000f\uffc8\u0015\uffc1\u0011\u0002\u0014\u0014\uffc1\u0015\t\u0013\u0006\u0014\t\u0010\r\u0005￥\n\u0014\u0004\u0002\u0013\u0005\n\u000f\b\uffc1\u0015\u0011\u0000\u0006\u0013\u0013\u0010\u0013\uffc1\u0006\u0017\u0006\u000f", false).intern());
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m328(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f313;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f316;
                if (bArr != null) {
                    i5 = (byte) (bArr[f314 + i2] + i4);
                } else {
                    i5 = (short) (f312[f314 + i2] + i4);
                }
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f314 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f317);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f316;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f312;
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
