package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fu extends fq {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f863 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f864 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f865 = 175;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private fq f866;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ee f867;

    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    public final du mo908(dr drVar, cp cpVar) {
        du duVarMo908;
        do {
            if ((this.f867.m873(drVar, cpVar).m836() ? (char) 28 : '6') != '6') {
                int i = f864 + 85;
                f863 = i % 128;
                int i2 = i % 2;
                duVarMo908 = this.f866.mo908(drVar, cpVar);
                if (!duVarMo908.m833()) {
                    int i3 = f864 + R$styleable.AppCompatTheme_textColorSearchUrl;
                    f863 = i3 % 128;
                    int i4 = i3 % 2;
                    continue;
                }
            }
            return new du(null);
        } while (!duVarMo908.m835());
        return duVarMo908;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r1.equals(r5.f867) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if ((r5.f867 != null ? 'Q' : '^') != 'Q') goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        r1 = r4.f866;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003e, code lost:
    
        if (r1 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0042, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        if (r3 == true) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0047, code lost:
    
        if (r5.f866 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004b, code lost:
    
        r0 = com.ironsource.adqualitysdk.sdk.i.fu.f864 + 15;
        com.ironsource.adqualitysdk.sdk.i.fu.f863 = r0 % 128;
        r0 = r0 % 2;
        r5 = r5.f866;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0057, code lost:
    
        if (r0 == 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005d, code lost:
    
        return r1.equals(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        r1.equals(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0062, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 36
            if (r4 != r5) goto L6
            r1 = r0
            goto L8
        L6:
            r1 = 44
        L8:
            r2 = 1
            if (r1 == r0) goto L66
            r0 = 0
            if (r5 == 0) goto L65
            int r1 = com.ironsource.adqualitysdk.sdk.i.fu.f863
            int r1 = r1 + 27
            int r3 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.fu.f864 = r3
            int r1 = r1 % 2
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.fu> r1 = com.ironsource.adqualitysdk.sdk.i.fu.class
            java.lang.Class r3 = r5.getClass()
            if (r1 == r3) goto L21
            goto L65
        L21:
            com.ironsource.adqualitysdk.sdk.i.fu r5 = (com.ironsource.adqualitysdk.sdk.i.fu) r5
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r4.f867
            if (r1 == 0) goto L30
            com.ironsource.adqualitysdk.sdk.i.ee r3 = r5.f867
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3c
            goto L65
        L30:
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r5.f867
            r3 = 81
            if (r1 == 0) goto L38
            r1 = r3
            goto L3a
        L38:
            r1 = 94
        L3a:
            if (r1 == r3) goto L65
        L3c:
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r4.f866
            if (r1 == 0) goto L42
            r3 = r2
            goto L43
        L42:
            r3 = r0
        L43:
            if (r3 == r2) goto L4b
            com.ironsource.adqualitysdk.sdk.i.fq r5 = r5.f866
            if (r5 != 0) goto L4a
            return r2
        L4a:
            return r0
        L4b:
            int r0 = com.ironsource.adqualitysdk.sdk.i.fu.f864
            int r0 = r0 + 15
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fu.f863 = r2
            int r0 = r0 % 2
            com.ironsource.adqualitysdk.sdk.i.fq r5 = r5.f866
            if (r0 == 0) goto L5e
            boolean r5 = r1.equals(r5)
            return r5
        L5e:
            r1.equals(r5)
            r5 = 0
            throw r5     // Catch: java.lang.Throwable -> L63
        L63:
            r5 = move-exception
            throw r5
        L65:
            return r0
        L66:
            int r5 = com.ironsource.adqualitysdk.sdk.i.fu.f863
            int r5 = r5 + 51
            int r0 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.fu.f864 = r0
            int r5 = r5 % 2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fu.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        ee eeVar = this.f867;
        if ((eeVar != null ? 'G' : '\"') != 'G') {
            iHashCode = 0;
        } else {
            int i = f863 + 61;
            f864 = i % 128;
            int i2 = i % 2;
            iHashCode = eeVar.hashCode();
            int i3 = f863 + R$styleable.AppCompatTheme_windowActionModeOverlay;
            f864 = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = iHashCode * 31;
        fq fqVar = this.f866;
        return i5 + ((fqVar != null ? (char) 16 : '\b') != '\b' ? fqVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m922((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 3, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 8, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 262, "\u0012\u0011 \uffd1\uffc9\u000e\u0015", true).intern());
        sb.append(this.f867);
        sb.append(m922((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, 2 - TextUtils.indexOf("", "", 0), KeyEvent.getDeadChar(0, 0) + 211, "\u0005￼", true).intern());
        sb.append(this.f866);
        String string = sb.toString();
        int i = f863 + 83;
        f864 = i % 128;
        if (!(i % 2 != 0)) {
            return string;
        }
        throw null;
    }

    public fu(ee eeVar, fq fqVar) {
        this.f867 = eeVar;
        this.f866 = fqVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m922(int i, int i2, int i3, String str, boolean z) {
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
                cArr2[i5] = (char) (cArr2[i5] - f865);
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
}
