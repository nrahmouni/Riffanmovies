package com.ironsource.adqualitysdk.sdk.i;

import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dx extends ee {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f651 = {16, ' ', '.'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f652 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f653 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private el f654;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ee f655;

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        int i = f653 + 35;
        f652 = i % 128;
        int i2 = i % 2;
        du duVarM873 = this.f655.m873(drVar, cpVar);
        drVar.m818(this.f654.m890(), duVarM873.m832());
        int i3 = f653 + R$styleable.AppCompatTheme_toolbarStyle;
        f652 = i3 % 128;
        int i4 = i3 % 2;
        return duVarM873;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        if ((r5.f654 != null ? '0' : 'T') != 'T') goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dx.f652
            int r1 = r0 + 115
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dx.f653 = r2
            int r1 = r1 % 2
            r1 = 1
            r2 = 0
            if (r4 != r5) goto L22
            int r0 = r0 + 43
            int r5 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dx.f653 = r5
            int r0 = r0 % 2
            r5 = 52
            if (r0 != 0) goto L1d
            r0 = 24
            goto L1e
        L1d:
            r0 = r5
        L1e:
            if (r0 == r5) goto L21
            return r2
        L21:
            return r1
        L22:
            if (r5 == 0) goto L7c
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.dx> r0 = com.ironsource.adqualitysdk.sdk.i.dx.class
            java.lang.Class r3 = r5.getClass()
            if (r0 == r3) goto L2e
            r0 = r2
            goto L2f
        L2e:
            r0 = r1
        L2f:
            if (r0 == 0) goto L7c
            com.ironsource.adqualitysdk.sdk.i.dx r5 = (com.ironsource.adqualitysdk.sdk.i.dx) r5
            com.ironsource.adqualitysdk.sdk.i.el r0 = r4.f654
            if (r0 == 0) goto L4a
            com.ironsource.adqualitysdk.sdk.i.el r3 = r5.f654
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L57
            int r5 = com.ironsource.adqualitysdk.sdk.i.dx.f653
            int r5 = r5 + 77
            int r0 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.dx.f652 = r0
            int r5 = r5 % 2
            goto L56
        L4a:
            com.ironsource.adqualitysdk.sdk.i.el r0 = r5.f654
            r3 = 84
            if (r0 == 0) goto L53
            r0 = 48
            goto L54
        L53:
            r0 = r3
        L54:
            if (r0 == r3) goto L57
        L56:
            return r2
        L57:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r4.f655
            if (r0 == 0) goto L5d
            r3 = r2
            goto L5e
        L5d:
            r3 = r1
        L5e:
            if (r3 == r1) goto L71
            int r1 = com.ironsource.adqualitysdk.sdk.i.dx.f653
            int r1 = r1 + 29
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dx.f652 = r2
            int r1 = r1 % 2
            com.ironsource.adqualitysdk.sdk.i.ee r5 = r5.f655
            boolean r5 = r0.equals(r5)
            return r5
        L71:
            com.ironsource.adqualitysdk.sdk.i.ee r5 = r5.f655
            if (r5 != 0) goto L77
            r5 = r2
            goto L78
        L77:
            r5 = r1
        L78:
            if (r5 == 0) goto L7b
            return r2
        L7b:
            return r1
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dx.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        el elVar = this.f654;
        int iHashCode = 0;
        int iHashCode2 = (elVar != null ? elVar.hashCode() : 0) * 31;
        ee eeVar = this.f655;
        if (eeVar != null) {
            int i = f652 + 43;
            f653 = i % 128;
            if ((i % 2 == 0 ? 'W' : (char) 22) != 22) {
                int i2 = 58 / 0;
                iHashCode = eeVar.hashCode();
            } else {
                iHashCode = eeVar.hashCode();
            }
        } else {
            int i3 = f653 + 11;
            f652 = i3 % 128;
            int i4 = i3 % 2;
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f654);
        sb.append(m841(true, new int[]{0, 3, 0, 1}, "\u0000\u0000\u0001").intern());
        sb.append(this.f655);
        String string = sb.toString();
        int i = f652 + 37;
        f653 = i % 128;
        if (i % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final el m842() {
        int i = f653 + 15;
        f652 = i % 128;
        if (i % 2 == 0) {
            return this.f654;
        }
        int i2 = 41 / 0;
        return this.f654;
    }

    public dx(el elVar, ee eeVar, dm dmVar) {
        super(dmVar);
        this.f654 = elVar;
        this.f655 = eeVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m841(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f651, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }
}
