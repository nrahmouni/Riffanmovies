package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dv extends ee {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f646 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int[] f647 = {1887979786, -1335051371, 661157473, -1453609702, -2060153849, 507214364, 1040902610, -300864089, -1772527112, 1737736699, -1795836688, 1715385225, 2030379516, 612648369, -407088790, -1163277759, 188810067, -620259010};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f648;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ee[] f649;

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final du mo839(dr drVar, cp cpVar) {
        ArrayList arrayList = new ArrayList();
        ee[] eeVarArr = this.f649;
        int length = eeVarArr.length;
        int i = 0;
        while (true) {
            if ((i < length ? (char) 3 : 'H') == 'H') {
                return new du(arrayList);
            }
            int i2 = f648 + 29;
            f646 = i2 % 128;
            if (i2 % 2 == 0) {
                arrayList.add(eeVarArr[i].m873(drVar, cpVar).m832());
                i += 81;
            } else {
                arrayList.add(eeVarArr[i].m873(drVar, cpVar).m832());
                i++;
            }
            int i3 = f646 + 51;
            f648 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final boolean equals(Object obj) {
        int i = f648;
        int i2 = i + 19;
        int i3 = i2 % 128;
        f646 = i3;
        int i4 = i2 % 2;
        if (this == obj) {
            int i5 = i3 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
            f648 = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (obj == null) {
            return false;
        }
        int i7 = i + 65;
        f646 = i7 % 128;
        int i8 = i7 % 2;
        if ((dv.class != obj.getClass() ? (char) 3 : (char) 28) != 3) {
            return Arrays.equals(this.f649, ((dv) obj).f649);
        }
        return false;
    }

    public final int hashCode() {
        int i = f648 + 77;
        f646 = i % 128;
        int i2 = i % 2;
        int iHashCode = Arrays.hashCode(this.f649);
        int i3 = f648 + 5;
        f646 = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m838(new int[]{1622603482, 2026269840}, (ViewConfiguration.getLongPressTimeout() >> 16) + 1).intern());
        sb.append(ee.m871(this.f649));
        sb.append(m838(new int[]{-1123341230, -382096324}, -Process.getGidForName("")).intern());
        String string = sb.toString();
        int i = f646 + 63;
        f648 = i % 128;
        if (!(i % 2 != 0)) {
            return string;
        }
        int i2 = 68 / 0;
        return string;
    }

    public dv(List<ee> list, dm dmVar) {
        super(dmVar);
        ee[] eeVarArr = new ee[list.size()];
        this.f649 = eeVarArr;
        list.toArray(eeVarArr);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m838(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f647.clone();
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
}
