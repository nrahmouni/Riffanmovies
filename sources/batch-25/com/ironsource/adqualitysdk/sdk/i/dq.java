package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dq {

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static int f603 = 1;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static char f604;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static int f605;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private static char f606;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static char f607;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char f608;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static short[] f609;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static byte[] f610;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f611;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f612;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f613;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static final Pattern f614;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static final Pattern f615;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static final List<String> f616;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static final Pattern f617;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static final Pattern f618;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static final Pattern f619;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static final Pattern f620;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static final Pattern f621;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static final Pattern f622;

    /* JADX WARN: Code duplicated, block: B:132:0x0397 */
    /* JADX WARN: Code duplicated, block: B:135:0x0354 */
    /* JADX WARN: Code duplicated, block: B:136:0x03bb */
    /* JADX WARN: Code duplicated, block: B:137:0x039b */
    /* JADX WARN: Code duplicated, block: B:52:0x0126 */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<dy> m811(String str, String str2, String str3) {
        char cCharAt;
        char c;
        int i;
        int length;
        ArrayList arrayList = new ArrayList();
        char c2 = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < str3.length()) {
            int i4 = i2 + 1;
            if ((i4 < str3.length() ? (char) 1 : c2) != 0) {
                int i5 = f605 + 99;
                f603 = i5 % 128;
                int i6 = i5 % 2;
                cCharAt = str3.charAt(i4);
            } else {
                cCharAt = c2;
            }
            char cCharAt2 = str3.charAt(i2);
            if (cCharAt2 == '\n') {
                i4 = i4;
                i3++;
            } else if (cCharAt2 == '%' || cCharAt2 == '[' || cCharAt2 == ']' || cCharAt2 == '{' || cCharAt2 == '}') {
                c = c2;
                i4 = i4;
                dy.e eVar = dy.e.f674;
                StringBuilder sb = new StringBuilder();
                sb.append(str3.charAt(i2));
                arrayList.add(new dy(eVar, sb.toString(), i3));
                c2 = c;
            } else {
                if (cCharAt2 != '!') {
                    if (cCharAt2 != '\"') {
                        switch (cCharAt2) {
                            case '\'':
                                String strM814 = m814(m815(f619, str3.substring(i2)));
                                if (strM814.length() == 1) {
                                    arrayList.add(new dy(dy.e.f670, String.valueOf((int) strM814.charAt(0)), i3));
                                } else {
                                    arrayList.add(new dy(dy.e.f673, strM814, i3));
                                }
                                length = strM814.length() + 2;
                                i2 += length;
                                c2 = 0;
                                break;
                            case '(':
                            case ')':
                            case '*':
                            case ',':
                            case '.':
                            case '/':
                                i4 = i4;
                                c = c2;
                                dy.e eVar2 = dy.e.f674;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(str3.charAt(i2));
                                arrayList.add(new dy(eVar2, sb2.toString(), i3));
                                c2 = c;
                                break;
                            case '+':
                                if (cCharAt == '+') {
                                    arrayList.add(new dy(dy.e.f674, m812((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 35), (short) (R$styleable.AppCompatTheme_windowMinWidthMinor - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 113, TextUtils.indexOf("", "", 0) + 1779841669, 1185008077 - KeyEvent.getDeadChar(0, 0)).intern(), i3));
                                    i2 += 2;
                                    c2 = 0;
                                } else if (cCharAt == '-') {
                                    c = 0;
                                    dy.e eVar3 = dy.e.f674;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(str3.charAt(i2));
                                    arrayList.add(new dy(eVar3, sb3.toString(), i3));
                                    c2 = c;
                                } else {
                                    arrayList.add(new dy(dy.e.f674, m810("ྲྀє", 2 - Color.blue(0)).intern(), i3));
                                    i2 += 2;
                                    c2 = 0;
                                }
                                break;
                            case '-':
                                i4 = i4;
                                if (cCharAt == '-') {
                                    c = 0;
                                    dy.e eVar4 = dy.e.f674;
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(str3.charAt(i2));
                                    arrayList.add(new dy(eVar4, sb4.toString(), i3));
                                    c2 = c;
                                } else {
                                    arrayList.add(new dy(dy.e.f674, m810("ྲྀє", 2 - Color.blue(0)).intern(), i3));
                                    i2 += 2;
                                    c2 = 0;
                                }
                                break;
                            default:
                                switch (cCharAt2) {
                                    case ':':
                                    case ';':
                                        i4 = i4;
                                        c = c2;
                                        dy.e eVar5 = dy.e.f674;
                                        StringBuilder sb5 = new StringBuilder();
                                        sb5.append(str3.charAt(i2));
                                        arrayList.add(new dy(eVar5, sb5.toString(), i3));
                                        c2 = c;
                                        break;
                                    case '<':
                                    case '=':
                                    case '>':
                                        break;
                                    default:
                                        if (!Character.isWhitespace(str3.charAt(i2))) {
                                            dy.e eVar6 = dy.e.f666;
                                            String strM815 = m815(f614, str3.substring(i2));
                                            if (TextUtils.isEmpty(strM815)) {
                                                eVar6 = dy.e.f671;
                                                strM815 = m815(f622, str3.substring(i2));
                                                if ((!TextUtils.isEmpty(strM815) ? 'b' : '\t') != '\t') {
                                                    int i7 = f605 + R$styleable.AppCompatTheme_textAppearanceListItem;
                                                    f603 = i7 % 128;
                                                    int i8 = i7 % 2;
                                                    if (strM815.equals(m810("ຍᧀ䒥밉", 4 - (TypedValue.complexToFloat(c2) > 0.0f ? 1 : (TypedValue.complexToFloat(c2) == 0.0f ? 0 : -1))).intern())) {
                                                        i = i4;
                                                    } else {
                                                        int i9 = f605 + 19;
                                                        f603 = i9 % 128;
                                                        int i10 = i9 % 2;
                                                        i = i4;
                                                        if ((strM815.equals(m812((byte) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 31), (short) ((Process.myPid() >> 22) + 88), (-110) - TextUtils.lastIndexOf("", '0', c2, c2), 1779841669 - TextUtils.indexOf((CharSequence) "", '0', (int) c2), Drawable.resolveOpacity(c2, c2) + 1185008136).intern()) ? 'E' : 'A') != 'E') {
                                                            if (f616.contains(strM815)) {
                                                                int i11 = f603 + 55;
                                                                f605 = i11 % 128;
                                                                int i12 = i11 % 2;
                                                                eVar6 = dy.e.f672;
                                                            }
                                                        }
                                                    }
                                                    eVar6 = dy.e.f668;
                                                } else {
                                                    i = i4;
                                                }
                                            } else {
                                                i = i4;
                                            }
                                            if (!(!TextUtils.isEmpty(strM815))) {
                                                eVar6 = dy.e.f665;
                                                strM815 = m815(f621, str3.substring(i2));
                                            }
                                            if (TextUtils.isEmpty(strM815)) {
                                                int i13 = f605 + 81;
                                                f603 = i13 % 128;
                                                if (i13 % 2 == 0) {
                                                    eVar6 = dy.e.f670;
                                                    strM815 = m815(f620, str3.substring(i2));
                                                    int i14 = 78 / 0;
                                                } else {
                                                    eVar6 = dy.e.f670;
                                                    strM815 = m815(f620, str3.substring(i2));
                                                }
                                            }
                                            if (TextUtils.isEmpty(strM815)) {
                                                int i15 = f605 + 25;
                                                f603 = i15 % 128;
                                                int i16 = i15 % 2;
                                                eVar6 = dy.e.f674;
                                                strM815 = m815(f617, str3.substring(i2));
                                            }
                                            if (TextUtils.isEmpty(strM815)) {
                                                eVar6 = dy.e.f674;
                                                strM815 = m815(f615, str3.substring(i2));
                                            }
                                            if (!TextUtils.isEmpty(strM815)) {
                                                arrayList.add(new dy(eVar6, strM815, i3));
                                                length = strM815.length();
                                                i2 += length;
                                                c2 = 0;
                                            } else {
                                                StringBuilder sb6 = new StringBuilder();
                                                sb6.append(m810("翰慢\uda55ᚻ壘䣹", TextUtils.indexOf("", "", 0) + 6).intern());
                                                sb6.append(str);
                                                String string = sb6.toString();
                                                StringBuilder sb7 = new StringBuilder();
                                                sb7.append(m810("癤ᱦퟚ齗谢⾱둸㩧瀔ᩐ蓋\uec6f秭텅Ꜷ伮뱒䰽", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 17).intern());
                                                sb7.append(str3.charAt(i2));
                                                sb7.append(m810("흿\ue126ꛠ끣\uef8d辱ᢕ癃흘톰࣒䀦䮯Ｘ", (ViewConfiguration.getTapTimeout() >> 16) + 13).intern());
                                                sb7.append(i2);
                                                sb7.append(m810("뼩붐䖋ꇧ", 4 - Drawable.resolveOpacity(0, 0)).intern());
                                                sb7.append(str2);
                                                cq.m569(string, sb7.toString(), null);
                                                i2 = i;
                                                c2 = 0;
                                            }
                                        } else {
                                            i2 = i4;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        i = i4;
                        String strM816 = m815(f618, str3.substring(i2));
                        if (strM816 == null) {
                            StringBuilder sb8 = new StringBuilder();
                            sb8.append(m810("翰慢\uda55ᚻ壘䣹", 6 - KeyEvent.getDeadChar(0, 0)).intern());
                            sb8.append(str);
                            String string2 = sb8.toString();
                            StringBuilder sb9 = new StringBuilder();
                            sb9.append(m810("恹괽ﯵ佭뱒䰽㱟뚋෬ᢃἌ\ua6fe徭휳餇펜螖\uf077ㇶ酄흿\ue126ꛠ끣\uef8d辱ᢕ癃흘톰࣒䀦䮯Ｘ", 33 - (ViewConfiguration.getScrollBarSize() >> 8)).intern());
                            sb9.append(i2);
                            sb9.append(m810("뼩붐䖋ꇧ", 4 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
                            sb9.append(str2);
                            cq.m569(string2, sb9.toString(), null);
                            i2 = i;
                            c2 = 0;
                        } else {
                            String strM817 = m814(strM816);
                            arrayList.add(new dy(dy.e.f673, strM817, i3));
                            length = strM817.length() + 2;
                            i2 += length;
                            c2 = 0;
                        }
                    }
                }
                if (cCharAt == '=') {
                    dy.e eVar7 = dy.e.f674;
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append(str3.charAt(i2));
                    sb10.append(m812((byte) (Color.alpha(0) + 127), (short) ((-21) - TextUtils.indexOf("", "", 0, 0)), (-113) - Color.blue(0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1779841669, (Process.myTid() >> 22) + 1185008095).intern());
                    arrayList.add(new dy(eVar7, sb10.toString(), i3));
                } else if (cCharAt == '+') {
                    arrayList.add(new dy(dy.e.f674, m812((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 35), (short) (R$styleable.AppCompatTheme_windowMinWidthMinor - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 113, TextUtils.indexOf("", "", 0) + 1779841669, 1185008077 - KeyEvent.getDeadChar(0, 0)).intern(), i3));
                } else if (cCharAt == '-') {
                    arrayList.add(new dy(dy.e.f674, m810("ྲྀє", 2 - Color.blue(0)).intern(), i3));
                    i2 += 2;
                    c2 = 0;
                } else {
                    c = 0;
                    dy.e eVar8 = dy.e.f674;
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append(str3.charAt(i2));
                    arrayList.add(new dy(eVar8, sb11.toString(), i3));
                    c2 = c;
                }
                i2 += 2;
                c2 = 0;
            }
            i2 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m813() {
        f613 = -1779841669;
        f612 = R$styleable.AppCompatTheme_tooltipForegroundColor;
        f611 = -1185008034;
        f610 = new byte[]{-90, 122, -49, -45, -125, -39, -24, 43, -5, 26, -23, -64, 57, -6, -49, 89, -38, 16, -24, -24, 43, -36, 57, -6, -49, 89, -38, 16, -23, 14, -72, -48, -33, 7, -81, 2, -93, 14, -72, -48, -33, 7, -33, -3, 19, 59, -20, 4, -20, -47, -29, 68, -40, 4, 35, 3, 28, -2, 30, 10, 58, -35, 76, 39, -4, 61, 22, -100, 29, -41, 79, 79, 10, 27, -4, 61, 22, -100, 29, -41, 76, -100, 84, 104, 118, 11, 11, 77, -38, 74, 21, 20, 104, 102, 26, -59, -99, -113, -58, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        f606 = (char) 7150;
        f604 = (char) 7725;
        f607 = (char) 38058;
        f608 = (char) 27504;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m814(String str) {
        int i = f605 + 35;
        f603 = i % 128;
        int i2 = i % 2;
        String strSubstring = str.substring(1, str.length() - 1);
        int i3 = f605 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f603 = i3 % 128;
        if ((i3 % 2 == 0 ? 'I' : '*') != 'I') {
            return strSubstring;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m812(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f612;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f610;
                i5 = bArr != null ? (byte) (bArr[f613 + i2] + i4) : (short) (f609[f613 + i2] + i4);
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f613 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f611);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f610;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f609;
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
    private static String m815(Pattern pattern, String str) {
        int i = f603 + 95;
        f605 = i % 128;
        int i2 = i % 2;
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        String strSubstring = str.substring(matcher.start(), matcher.end());
        int i3 = f605 + 35;
        f603 = i3 % 128;
        int i4 = i3 % 2;
        return strSubstring;
    }

    static {
        char c;
        m813();
        f622 = Pattern.compile(m812((byte) (23 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), (short) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 89, Color.alpha(0) + 1779841674, 1185008128 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
        f618 = Pattern.compile(m810("⼋㵿䮺嘪쓁㖧㘍온ᵶ鵞⼋㵿ꥺ픯ߡ戮", 15 - Process.getGidForName("")).intern());
        f619 = Pattern.compile(m810("ۛ霍䮺嘪쓁㖧뀥ऻᵶ鵞ۛ霍ꥺ픯财\u0f6e", (ViewConfiguration.getScrollBarSize() >> 8) + 16).intern());
        f621 = Pattern.compile(m812((byte) ((-5) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (short) (39 - TextUtils.getTrimmedLength("")), View.resolveSizeAndState(0, 0, 0) - 99, 1779841697 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1185008128).intern());
        f620 = Pattern.compile(m812((byte) (View.resolveSizeAndState(0, 0, 0) + 32), (short) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 15), 65477 - AndroidCharacter.getMirror('0'), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1779841712, 1185008127 - Process.getGidForName("")).intern());
        f614 = Pattern.compile(m812((byte) (MotionEvent.axisFromString("") - 62), (short) ((-16) - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), (-81) - Gravity.getAbsoluteGravity(0, 0), 1779841717 - TextUtils.indexOf((CharSequence) "", '0'), 1185008129 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
        f615 = Pattern.compile(m812((byte) ((-120) - ExpandableListView.getPackedPositionType(0L)), (short) ((-20) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (-111) - (ViewConfiguration.getJumpTapTimeout() >> 16), 1779841750 - View.MeasureSpec.getMode(0), 1185008128 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
        f617 = Pattern.compile(m810("થᤸ\ue26d㎦平Ĳ", 5 - (KeyEvent.getMaxKeyCode() >> 16)).intern());
        f616 = Arrays.asList(m812((byte) (63 - TextUtils.indexOf((CharSequence) "", '0')), (short) (85 - (ViewConfiguration.getJumpTapTimeout() >> 16)), KeyEvent.getDeadChar(0, 0) - 112, (ViewConfiguration.getLongPressTimeout() >> 16) + 1779841752, (ViewConfiguration.getFadingEdgeLength() >> 16) + 1185008139).intern(), m812((byte) ((-62) - View.MeasureSpec.getSize(0)), (short) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) - 70), (ViewConfiguration.getPressedStateDuration() >> 16) - 110, (KeyEvent.getMaxKeyCode() >> 16) + 1779841753, 1185008135 - Color.red(0)).intern(), m812((byte) ((-75) - KeyEvent.getDeadChar(0, 0)), (short) (104 - View.resolveSize(0, 0)), (-110) - Color.blue(0), 1779841756 - View.resolveSizeAndState(0, 0, 0), 1185008144 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), m812((byte) (40 - TextUtils.indexOf((CharSequence) "", '0')), (short) ((Process.myPid() >> 22) - 64), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 108, View.MeasureSpec.getMode(0) + 1779841759, 1185008148 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), m812((byte) (Gravity.getAbsoluteGravity(0, 0) + 26), (short) (TextUtils.getTrimmedLength("") + 82), ExpandableListView.getPackedPositionType(0L) - 109, 1779841765 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 1185008148 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), m810("ຍᧀㄚ糭", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3).intern(), m810("﨣벷礠꧟㿀\uf640", 4 - TextUtils.lastIndexOf("", '0')).intern());
        int i = f603 + 39;
        f605 = i % 128;
        if (i % 2 != 0) {
            c = 'W';
        } else {
            c = '/';
        }
        if (c != 'W') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m810(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.ﾒ) {
            char[] cArr2 = new char[cArr.length];
            m.ﾇ = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i2 = m.ﾇ;
                if (i2 < cArr.length) {
                    cArr3[0] = cArr[i2];
                    cArr3[1] = cArr[i2 + 1];
                    int i3 = 58224;
                    for (int i4 = 0; i4 < 16; i4++) {
                        char c = cArr3[1];
                        char c2 = cArr3[0];
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f606)) ^ ((c2 >>> 5) + f607)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f604) ^ ((c3 + i3) ^ ((c3 << 4) + f608))));
                        i3 -= 40503;
                    }
                    int i5 = m.ﾇ;
                    cArr2[i5] = cArr3[0];
                    cArr2[i5 + 1] = cArr3[1];
                    m.ﾇ = i5 + 2;
                } else {
                    str2 = new String(cArr2, 0, i);
                }
            }
        }
        return str2;
    }
}
