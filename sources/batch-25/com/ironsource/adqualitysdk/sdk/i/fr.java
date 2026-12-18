package com.ironsource.adqualitysdk.sdk.i;

import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fr extends fq {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f843 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f844;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f845 = {'i', 215, 221, 182, 145, 'w', 225, 20, '$'};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ee f846;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private fq f847;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ee f848;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private ee f849;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            int i = f844 + 3;
            f843 = i % 128;
            int i2 = i % 2;
            if ((fr.class != obj.getClass() ? (char) 29 : '<') != 29) {
                fr frVar = (fr) obj;
                ee eeVar = this.f846;
                if (eeVar == null ? frVar.f846 != null : !eeVar.equals(frVar.f846)) {
                    return false;
                }
                ee eeVar2 = this.f848;
                if ((eeVar2 != null ? (char) 15 : 'T') == 15 ? !eeVar2.equals(frVar.f848) : frVar.f848 != null) {
                    return false;
                }
                ee eeVar3 = this.f849;
                if (!(eeVar3 == null) ? eeVar3.equals(frVar.f849) : frVar.f849 == null) {
                    return false;
                }
                fq fqVar = this.f847;
                if (fqVar != null) {
                    int i3 = f843 + 67;
                    f844 = i3 % 128;
                    int i4 = i3 % 2;
                    return fqVar.equals(frVar.f847);
                }
                if (frVar.f847 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static du m917(ee eeVar, dr drVar, cp cpVar) {
        int i = f843 + 79;
        f844 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        if (eeVar != null) {
            return eeVar.m873(drVar, cpVar);
        }
        du duVar = new du(null);
        int i2 = f843 + 73;
        f844 = i2 % 128;
        int i3 = i2 % 2;
        return duVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m918(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f845, i, cArr, 0, i2);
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

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        ee eeVar = this.f846;
        int iHashCode3 = 0;
        if (eeVar != null) {
            int i = f844 + 13;
            f843 = i % 128;
            int i2 = i % 2;
            iHashCode = eeVar.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = iHashCode * 31;
        ee eeVar2 = this.f848;
        if ((eeVar2 != null ? (char) 28 : '1') != '1') {
            iHashCode2 = eeVar2.hashCode();
        } else {
            int i4 = f843 + 17;
            f844 = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        }
        int i6 = (i3 + iHashCode2) * 31;
        ee eeVar3 = this.f849;
        int iHashCode4 = (i6 + (!(eeVar3 != null) ? 0 : eeVar3.hashCode())) * 31;
        fq fqVar = this.f847;
        if (fqVar != null) {
            int i7 = f843 + 91;
            f844 = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = fqVar.hashCode();
        }
        return iHashCode4 + iHashCode3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m918(false, new int[]{0, 5, R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu, 0}, "\u0001\u0001\u0001\u0000\u0000").intern());
        ee eeVar = this.f846;
        if ((eeVar != null ? 'a' : (char) 14) == 'a') {
            sb.append(eeVar);
            int i = f843 + 67;
            f844 = i % 128;
            int i2 = i % 2;
        }
        sb.append(m918(false, new int[]{5, 2, 180, 0}, "\u0001\u0001").intern());
        sb.append(this.f848);
        sb.append(m918(false, new int[]{5, 2, 180, 0}, "\u0001\u0001").intern());
        ee eeVar2 = this.f849;
        if (eeVar2 != null) {
            int i3 = f844 + 63;
            f843 = i3 % 128;
            int i4 = i3 % 2;
            sb.append(eeVar2);
        }
        sb.append(m918(false, new int[]{7, 2, 0, 2}, "\u0001\u0001").intern());
        sb.append(this.f847);
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    public final du mo908(dr drVar, cp cpVar) {
        m917(this.f846, drVar, cpVar);
        while (true) {
            if (this.f848.m873(drVar, cpVar).m836()) {
                du duVarMo908 = this.f847.mo908(drVar, cpVar);
                if ((!duVarMo908.m833() ? 'S' : '\'') == '\'') {
                    break;
                }
                int i = f844 + 45;
                f843 = i % 128;
                if ((i % 2 == 0 ? ']' : (char) 21) == ']') {
                    duVarMo908.m835();
                    throw null;
                }
                if (duVarMo908.m835()) {
                    return duVarMo908;
                }
                m917(this.f849, drVar, cpVar);
                int i2 = f843 + 95;
                f844 = i2 % 128;
                int i3 = i2 % 2;
            } else {
                break;
            }
        }
        return new du(null);
    }

    public fr(ee eeVar, ee eeVar2, ee eeVar3, fq fqVar) {
        this.f846 = eeVar;
        this.f848 = eeVar2;
        this.f849 = eeVar3;
        this.f847 = fqVar;
    }
}
