package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.ISAdQualityDeviceIdType;
import com.leaf.library.R$styleable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ao {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f197 = 0;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f198 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char[] f199 = {53450, 34557, 31932, 53881, 34831, 32719, 54676};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f200 = -3457442536816159178L;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private ISAdQualityDeviceIdType f202;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f205 = "";

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f207 = m183(TextUtils.lastIndexOf("", '0', 0) + 8, ViewConfiguration.getMinimumFlingVelocity() >> 16, (char) (53380 - TextUtils.getOffsetBefore("", 0))).intern();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f208 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f206 = "";

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f204 = false;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private Map<String, String> f203 = new HashMap();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private boolean f201 = false;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m188(String str) {
        int i = f198 + 71;
        int i2 = i % 128;
        f197 = i2;
        boolean z = i % 2 == 0;
        this.f205 = str;
        if (!z) {
            throw null;
        }
        int i3 = i2 + 3;
        f198 = i3 % 128;
        if ((i3 % 2 == 0 ? 'Q' : (char) 2) != 'Q') {
            return;
        }
        int i4 = 28 / 0;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized String m191() {
        String str;
        int i = f198 + R$styleable.AppCompatTheme_textColorSearchUrl;
        int i2 = i % 128;
        f197 = i2;
        if (i % 2 == 0) {
            str = this.f207;
        } else {
            str = this.f207;
            int i3 = 34 / 0;
        }
        int i4 = i2 + 29;
        f198 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m197(String str) {
        int i = f197;
        int i2 = i + 97;
        f198 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            this.f207 = str;
            throw null;
        }
        this.f207 = str;
        int i3 = i + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f198 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m199() {
        int i = f197 + 59;
        f198 = i % 128;
        if ((i % 2 == 0 ? 'O' : (char) 26) != 'O') {
            return this.f208;
        }
        int i2 = 29 / 0;
        return this.f208;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final void m184() {
        int i = f197 + 71;
        f198 = i % 128;
        if (i % 2 == 0) {
        }
        this.f201 = true;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final Map<String, String> m185() {
        int i = f197 + 89;
        f198 = i % 128;
        if ((i % 2 == 0 ? (char) 23 : (char) 7) == 7) {
            return this.f203;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final boolean m186() {
        int i = f198 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f197 = i % 128;
        if (!(i % 2 != 0)) {
            return this.f201;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final ISAdQualityDeviceIdType m187() {
        int i = f198;
        int i2 = i + R$styleable.AppCompatTheme_textColorSearchUrl;
        f197 = i2 % 128;
        int i3 = i2 % 2;
        ISAdQualityDeviceIdType iSAdQualityDeviceIdType = this.f202;
        int i4 = i + 89;
        f197 = i4 % 128;
        if ((i4 % 2 != 0 ? (char) 22 : 'Q') != 22) {
            return iSAdQualityDeviceIdType;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m189() {
        int i = f197;
        int i2 = i + 19;
        f198 = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.f204;
        int i4 = i + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f198 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m190() {
        int i = f198;
        int i2 = i + 43;
        f197 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f205;
        int i4 = i + 13;
        f197 = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        int i5 = 11 / 0;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m192(String str) {
        int i = f197;
        int i2 = i + 9;
        f198 = i2 % 128;
        char c = i2 % 2 == 0 ? '\\' : (char) 21;
        this.f206 = str;
        if (c == '\\') {
            int i3 = 60 / 0;
        }
        int i4 = i + 37;
        f198 = i4 % 128;
        if (i4 % 2 != 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m195() {
        int i = f198 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f197 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        return this.f206;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m198(boolean z) {
        int i = f198;
        int i2 = i + 67;
        f197 = i2 % 128;
        int i3 = i2 % 2;
        this.f208 = z;
        int i4 = i + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f197 = i4 % 128;
        if ((i4 % 2 != 0 ? '\b' : '7') != '\b') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m183(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f199[i2 + i3]) ^ (((long) i3) * f200)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m194(boolean z) {
        int i = f197 + 7;
        int i2 = i % 128;
        f198 = i2;
        int i3 = i % 2;
        this.f204 = z;
        int i4 = i2 + 85;
        f197 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m196(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
        int i = f197 + 85;
        f198 = i % 128;
        char c = i % 2 == 0 ? '^' : '\\';
        this.f202 = iSAdQualityDeviceIdType;
        if (c != '\\') {
            int i2 = 58 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m193(Map<String, String> map) {
        int i = f198 + 21;
        int i2 = i % 128;
        f197 = i2;
        char c = i % 2 != 0 ? 'I' : '\t';
        this.f203 = map;
        if (c == 'I') {
            int i3 = 92 / 0;
        }
        int i4 = i2 + 51;
        f198 = i4 % 128;
        int i5 = i4 % 2;
    }
}
