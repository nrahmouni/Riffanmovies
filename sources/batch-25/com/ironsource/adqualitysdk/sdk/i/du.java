package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.view.KeyEvent;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class du {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f639 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f640 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f641 = 3675794903966310633L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f642;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f643;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f644;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Object f645;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m835() {
        int i = f639 + 35;
        int i2 = i % 128;
        f640 = i2;
        int i3 = i % 2;
        boolean z = this.f642;
        int i4 = i2 + 97;
        f639 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Number m837() {
        int i = f640;
        int i2 = i + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        int i3 = i2 % 128;
        f639 = i3;
        int i4 = i2 % 2;
        Object obj = this.f645;
        if ((obj instanceof Integer ? 'U' : (char) 27) == 'U') {
            return (Integer) obj;
        }
        if ((obj instanceof Long ? '(' : 'Y') != 'Y') {
            int i5 = i3 + 97;
            f640 = i5 % 128;
            int i6 = i5 % 2;
            return (Long) obj;
        }
        if (!(obj instanceof Double)) {
            return null;
        }
        int i7 = i + 67;
        f639 = i7 % 128;
        Double d = (Double) obj;
        if (i7 % 2 != 0) {
            return d;
        }
        int i8 = 58 / 0;
        return d;
    }

    public final String toString() {
        int i = f640 + 73;
        f639 = i % 128;
        int i2 = i % 2;
        if (!(this.f645 instanceof String)) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f645);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m828("惋", (Process.myPid() >> 22) + 55201).intern());
        sb2.append(this.f645);
        sb2.append(m828("惋", 55200 - ((byte) KeyEvent.getModifierMetaStateMask())).intern());
        String string = sb2.toString();
        int i3 = f640 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f639 = i3 % 128;
        if ((i3 % 2 == 0 ? '\'' : 'T') == 'T') {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final boolean m829() {
        int i = f640;
        int i2 = i + 37;
        f639 = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.f644;
        int i4 = i + 79;
        f639 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final du m830() {
        int i = f640;
        int i2 = i + 29;
        f639 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        this.f643 = true;
        int i3 = i + 7;
        f639 = i3 % 128;
        if (i3 % 2 != 0) {
            return this;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final du m831() {
        int i = f639 + 85;
        int i2 = i % 128;
        f640 = i2;
        int i3 = i % 2;
        this.f644 = true;
        int i4 = i2 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f639 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return this;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m832() {
        int i = f640 + 89;
        f639 = i % 128;
        if ((i % 2 == 0 ? '_' : '2') != '_') {
            return this.f645;
        }
        int i2 = 61 / 0;
        return this.f645;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean m833() {
        int i = f639 + 45;
        int i2 = i % 128;
        f640 = i2;
        int i3 = i % 2;
        boolean z = this.f643;
        int i4 = i2 + 9;
        f639 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final du m834(boolean z) {
        int i = f640 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        int i2 = i % 128;
        f639 = i2;
        int i3 = i % 2;
        this.f642 = z;
        int i4 = i2 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f640 = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
    
        if ((((java.lang.Double) r0).doubleValue() != 1.0d) != true) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0092, code lost:
    
        if (((java.lang.Double) r0).doubleValue() != 0.0d) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
    
        r0 = com.ironsource.adqualitysdk.sdk.i.du.f639 + 13;
        com.ironsource.adqualitysdk.sdk.i.du.f640 = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009f, code lost:
    
        return false;
     */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m836() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f645
            r1 = 0
            if (r0 != 0) goto L16
            int r0 = com.ironsource.adqualitysdk.sdk.i.du.f640
            int r0 = r0 + 51
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.du.f639 = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L12
            return r1
        L12:
            r0 = 0
            throw r0     // Catch: java.lang.Throwable -> L14
        L14:
            r0 = move-exception
            throw r0
        L16:
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L21
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L21:
            boolean r2 = r0 instanceof java.lang.Integer
            r3 = 1
            if (r2 == 0) goto L28
            r2 = r3
            goto L29
        L28:
            r2 = r1
        L29:
            if (r2 == 0) goto L3f
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L3e
            int r0 = com.ironsource.adqualitysdk.sdk.i.du.f640
            int r0 = r0 + 79
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.du.f639 = r1
            int r0 = r0 % 2
            return r3
        L3e:
            return r1
        L3f:
            boolean r2 = r0 instanceof java.lang.Long
            if (r2 == 0) goto L66
            java.lang.Long r0 = (java.lang.Long) r0
            long r4 = r0.longValue()
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L65
            int r0 = com.ironsource.adqualitysdk.sdk.i.du.f639
            int r0 = r0 + 111
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.du.f640 = r2
            int r0 = r0 % 2
            r2 = 33
            if (r0 == 0) goto L60
            r0 = 95
            goto L61
        L60:
            r0 = r2
        L61:
            if (r0 == r2) goto L64
            goto L65
        L64:
            r1 = r3
        L65:
            return r1
        L66:
            boolean r2 = r0 instanceof java.lang.Double
            if (r2 == 0) goto La0
            int r2 = com.ironsource.adqualitysdk.sdk.i.du.f639
            int r2 = r2 + 111
            int r4 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.du.f640 = r4
            int r2 = r2 % 2
            if (r2 == 0) goto L88
            java.lang.Double r0 = (java.lang.Double) r0
            double r4 = r0.doubleValue()
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L84
            r0 = r3
            goto L85
        L84:
            r0 = r1
        L85:
            if (r0 == r3) goto L94
            goto L9f
        L88:
            java.lang.Double r0 = (java.lang.Double) r0
            double r4 = r0.doubleValue()
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L9f
        L94:
            int r0 = com.ironsource.adqualitysdk.sdk.i.du.f639
            int r0 = r0 + 13
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.du.f640 = r1
            int r0 = r0 % 2
            return r3
        L9f:
            return r1
        La0:
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto Lbe
            int r2 = com.ironsource.adqualitysdk.sdk.i.du.f639
            int r2 = r2 + 11
            int r4 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.du.f640 = r4
            int r2 = r2 % 2
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 4
            if (r0 != 0) goto Lb9
            r0 = r2
            goto Lbb
        Lb9:
            r0 = 71
        Lbb:
            if (r0 == r2) goto Lbe
            return r1
        Lbe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.du.m836():boolean");
    }

    public du(Object obj) {
        this.f645 = obj;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m828(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f641);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }
}
