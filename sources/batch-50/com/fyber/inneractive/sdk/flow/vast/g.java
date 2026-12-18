package com.fyber.inneractive.sdk.flow.vast;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.model.vast.r;
import com.fyber.inneractive.sdk.model.vast.t;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g implements Comparator {
    public final int a;
    public final int b;
    public final int c;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num;
        r rVar = (r) obj;
        r rVar2 = (r) obj2;
        int i = 1;
        if (!TextUtils.equals("VPAID", rVar2.f)) {
            if (TextUtils.equals("VPAID", rVar.f)) {
                return 1;
            }
            Integer num2 = rVar.e;
            int iIntValue = num2 == null ? 0 : num2.intValue();
            Integer num3 = rVar2.e;
            int iIntValue2 = num3 == null ? 0 : num3.intValue();
            int i2 = this.a;
            if (iIntValue2 <= i2 || iIntValue > i2) {
                if (iIntValue > i2 && iIntValue2 <= i2) {
                    return 1;
                }
                t tVarA = t.a(rVar2.d);
                t tVar = t.MEDIA_TYPE_MP4;
                if (tVarA == tVar) {
                    num = 3;
                } else if (tVarA == t.MEDIA_TYPE_3GPP) {
                    num = 2;
                } else {
                    num = tVarA == t.MEDIA_TYPE_WEBM ? i : -1;
                }
                t tVarA2 = t.a(rVar.d);
                if (tVarA2 == tVar) {
                    i = 3;
                } else if (tVarA2 == t.MEDIA_TYPE_3GPP) {
                    i = 2;
                } else if (tVarA2 != t.MEDIA_TYPE_WEBM) {
                    i = -1;
                }
                int iCompareTo = num.compareTo(i);
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                if (iIntValue < iIntValue2) {
                    return 1;
                }
                if (iIntValue <= iIntValue2) {
                    Integer num4 = rVar.b;
                    int iIntValue3 = num4 == null ? 0 : num4.intValue();
                    Integer num5 = rVar.c;
                    int iIntValue4 = num5 == null ? 0 : num5.intValue();
                    Integer num6 = rVar2.b;
                    int iIntValue5 = num6 == null ? 0 : num6.intValue();
                    Integer num7 = rVar2.c;
                    int i3 = iIntValue3 * iIntValue4;
                    int iIntValue6 = iIntValue5 * (num7 == null ? 0 : num7.intValue());
                    int i4 = this.b * this.c;
                    int iAbs = Math.abs(i3 - i4);
                    int iAbs2 = Math.abs(iIntValue6 - i4);
                    if (iAbs >= iAbs2) {
                        return iAbs > iAbs2 ? 1 : 0;
                    }
                }
            }
        }
        return -1;
    }

    public g(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
