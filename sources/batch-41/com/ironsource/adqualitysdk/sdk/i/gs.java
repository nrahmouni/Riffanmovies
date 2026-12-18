package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import net.pubnative.lite.sdk.HyBid;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gs extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f57 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f58 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int[] f59 = {2013760218, 934759908, 1557682066, -308299489, -1257502641, 224526825, -471246202, -213778916, 1753786807, -1794159897, -766658886, -764257837, -2048462426, 890836688, 702450842, 264781632, 2082252847, 76831733};

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        bz bzVar = new bz(mo28());
        int i = f58 + 15;
        f57 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i % 2 != 0)) {
            return bzVar;
        }
        int i2 = 8 / 0;
        return bzVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m43(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f59.clone();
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
                    int i8 = d.ﻛ;
                    int i9 = d.ﾒ;
                    cArr[0] = (char) (i9 >>> 16);
                    cArr[1] = (char) i9;
                    int i10 = d.ｋ;
                    cArr[2] = (char) (i10 >>> 16);
                    cArr[3] = (char) i10;
                    d.ﾒ(iArr2);
                    int i11 = d.ﻛ;
                    cArr2[i11 << 1] = cArr[0];
                    cArr2[(i11 << 1) + 1] = cArr[1];
                    cArr2[(i11 << 1) + 2] = cArr[2];
                    cArr2[(i11 << 1) + 3] = cArr[3];
                    d.ﻛ = i11 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f58 + 53;
        f57 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m43(new int[]{-2124760158, 111146802, 565358376, -483624199, 1281634192, -1276368609, 1146758292, 1037720993, -338308489, 416421076, 2008065100, 1445628070, 1037282153, 776900434}, 28 - TextUtils.indexOf("", "", 0, 0)).intern();
        int i3 = f58 + 123;
        f57 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f58 + 43;
        f57 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m43(new int[]{565358376, -483624199, 1281634192, -1276368609, -353276556, 828725604}, 9 - ExpandableListView.getPackedPositionType(0L)).intern();
        int i3 = f57 + 35;
        f58 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 == 0 ? 'Q' : (char) 11) != 'Q') {
            return strIntern;
        }
        int i4 = 87 / 0;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f57 + 79;
        f58 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? (char) 4 : ' ') == ' ') {
            return HyBid.class;
        }
        throw null;
    }
}
