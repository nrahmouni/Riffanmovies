package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class jb {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f107 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f108 = 27;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f109 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f110;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f111;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f112;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f113;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f114;

    public static class b extends jb {

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static char[] f116 = {'c', 55795, 45910, 36018, 'j', 55791, 45911, 36026, 26206, 16489, 6598, 62247};

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static long f115 = 8586098408368626076L;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m142(int i, int i2, char c) {
            String str;
            synchronized (a.ﻛ) {
                char[] cArr = new char[i];
                a.ｋ = 0;
                while (true) {
                    int i3 = a.ｋ;
                    if (i3 < i) {
                        cArr[i3] = (char) ((((long) f116[i2 + i3]) ^ (((long) i3) * f115)) ^ ((long) c));
                        a.ｋ = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            }
            return str;
        }

        public b(String str, String str2) {
            super(str, m142(4 - (ViewConfiguration.getEdgeSlop() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1, (char) View.resolveSize(0, 0)).intern(), str2, m142(TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0) + 9, (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 4, (char) (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), (byte) 0);
        }
    }

    public static class e extends jb {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static long f117 = 699219486559424016L;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m143(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.ﾇ) {
                g.ﾒ = i;
                char[] cArr2 = new char[cArr.length];
                g.ｋ = 0;
                while (true) {
                    int i2 = g.ｋ;
                    if (i2 < cArr.length) {
                        cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f117);
                        g.ｋ++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            }
            return str2;
        }

        public e(String str, String str2) {
            super(str, m143("칳︪껔庁", (ViewConfiguration.getScrollBarSize() >> 8) + 12373).intern(), str2, m143("칺ゴ㏑㋻㕢㑆㝴㦒", (Process.myTid() >> 22) + 65239).intern(), (byte) 0);
        }
    }

    public /* synthetic */ jb(String str, String str2, String str3, String str4, byte b2) {
        this(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m141() {
        int i = f107 + 5;
        f109 = i % 128;
        int i2 = i % 2;
        String strIntern = m136(8 - TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0), 8 - TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0), 126 - (ViewConfiguration.getTouchSlop() >> 8), "\u0002\n\f\u0011\u0002\u0001\uffffￌ\u000f", false).intern();
        String strM135 = m135();
        if (!(!this.f114)) {
            int i3 = f107 + 113;
            f109 = i3 % 128;
            int i4 = i3 % 2;
            if (!TextUtils.isEmpty(strM135)) {
                StringBuilder sb = new StringBuilder();
                sb.append(strIntern);
                sb.append(m136(ExpandableListView.getPackedPositionType(0L) + 4, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3, 121 - TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 0), "\uffd1\u0018\u0010\u0007", true).intern());
                sb.append(strM135);
                sb.append(m136(1 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1, 74 - (ViewConfiguration.getTouchSlop() >> 8), "\u0000", false).intern());
                strIntern = sb.toString();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strIntern);
        sb2.append(this.f112);
        sb2.append(m136(1 - KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL), (ViewConfiguration.getLongPressTimeout() >> 16) + 1, 74 - Color.argb(0, 0, 0, 0), "\u0000", false).intern());
        sb2.append(this.f110);
        sb2.append(m136(2 - (ViewConfiguration.getFadingEdgeLength() >> 16), TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0, 0) + 5, Color.alpha(0) + 106, "\u0012\uffdf\uffdf\u0015\u001f", true).intern());
        sb2.append(this.f113);
        sb2.append(m136((ViewConfiguration.getEdgeSlop() >> 16) + 1, KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL) + 1, TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0') + 74, "\u0000", false).intern());
        sb2.append(this.f111);
        String string = sb2.toString();
        int i5 = f107 + 123;
        f109 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
        return string;
    }

    private jb(String str, String str2, String str3, String str4) {
        this.f112 = str;
        this.f110 = str2;
        this.f113 = str3;
        this.f111 = str4;
        this.f114 = true;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static String m135() {
        int i = f107 + 101;
        f109 = i % 128;
        int i2 = i % 2;
        String str = as.ﻐ().ﮌ();
        int i3 = f109 + 3;
        f107 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m137() {
        int i = f107 + 81;
        f109 = i % 128;
        int i2 = i % 2;
        String strReplace = m141().replace(m136(-TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0), -TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0), Color.argb(0, 0, 0, 0) + 74, "\u0000", false).intern(), m136(TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL) + 1, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 73, "\u0000", false).intern());
        int i3 = f109 + 123;
        f107 = i3 % 128;
        if ((i3 % 2 != 0 ? 'W' : 'S') == 'S') {
            return strReplace;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m138() {
        int i = f107 + 83;
        int i2 = i % 128;
        f109 = i2;
        int i3 = i % 2;
        String str = this.f112;
        int i4 = i2 + 95;
        f107 = i4 % 128;
        if ((i4 % 2 != 0 ? '7' : 'F') != '7') {
            return str;
        }
        int i5 = 78 / 0;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m139() {
        int i = f109 + 49;
        f107 = i % 128;
        this.f114 = (i % 2 != 0 ? ']' : 'L') != 'L';
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m140() {
        int i = f109 + 95;
        int i2 = i % 128;
        f107 = i2;
        int i3 = i % 2;
        String str = this.f113;
        int i4 = i2 + 57;
        f109 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m136(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (com.ironsource.adqualitysdk.sdk.i.b.ﻛ) {
            char[] cArr2 = new char[i2];
            com.ironsource.adqualitysdk.sdk.i.b.ｋ = 0;
            while (true) {
                int i4 = com.ironsource.adqualitysdk.sdk.i.b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                com.ironsource.adqualitysdk.sdk.i.b.ﻐ = cArr[i4];
                cArr2[com.ironsource.adqualitysdk.sdk.i.b.ｋ] = (char) (com.ironsource.adqualitysdk.sdk.i.b.ﻐ + i3);
                int i5 = com.ironsource.adqualitysdk.sdk.i.b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f108);
                com.ironsource.adqualitysdk.sdk.i.b.ｋ = i5 + 1;
            }
            if (i > 0) {
                com.ironsource.adqualitysdk.sdk.i.b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = com.ironsource.adqualitysdk.sdk.i.b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = com.ironsource.adqualitysdk.sdk.i.b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                com.ironsource.adqualitysdk.sdk.i.b.ｋ = 0;
                while (true) {
                    int i9 = com.ironsource.adqualitysdk.sdk.i.b.ｋ;
                    if (i9 >= i2) {
                        break;
                    }
                    cArr4[i9] = cArr2[(i2 - i9) - 1];
                    com.ironsource.adqualitysdk.sdk.i.b.ｋ = i9 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }
}
