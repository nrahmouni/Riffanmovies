package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class dk extends cz implements ck {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f549 = 0;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f550 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f557;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f559;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f560;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char[] f552 = {'f', 53865, 42068, 30264, 18435, 6895, 60634, 48801, 36997, 25234, '.', 17597, 38563, 57494, 13005, 3269, 24120, 43036, 64123, 54361, 9810, 29101, 17308, 40388, 61399, 14655, 2843, 's', 53881, 42060, 30233, 18453, 6888, 60609, 48805, 37012, 25241, 13692, 1914, 55605, 43800, 32255, 20427, 8626, 62391, 50614, 39029, 27229, 15401, 28972, 41778, 54535, 1874, 14686, 27555, 40330, 53230, 57823, 5074, 17463, 30257, 43134, 55891, 3252, 16000, 20729, 33532, 46333, 59710, 6934, 19810, 37087, 17109, 13536, 59065, 55480, 35442, 31841, 11806, ')', 62014, 42433, 38909, 30172, 42946, 53751, 942, 15791, 28517, 39286, 51977, 58686, 5929, 16598, 29418, 21727, 34517, 61664, 8872, 7344, 20033, 47207, 59917, 50209, 13877, 25050, 21484, 36277, 65444, 'g', 53881, 42060, 30212, 18460, 6893, 60619, 48801, 37005, 25241, 13686, 1856, 55577, 43784, 's', 53881, 42060, 30237, 18435, 6863, 60637, 48823, 37012, 25235, 13685, 'g', 53881, 42060, 30237, 18435, 6863, 60637, 48823, 37012, 25235, 13685, 'g', 53881, 42060, 30230, 18434, 6883, 60617, 48800, 36995, 25245, 13675, 1856, 55573, 43802, 32237, 20426, 8628, 62354, 50585, 39033, 27221, 't', 53875, 42098, 30247, 18463, 6882};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f554 = -4450221366886739428L;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static long f555 = -920228695133017383L;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f553 = 0;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static char f551 = (char) 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f558 = "";

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private double f561 = -1.0d;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean f556 = false;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String m763() {
        int i = f550 + 63;
        int i2 = i % 128;
        f549 = i2;
        int i3 = i % 2;
        String str = this.f559;
        int i4 = i2 + 59;
        f550 = i4 % 128;
        if ((i4 % 2 == 0 ? (char) 11 : (char) 18) == 18) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m766(String str) {
        int i = f550 + 97;
        int i2 = i % 128;
        f549 = i2;
        boolean z = i % 2 == 0;
        this.f558 = str;
        if (!z) {
            throw null;
        }
        int i3 = i2 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f550 = i3 % 128;
        if (i3 % 2 != 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Double m768() {
        int i = f549 + 95;
        f550 = i % 128;
        int i2 = i % 2;
        Double dValueOf = Double.valueOf(this.f561);
        int i3 = f550 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f549 = i3 % 128;
        int i4 = i3 % 2;
        return dValueOf;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m773(Double d) {
        int i = f550 + 79;
        f549 = i % 128;
        int i2 = i % 2;
        this.f561 = d.doubleValue();
        int i3 = f549 + 3;
        f550 = i3 % 128;
        if (i3 % 2 != 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m774(String str) {
        int i = f550 + R$styleable.AppCompatTheme_switchStyle;
        f549 = i % 128;
        boolean z = i % 2 != 0;
        this.f559 = str;
        if (z) {
            int i2 = 65 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private boolean m760() {
        int i = f549 + 77;
        int i2 = i % 128;
        f550 = i2;
        if (i % 2 == 0) {
            throw null;
        }
        boolean z = this.f557;
        int i3 = i2 + 21;
        f549 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return z;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String m761() {
        String strIntern;
        int i = f550 + 33;
        f549 = i % 128;
        int i2 = i % 2;
        if (m760()) {
            int i3 = f550 + 65;
            f549 = i3 % 128;
            int i4 = i3 % 2;
            strIntern = m770(10 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), ViewConfiguration.getLongPressTimeout() >> 16, (char) (Process.myPid() >> 22)).intern();
        } else {
            strIntern = m769((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 13623), "ぽ㢽㜂팵", "ƫ婣\uf501ꈭꉓ礈", "\uaad9驹냠\uf33a").intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m769(ViewConfiguration.getDoubleTapTimeout() >> 16, (char) TextUtils.getOffsetAfter("", 0), "쁡ᣳ嘵ி", "坍ᡧ鸆\uda2e뼶昵㠘䗯Țם", "\uaad9驹냠\uf33a").intern());
        sb.append(this.f558);
        sb.append(m770((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 10, (char) TextUtils.indexOf("", "")).intern());
        sb.append(strIntern);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String m762() {
        int i = f550;
        int i2 = i + 87;
        f549 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f560;
        int i4 = i + 77;
        f549 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m764() {
        int i = f550 + R$styleable.AppCompatTheme_switchStyle;
        int i2 = i % 128;
        f549 = i2;
        int i3 = i % 2;
        String str = this.f558;
        int i4 = i2 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f550 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m770(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f552[i2 + i3]) ^ (((long) i3) * f554)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m771(String str) {
        int i = f549 + 3;
        f550 = i % 128;
        char c = i % 2 == 0 ? '\t' : 'E';
        this.f560 = str;
        if (c == 'E') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final JSONObject m772() {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        JSONObject jSONObjectJsonObjectInit2 = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit2.put(ik.ﾇ, this.f559);
            double d = this.f561;
            if (!(d <= -1.0d)) {
                int i = f549 + 53;
                f550 = i % 128;
                if ((i % 2 == 0 ? ')' : (char) 7) == ')') {
                    jSONObjectJsonObjectInit2.put(ik.ᕂ, d);
                    throw null;
                }
                jSONObjectJsonObjectInit2.put(ik.ᕂ, d);
            }
            jSONObjectJsonObjectInit2.put(ik.ᕆ, this.f560);
        } catch (JSONException unused) {
        }
        try {
            if (jSONObjectJsonObjectInit2.length() > 0) {
                if ((this.f556 ? '&' : '\'') == '&') {
                    int i2 = f549 + 51;
                    f550 = i2 % 128;
                    if (i2 % 2 == 0) {
                        jSONObjectJsonObjectInit2.put(ik.ᖅ, false);
                    } else {
                        jSONObjectJsonObjectInit2.put(ik.ᖅ, true);
                    }
                }
                jSONObjectJsonObjectInit.put(ik.ᕄ, jSONObjectJsonObjectInit2);
            }
            int i3 = f549 + 53;
            f550 = i3 % 128;
            int i4 = i3 % 2;
        } catch (JSONException unused2) {
        }
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m775(boolean z) {
        int i = f549;
        int i2 = i + 67;
        f550 = i2 % 128;
        int i3 = i2 % 2;
        this.f556 = z;
        int i4 = i + 27;
        f550 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m765(boolean z) {
        int i = f550;
        int i2 = i + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f549 = i2 % 128;
        int i3 = i2 % 2;
        this.f557 = z;
        int i4 = i + 83;
        f549 = i4 % 128;
        if ((i4 % 2 != 0 ? 'c' : '^') != 'c') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private boolean m767() {
        int i = f549 + 79;
        int i2 = i % 128;
        f550 = i2;
        if ((i % 2 == 0 ? 'C' : (char) 31) == 'C') {
            throw null;
        }
        boolean z = this.f556;
        int i3 = i2 + 71;
        f549 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 23 : '/') != 23) {
            return z;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x002d */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ﾇ */
    public final Object mo523(String str, List<Object> list, ch chVar) {
        int i = f550 + 29;
        f549 = i % 128;
        if (i % 2 == 0) {
            int i2 = 13;
            switch (str.hashCode()) {
                case -2010356102:
                    i2 = 12;
                    if (!(str.equals(m770(TextUtils.indexOf((CharSequence) "", '0') + 22, 144 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ExpandableListView.getPackedPositionType(0L)).intern()))) {
                        i2 = -1;
                    }
                    break;
                case -1679773410:
                    if (!str.equals(m770(14 - TextUtils.indexOf("", "", 0, 0), 96 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (KeyEvent.normalizeMetaState(0) + 21676)).intern())) {
                        i2 = -1;
                    } else {
                        int i3 = f550 + R$styleable.AppCompatTheme_windowActionModeOverlay;
                        f549 = i3 % 128;
                        int i4 = i3 % 2;
                        i2 = 8;
                    }
                    break;
                case -1457409854:
                    if (!str.equals(m770(16 - KeyEvent.normalizeMetaState(0), TextUtils.indexOf((CharSequence) "", '0') + 12, (char) (Drawable.resolveOpacity(0, 0) + 17626)).intern())) {
                        i2 = -1;
                    } else {
                        int i5 = f549 + 39;
                        f550 = i5 % 128;
                        i2 = (i5 % 2 == 0 ? 1 : 0) ^ 1;
                    }
                    break;
                case -1033133001:
                    if (!str.equals(m770((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 12, 71 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (((Process.getThreadPriority(0) + 20) >> 6) + 37036)).intern())) {
                        i2 = -1;
                    } else {
                        int i6 = f549 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
                        f550 = i6 % 128;
                        int i7 = i6 % 2;
                        i2 = 4;
                    }
                    break;
                case -869156349:
                    if ((str.equals(m770(7 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 167, (char) Color.blue(0)).intern()) ? '>' : (char) 1) != '>') {
                        i2 = -1;
                    }
                    break;
                case -303276684:
                    if ((str.equals(m770(View.combineMeasuredStates(0, 0) + 22, 49 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (Color.green(0) + 29003)).intern()) ? 'M' : '(') == '(') {
                        i2 = -1;
                    } else {
                        i2 = 3;
                    }
                    break;
                case 91962794:
                    if (!str.equals(m770(View.getDefaultSize(0, 0) + 14, TextUtils.lastIndexOf("", '0', 0, 0) + R$styleable.AppCompatTheme_textColorAlertDialogListItem, (char) View.resolveSizeAndState(0, 0, 0)).intern())) {
                        i2 = -1;
                    } else {
                        int i8 = f549 + R$styleable.AppCompatTheme_switchStyle;
                        f550 = i8 % 128;
                        int i9 = i8 % 2;
                        i2 = 9;
                    }
                    break;
                case 701278346:
                    if (!str.equals(m769(2127396303 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (46433 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), "쾓쵽慾﮵", "쉦\ueb6b짜要弦퍻玡᱖핦ꣃ\uf568鹜캼ሟ\ue9d0獚䱵", "\uaad9驹냠\uf33a").intern())) {
                        i2 = -1;
                    } else {
                        i2 = 6;
                    }
                    break;
                case 1006114614:
                    if ((str.equals(m769(View.resolveSizeAndState(0, 0, 0), (char) (TextUtils.getOffsetAfter("", 0) + 48987), "分ᗨ寎县", "\ue19d䟒Ჴ唤\uee54씣ꦬꎕ䛃ꈆ売浒編㜁猳\ue707", "\uaad9驹냠\uf33a").intern()) ? (char) 1 : (char) 0) == 0) {
                        i2 = -1;
                    } else {
                        i2 = 0;
                    }
                    break;
                case 1009851624:
                    if (!str.equals(m770(21 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 27, (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern())) {
                        i2 = -1;
                    } else {
                        int i10 = f550 + 11;
                        f549 = i10 % 128;
                        int i11 = i10 % 2;
                        i2 = 2;
                    }
                    break;
                case 1314266045:
                    if (!str.equals(m770(11 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), TextUtils.lastIndexOf("", '0') + R$styleable.AppCompatTheme_windowMinWidthMajor, (char) (TextUtils.lastIndexOf("", '0', 0) + 1)).intern())) {
                        i2 = -1;
                    } else {
                        i2 = 10;
                    }
                    break;
                case 1402845873:
                    if (!str.equals(m770(11 - View.MeasureSpec.getMode(0), KeyEvent.keyCodeFromString("") + 134, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                        i2 = -1;
                    } else {
                        i2 = 11;
                    }
                    break;
                case 1641431166:
                    if (!str.equals(m769(TextUtils.indexOf((CharSequence) "", '0') - 1406217278, (char) ((-16735361) - Color.rgb(0, 0, 0)), "셯⻓羬蚣", "Ⓢ῝⮷⇣߲\ufae0䤙ᅻ龵摴紌颏\uf712츧\u1ff0\ue4e2蹁", "\uaad9驹냠\uf33a").intern())) {
                        i2 = -1;
                    } else {
                        int i12 = f550 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
                        f549 = i12 % 128;
                        i2 = i12 % 2 == 0 ? 7 : R$styleable.AppCompatTheme_textAppearanceListItemSmall;
                    }
                    break;
                case 1712841667:
                    if ((str.equals(m770(TextUtils.indexOf((CharSequence) "", '0', 0) + 13, 83 - Gravity.getAbsoluteGravity(0, 0), (char) (30138 - MotionEvent.axisFromString(""))).intern()) ? (char) 1 : (char) 0) == 0) {
                        i2 = -1;
                    } else {
                        i2 = 5;
                    }
                    break;
                default:
                    i2 = -1;
                    break;
            }
            switch (i2) {
                case 0:
                    m774((String) cz.m633(list, 0, String.class));
                    return null;
                case 1:
                    return m763();
                case 2:
                    m766((String) cz.m633(list, 0, String.class));
                    int i13 = f550 + 73;
                    f549 = i13 % 128;
                    int i14 = i13 % 2;
                    return null;
                case 3:
                    return m764();
                case 4:
                    m773((Double) cz.m633(list, 0, Double.class));
                    return null;
                case 5:
                    return m768();
                case 6:
                    m765(((Boolean) cz.m633(list, 0, Boolean.class)).booleanValue());
                    return null;
                case 7:
                    return Boolean.valueOf(m760());
                case 8:
                    m771((String) cz.m633(list, 0, String.class));
                    return null;
                case 9:
                    return m762();
                case 10:
                    m775(((Boolean) cz.m633(list, 0, Boolean.class)).booleanValue());
                    break;
                case 11:
                    break;
                case 12:
                    return m761();
                case 13:
                    return m772();
                default:
                    return null;
            }
            return Boolean.valueOf(m767());
        }
        str.hashCode();
        try {
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m769(int i, char c, String str, String str2, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.ﾒ) {
            char[] cArr4 = (char[]) cArr3.clone();
            char[] cArr5 = (char[]) cArr.clone();
            cArr4[0] = (char) (c ^ cArr4[0]);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length = cArr2.length;
            char[] cArr6 = new char[length];
            j.ﻐ = 0;
            while (true) {
                int i2 = j.ﻐ;
                if (i2 < length) {
                    int i3 = (i2 + 2) % 4;
                    int i4 = (i2 + 3) % 4;
                    int i5 = cArr4[i2 % 4] * 32718;
                    char c2 = cArr5[i3];
                    char c3 = (char) ((i5 + c2) % 65535);
                    j.ｋ = c3;
                    cArr5[i4] = (char) (((cArr4[i4] * 32718) + c2) / 65535);
                    cArr4[i4] = c3;
                    int i6 = j.ﻐ;
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f555) ^ ((long) f553)) ^ ((long) f551));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }
}
