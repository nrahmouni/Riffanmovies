package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fk extends fq {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f810 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f811 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f812 = {'{', '\n', ' ', '}'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f813 = 2;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private fq[] f814;

    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    public final du mo908(dr drVar, cp cpVar) {
        du duVar = new du(null);
        dr drVar2 = new dr(drVar);
        fq[] fqVarArr = this.f814;
        int length = fqVarArr.length;
        int i = 0;
        while (i < length) {
            duVar = fqVarArr[i].mo908(drVar2, cpVar);
            if (duVar.m835()) {
                break;
            }
            int i2 = f811 + 9;
            f810 = i2 % 128;
            int i3 = i2 % 2;
            if (!(!duVar.m833())) {
                break;
            }
            int i4 = f811 + 47;
            f810 = i4 % 128;
            int i5 = i4 % 2;
            if (duVar.m829()) {
                break;
            }
            i++;
            int i6 = f810 + 89;
            f811 = i6 % 128;
            int i7 = i6 % 2;
        }
        return duVar;
    }

    public final boolean equals(Object obj) {
        if ((this == obj ? (char) 19 : '8') == 19) {
            return true;
        }
        if (!(obj == null)) {
            int i = f810 + 71;
            f811 = i % 128;
            if (i % 2 != 0) {
                obj.getClass();
                throw null;
            }
            if (fk.class == obj.getClass()) {
                fq[] fqVarArr = this.f814;
                fq[] fqVarArr2 = ((fk) obj).f814;
                if (fqVarArr != null) {
                    return fqVarArr.equals(fqVarArr2);
                }
                if (fqVarArr2 != null) {
                    return false;
                }
                int i2 = f810 + 13;
                f811 = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if ((r4.f814 != null ? '\b' : 'Q') != 'Q') goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r4.f814 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        r1 = r1 + 47;
        com.ironsource.adqualitysdk.sdk.i.fk.f810 = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        return r4.f814.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.fk.f810
            int r0 = r0 + 119
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fk.f811 = r1
            int r0 = r0 % 2
            r2 = 0
            if (r0 == 0) goto Lf
            r0 = r2
            goto L10
        Lf:
            r0 = 1
        L10:
            if (r0 == 0) goto L1f
            com.ironsource.adqualitysdk.sdk.i.fq[] r0 = r4.f814
            r3 = 81
            if (r0 == 0) goto L1b
            r0 = 8
            goto L1c
        L1b:
            r0 = r3
        L1c:
            if (r0 == r3) goto L35
            goto L26
        L1f:
            com.ironsource.adqualitysdk.sdk.i.fq[] r0 = r4.f814
            r3 = 32
            int r3 = r3 / r2
            if (r0 == 0) goto L35
        L26:
            int r1 = r1 + 47
            int r0 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.fk.f810 = r0
            int r1 = r1 % 2
            com.ironsource.adqualitysdk.sdk.i.fq[] r0 = r4.f814
            int r0 = r0.hashCode()
            return r0
        L35:
            return r2
        L36:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fk.hashCode():int");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m909((byte) (42 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0001\u0000", 2 - TextUtils.getOffsetBefore("", 0)).intern());
        fq[] fqVarArr = this.f814;
        int length = fqVarArr.length;
        int i = 0;
        while (true) {
            if (!(i < length)) {
                sb.append(m909((byte) (View.resolveSizeAndState(0, 0, 0) + 38), "£", -TextUtils.indexOf((CharSequence) "", '0')).intern());
                String string = sb.toString();
                int i2 = f810 + 21;
                f811 = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }
            int i4 = f810 + 73;
            f811 = i4 % 128;
            int i5 = i4 % 2;
            fq fqVar = fqVarArr[i];
            sb.append(m909((byte) (13 - TextUtils.indexOf("", "")), "----", 4 - TextUtils.indexOf("", "", 0)).intern());
            sb.append(fqVar.toString());
            sb.append(m909((byte) (75 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "T", View.resolveSizeAndState(0, 0, 0) + 1).intern());
            i++;
        }
    }

    public fk(List<fq> list) {
        fq[] fqVarArr = new fq[list.size()];
        this.f814 = fqVarArr;
        list.toArray(fqVarArr);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m909(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f812;
            char c = f813;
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
}
