package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class aj {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f173 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f174;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f175;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f176;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f177 = m162((byte) (28 - View.MeasureSpec.getMode(0)), "\u0001\u0002\u0002\u0003\u0004\u0005KK\u0007\b\t\n\u000b\u0006\r\u000e\n\u0007\u0007\u0002\b\f\u0011\t\u0011\u0010\u0007\u0000\f\u0017\n\u0006\u0014\r\u0089", 34 - Process.getGidForName("")).intern();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f178 = m162((byte) (79 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0001\u0002\u0002\u0003\u0004\u0005~~\r\b\t\n\u000b\u0006\r\u000e\n\u0007\u0007\u0002\b\f\u0011\t\u0011\u0010\u0007\u0000\f\u0017\n\u0006\u0014\r¼", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34).intern();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f179 = m162((byte) (TextUtils.indexOf((CharSequence) "", '0') + 33), "\u0001\u0002\u0002\u0003\u0004\u0005OO\t\b\t\n\u000b\u0006\r\u000e\n\u0007\u0007\u0002\b\f\u0011\t\u0011\u0010\u0007\u0000\f\u0017\n\u0006\u0014\r\u008d", 35 - TextUtils.indexOf("", "")).intern();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m163() {
        f176 = (char) 6;
        f175 = new char[]{'h', 't', 'p', 's', ':', '/', 'i', '-', 'a', 'd', 'q', '.', 'm', 'e', 'o', 'n', 'u', 'y', '3', 'c', 'r', 'b', 'k', 'v', '1', 'E', 'C', 'w', '=', 'O', 'R', '7', 'D', '!', ',', 'j'};
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m168(String str) {
        int i = f173 + 89;
        f174 = i % 128;
        if ((i % 2 != 0 ? (char) 0 : ',') == 0) {
            m164(this.f178, str);
            throw null;
        }
        String strM164 = m164(this.f178, str);
        int i2 = f173 + 97;
        f174 = i2 % 128;
        int i3 = i2 % 2;
        return strM164;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m169(String str) {
        int i = f173 + R$styleable.AppCompatTheme_toolbarStyle;
        f174 = i % 128;
        if (i % 2 != 0) {
            m164(this.f177, str);
            throw null;
        }
        String strM164 = m164(this.f177, str);
        int i2 = f174 + 49;
        f173 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return strM164;
        }
        int i3 = 51 / 0;
        return strM164;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m162(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f175;
            char c = f176;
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m164(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            int i = f173 + 81;
            f174 = i % 128;
            int i2 = i % 2;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(m162((byte) (116 - TextUtils.getTrimmedLength("")), "£", -Process.getGidForName("")).intern());
        if ((str2 != null ? 'A' : (char) 24) != 24) {
            int i3 = f174 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
            f173 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            int i5 = f174 + 19;
            f173 = i5 % 128;
            int i6 = i5 % 2;
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m165() {
        int i = f174 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f173 = i % 128;
        int i2 = i % 2;
        String strIntern = m162((byte) (60 - Gravity.getAbsoluteGravity(0, 0)), "\u0002\u0013\u0007\u0014\u000f\u0013\u0007\u0014\u0017\n\u0017\u0012\u0006\n\u009e", 15 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        int i3 = f174 + 53;
        f173 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return strIntern;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m166() {
        int i = f174 + R$styleable.AppCompatTheme_toolbarStyle;
        f173 = i % 128;
        if (i % 2 != 0) {
            return this.f177;
        }
        throw null;
    }

    static {
        m163();
        m162((byte) (((Process.getThreadPriority(0) + 20) >> 6) + R$styleable.AppCompatTheme_toolbarNavigationButtonStyle), "\u001b\u0006\u001a\u0007\b\u001b\u000f\u001a\u001d\u0018\u001f !\"\u009c", 15 - (ViewConfiguration.getTapTimeout() >> 16)).intern();
        int i = f173 + 91;
        f174 = i % 128;
        int i2 = i % 2;
    }

    public aj() {
        m162((byte) (60 - View.resolveSize(0, 0)), "\u0002\u0013\u0007\u0014\u000f\u0013\u0007\u0014\u0017\n\u0017\u0012\u0006\n\u009e", 14 - ImageFormat.getBitsPerPixel(0)).intern();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m167() {
        int i = f174 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f173 = i % 128;
        if ((i % 2 == 0 ? '*' : (char) 1) == 1) {
            return this.f179;
        }
        throw null;
    }
}
