package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class ej extends ee {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f735 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f736;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f737 = {44050, 35978};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f738 = 2205675406622319337L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ee f739;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private ee f740;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m883(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f737[i2 + i3]) ^ (((long) i3) * f738)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (r1.equals(r7.f739) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
    
        if ((r7.f739 == null) != true) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
    
        r1 = r6.f740;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
    
        if (r1 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
    
        r0 = com.ironsource.adqualitysdk.sdk.i.ej.f736 + 15;
        com.ironsource.adqualitysdk.sdk.i.ej.f735 = r0 % 128;
        r0 = r0 % 2;
        r7 = r7.f740;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0071, code lost:
    
        if (r0 == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0077, code lost:
    
        return r1.equals(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0078, code lost:
    
        r1.equals(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0082, code lost:
    
        if (r7.f740 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0084, code lost:
    
        r7 = 19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        r7 = 27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0088, code lost:
    
        if (r7 == 27) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008b, code lost:
    
        r7 = com.ironsource.adqualitysdk.sdk.i.ej.f735 + 99;
        com.ironsource.adqualitysdk.sdk.i.ej.f736 = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0095, code lost:
    
        if ((r7 % 2) != 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0098, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.ej.f736
            int r0 = r0 + 55
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ej.f735 = r1
            int r0 = r0 % 2
            r2 = 60
            if (r0 != 0) goto L11
            r0 = 63
            goto L12
        L11:
            r0 = r2
        L12:
            r3 = 0
            if (r0 != r2) goto L9d
            r0 = 0
            r2 = 1
            if (r6 != r7) goto L1b
            r4 = r0
            goto L1c
        L1b:
            r4 = r2
        L1c:
            if (r4 == 0) goto L9c
            if (r7 == 0) goto L9b
            int r1 = r1 + 53
            int r4 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.ej.f736 = r4
            int r1 = r1 % 2
            java.lang.Class r1 = r6.getClass()
            java.lang.Class r4 = r7.getClass()
            if (r1 == r4) goto L34
            goto L9b
        L34:
            com.ironsource.adqualitysdk.sdk.i.ej r7 = (com.ironsource.adqualitysdk.sdk.i.ej) r7
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r6.f739
            if (r1 == 0) goto L57
            int r4 = com.ironsource.adqualitysdk.sdk.i.ej.f735
            int r4 = r4 + 7
            int r5 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.ej.f736 = r5
            int r4 = r4 % 2
            if (r4 != 0) goto L4f
            com.ironsource.adqualitysdk.sdk.i.ee r4 = r7.f739
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L61
            goto L60
        L4f:
            com.ironsource.adqualitysdk.sdk.i.ee r7 = r7.f739
            r1.equals(r7)
            throw r3     // Catch: java.lang.Throwable -> L55
        L55:
            r7 = move-exception
            throw r7
        L57:
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r7.f739
            if (r1 == 0) goto L5d
            r1 = r0
            goto L5e
        L5d:
            r1 = r2
        L5e:
            if (r1 == r2) goto L61
        L60:
            return r0
        L61:
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r6.f740
            if (r1 == 0) goto L7e
            int r0 = com.ironsource.adqualitysdk.sdk.i.ej.f736
            int r0 = r0 + 15
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ej.f735 = r2
            int r0 = r0 % 2
            com.ironsource.adqualitysdk.sdk.i.ee r7 = r7.f740
            if (r0 == 0) goto L78
            boolean r7 = r1.equals(r7)
            return r7
        L78:
            r1.equals(r7)
            throw r3     // Catch: java.lang.Throwable -> L7c
        L7c:
            r7 = move-exception
            throw r7
        L7e:
            com.ironsource.adqualitysdk.sdk.i.ee r7 = r7.f740
            r1 = 27
            if (r7 != 0) goto L87
            r7 = 19
            goto L88
        L87:
            r7 = r1
        L88:
            if (r7 == r1) goto L8b
            return r2
        L8b:
            int r7 = com.ironsource.adqualitysdk.sdk.i.ej.f735
            int r7 = r7 + 99
            int r1 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.ej.f736 = r1
            int r7 = r7 % 2
            if (r7 != 0) goto L98
            return r0
        L98:
            throw r3     // Catch: java.lang.Throwable -> L99
        L99:
            r7 = move-exception
            throw r7
        L9b:
            return r0
        L9c:
            return r2
        L9d:
            throw r3     // Catch: java.lang.Throwable -> L9e
        L9e:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ej.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int i = f736 + 53;
        f735 = i % 128;
        int i2 = i % 2;
        ee eeVar = this.f739;
        int iHashCode = 0;
        int iHashCode2 = (!(eeVar != null) ? 0 : eeVar.hashCode()) * 31;
        ee eeVar2 = this.f740;
        if ((eeVar2 != null ? '^' : (char) 16) != '^') {
            int i3 = f735 + 67;
            f736 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            iHashCode = eeVar2.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m885().toString());
        sb.append(m883(Color.alpha(0) + 1, 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (44105 - (ViewConfiguration.getScrollDefaultDelay() >> 16))).intern());
        sb.append(m884().toString());
        sb.append(m883(1 - TextUtils.indexOf("", "", 0, 0), TextUtils.getCapsMode("", 0, 0) + 1, (char) (Color.red(0) + 36055)).intern());
        String string = sb.toString();
        int i = f735 + 3;
        f736 = i % 128;
        if ((i % 2 != 0 ? '_' : 'J') == 'J') {
            return string;
        }
        int i2 = 45 / 0;
        return string;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final ee m884() {
        int i = f735 + 63;
        f736 = i % 128;
        if (i % 2 == 0) {
            return this.f740;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final ee m885() {
        int i = f736 + 51;
        f735 = i % 128;
        if ((i % 2 == 0 ? (char) 20 : '$') == '$') {
            return this.f739;
        }
        throw null;
    }

    public ej(ee eeVar, ee eeVar2, dm dmVar) {
        super(dmVar);
        this.f739 = eeVar;
        this.f740 = eeVar2;
    }
}
