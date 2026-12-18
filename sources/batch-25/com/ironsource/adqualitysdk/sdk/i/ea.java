package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ea extends ee {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f681 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f682 = -4155701035263706019L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f683 = {'.'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f684;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ee f685;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f686;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m860(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f683[i2 + i3]) ^ (((long) i3) * f682)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r0.equals(r6.f685) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (r6.f685 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        r0 = r5.f686;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        r4 = 'Y';
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        r4 = '2';
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r6 = r6.f686;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005b, code lost:
    
        if (r4 == 'Y') goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        if (r6 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
    
        r6 = com.ironsource.adqualitysdk.sdk.i.ea.f681 + 19;
        com.ironsource.adqualitysdk.sdk.i.ea.f684 = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        return r0.equals(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 33
            if (r5 != r6) goto L7
            r1 = 88
            goto L8
        L7:
            r1 = r0
        L8:
            r2 = 1
            r3 = 0
            if (r1 == r0) goto L1a
            int r6 = com.ironsource.adqualitysdk.sdk.i.ea.f681
            int r6 = r6 + 27
            int r0 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.ea.f684 = r0
            int r6 = r6 % 2
            if (r6 == 0) goto L19
            return r3
        L19:
            return r2
        L1a:
            if (r6 == 0) goto L74
            int r0 = com.ironsource.adqualitysdk.sdk.i.ea.f684
            int r0 = r0 + 5
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ea.f681 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L70
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.ea> r0 = com.ironsource.adqualitysdk.sdk.i.ea.class
            java.lang.Class r1 = r6.getClass()
            if (r0 == r1) goto L31
            goto L74
        L31:
            com.ironsource.adqualitysdk.sdk.i.ea r6 = (com.ironsource.adqualitysdk.sdk.i.ea) r6
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r5.f685
            if (r0 == 0) goto L4a
            int r1 = com.ironsource.adqualitysdk.sdk.i.ea.f681
            int r1 = r1 + 35
            int r4 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.ea.f684 = r4
            int r1 = r1 % 2
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r6.f685
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4f
            goto L4e
        L4a:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r6.f685
            if (r0 == 0) goto L4f
        L4e:
            return r3
        L4f:
            java.lang.String r0 = r5.f686
            r1 = 89
            if (r0 == 0) goto L57
            r4 = r1
            goto L59
        L57:
            r4 = 50
        L59:
            java.lang.String r6 = r6.f686
            if (r4 == r1) goto L6b
            if (r6 != 0) goto L6a
            int r6 = com.ironsource.adqualitysdk.sdk.i.ea.f681
            int r6 = r6 + 19
            int r0 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.ea.f684 = r0
            int r6 = r6 % 2
            return r2
        L6a:
            return r3
        L6b:
            boolean r6 = r0.equals(r6)
            return r6
        L70:
            r6 = 0
            throw r6     // Catch: java.lang.Throwable -> L72
        L72:
            r6 = move-exception
            throw r6
        L74:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ea.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        ee eeVar = this.f685;
        int iHashCode2 = 0;
        if (eeVar == null) {
            iHashCode = 0;
        } else {
            int i = f681 + 51;
            f684 = i % 128;
            int i2 = i % 2;
            iHashCode = eeVar.hashCode();
        }
        int i3 = iHashCode * 31;
        String str = this.f686;
        if (str != null) {
            int i4 = f684 + R$styleable.AppCompatTheme_windowActionModeOverlay;
            f681 = i4 % 128;
            if (i4 % 2 == 0) {
                str.hashCode();
                throw null;
            }
            iHashCode2 = str.hashCode();
        } else {
            int i5 = f681 + R$styleable.AppCompatTheme_windowMinWidthMinor;
            f684 = i5 % 128;
            int i6 = i5 % 2;
        }
        return i3 + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f685.toString());
        sb.append(m860((ViewConfiguration.getScrollBarSize() >> 8) + 1, View.MeasureSpec.makeMeasureSpec(0, 0), (char) KeyEvent.normalizeMetaState(0)).intern());
        sb.append(this.f686);
        String string = sb.toString();
        int i = f684 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f681 = i % 128;
        if ((i % 2 == 0 ? '&' : 'H') == 'H') {
            return string;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        int i = f681 + 39;
        f684 = i % 128;
        if (i % 2 != 0) {
            boolean z = this.f685.m873(drVar, cpVar).m832() instanceof cp;
            throw null;
        }
        Object objM832 = this.f685.m873(drVar, cpVar).m832();
        if (objM832 instanceof cp) {
            return new du(((cp) objM832).ｋ(this.f686));
        }
        try {
            du duVar = new du(objM832.getClass().getDeclaredField(this.f686).get(objM832));
            int i2 = f681 + 67;
            f684 = i2 % 128;
            if ((i2 % 2 != 0 ? '0' : 'V') == 'V') {
                return duVar;
            }
            throw null;
        } catch (Exception unused) {
            return new du(null);
        }
    }

    public ea(ee eeVar, String str, dm dmVar) {
        super(dmVar);
        this.f685 = eeVar;
        this.f686 = str;
    }
}
