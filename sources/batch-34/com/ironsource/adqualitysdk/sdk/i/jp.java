package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.inmobi.commons.core.configs.RootConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class jp {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f143 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int[] f144 = {481618742, -1992493149, -1543981164, 2137764664, 909590099, -159416780, -1952219431, -892850102, 511220144, -1578360094, -666249927, 1908781044, -1479897535, -1760740347, 466408711, -2043762378, -1458578909, 2141109333};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f145;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static dl f146;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final boolean f147;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final String f148;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m173(jp jpVar) {
        int i = f143 + 119;
        f145 = i % 128;
        int i2 = i % 2;
        String strM175 = jpVar.m175();
        int i3 = f143 + 93;
        f145 = i3 % 128;
        if ((i3 % 2 != 0 ? '$' : '_') == '_') {
            return strM175;
        }
        int i4 = 21 / 0;
        return strM175;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String m175() {
        int i = f143 + 49;
        f145 = i % 128;
        int i2 = i % 2;
        String str = ic.ﾒ(m172().getBytes());
        int i3 = f145 + 23;
        f143 = i3 % 128;
        if ((i3 % 2 == 0 ? '`' : ':') == ':') {
            return str;
        }
        int i4 = 79 / 0;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m178(final WebView webView) {
        try {
            s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jp.4
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m179() {
                    final String strM173 = jp.m173(jp.this);
                    s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jp.4.2
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m180() {
                            kh.ｋ(webView, strM173);
                        }
                    });
                }
            });
            int i = f145 + 31;
            f143 = i % 128;
            int i2 = i % 2;
        } catch (Exception e) {
            String strIntern = m176(new int[]{1730225077, -1054717173, 166300695, -948343902, 716255996, 470723579, -1553951824, 1374230367, 1920944411, -1717524408}, 17 - (ViewConfiguration.getEdgeSlop() >> 16)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m176(new int[]{2106615906, -1664464282, -56817269, 1493860791, 1191023041, 1135828305, -1975227241, -1923634356, 20172812, 1460068266, -148649119, 1014286643, 1228306089, 2132832352, 923780387, 342093958}, 31 - Color.red(0)).intern());
            sb.append(e.getLocalizedMessage());
            n.ｋ(strIntern, sb.toString());
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m172() {
        Throwable th;
        int i;
        String strIntern;
        String str;
        String strReplace;
        int i2 = f143 + 69;
        f145 = i2 % 128;
        int i3 = i2 % 2;
        String str2 = f146.ﻐ();
        try {
            int[] iArr = new int[10];
            iArr[0] = -1391708161;
            iArr[1] = 1543160593;
            iArr[2] = 1542168729;
            iArr[3] = 1469155789;
            iArr[4] = 414217413;
            iArr[5] = 370187654;
            iArr[6] = -424331145;
            iArr[7] = 1391160371;
            try {
                iArr[8] = 459907415;
                iArr[9] = 1858228775;
                String strReplace2 = str2.replace(m176(iArr, 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), m177()).replace(m176(new int[]{-1703012173, 437792301, 1353744754, -827507533, -532477314, 396514407, 575067373, 1871828301}, 13 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), f146.ｋ());
                if ((this.f147 ? (char) 19 : '`') != 19) {
                    strReplace = strReplace2.replace(m176(new int[]{-459371356, 1131659677, -1044885616, 879201657, -1351254707, 560875220}, 12 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), RootConfig.DEFAULT_URL);
                } else {
                    int i4 = f145 + 21;
                    f143 = i4 % 128;
                    if ((i4 % 2 == 0 ? (char) 14 : 'O') != 14) {
                        strIntern = m176(new int[]{-459371356, 1131659677, -1044885616, 879201657, -1351254707, 560875220}, TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0') + 13).intern();
                        str = f146.ﻛ();
                    } else {
                        strIntern = m176(new int[]{-459371356, 1131659677, -1044885616, 879201657, -1351254707, 560875220}, 103 >> TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, 'G')).intern();
                        str = f146.ﻛ();
                    }
                    strReplace = strReplace2.replace(strIntern, str);
                }
                str2 = strReplace;
                String strReplace3 = str2.replace(m176(new int[]{-1703012173, 437792301, 1618068520, 83758290, -122614866, -2006595252, -1351254707, 560875220}, 15 - ImageFormat.getBitsPerPixel(0)).intern(), this.f148);
                int i5 = f143 + 15;
                f145 = i5 % 128;
                int i6 = i5 % 2;
                return strReplace3;
            } catch (Throwable th2) {
                th = th2;
                i = 10;
                int[] iArr2 = new int[i];
                // fill-array-data instruction
                iArr2[0] = 1730225077;
                iArr2[1] = -1054717173;
                iArr2[2] = 166300695;
                iArr2[3] = -948343902;
                iArr2[4] = 716255996;
                iArr2[5] = 470723579;
                iArr2[6] = -1553951824;
                iArr2[7] = 1374230367;
                iArr2[8] = 1920944411;
                iArr2[9] = -1717524408;
                String strIntern2 = m176(iArr2, 18 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m176(new int[]{2106615906, -1664464282, -56817269, 1493860791, -1946981590, 634445952, -1479632753, -259144010, 1208914898, 2008353439, -1868778903, -612075272}, Process.getGidForName(RootConfig.DEFAULT_URL) + 25).intern());
                sb.append(th.getLocalizedMessage());
                n.ｋ(strIntern2, sb.toString());
                return str2;
            }
        } catch (Throwable th3) {
            th = th3;
            i = 10;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m174(dl dlVar) {
        int i = f143 + 47;
        int i2 = i % 128;
        f145 = i2;
        int i3 = i % 2;
        f146 = dlVar;
        int i4 = i2 + 43;
        f143 = i4 % 128;
        int i5 = i4 % 2;
    }

    public jp(String str, boolean z) {
        this.f148 = str;
        this.f147 = z;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m177() {
        int i = f145 + 25;
        f143 = i % 128;
        if ((i % 2 == 0 ? '\n' : '&') != '\n') {
            return as.ﻐ().ﭖ().ﻐ();
        }
        as.ﻐ().ﭖ().ﻐ();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m176(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f144.clone();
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
                    int i9 = d.ﻛ;
                    int i10 = d.ﾒ;
                    cArr[0] = (char) (i10 >>> 16);
                    cArr[1] = (char) i10;
                    int i11 = d.ｋ;
                    cArr[2] = (char) (i11 >>> 16);
                    cArr[3] = (char) i11;
                    d.ﾒ(iArr2);
                    int i12 = d.ﻛ;
                    cArr2[i12 << 1] = cArr[0];
                    cArr2[(i12 << 1) + 1] = cArr[1];
                    cArr2[(i12 << 1) + 2] = cArr[2];
                    cArr2[(i12 << 1) + 3] = cArr[3];
                    d.ﻛ = i12 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }
}
