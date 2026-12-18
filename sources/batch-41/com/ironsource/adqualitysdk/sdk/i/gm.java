package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.widget.ExpandableListView;
import com.five_corp.ad.FiveAd;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gm extends gi {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f29 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f30 = 27186;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f31 = 3711;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f32 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f33 = 27860;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f34 = 45008;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        bp bpVar = new bp(mo28());
        int i = f29 + 63;
        f32 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return bpVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m36(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.ﾒ) {
            char[] cArr2 = new char[cArr.length];
            m.ﾇ = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i2 = m.ﾇ;
                if (i2 < cArr.length) {
                    cArr3[0] = cArr[i2];
                    cArr3[1] = cArr[i2 + 1];
                    int i3 = 58224;
                    for (int i4 = 0; i4 < 16; i4++) {
                        char c = cArr3[1];
                        char c2 = cArr3[0];
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f31)) ^ ((c2 >>> 5) + f33)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f30) ^ ((c3 + i3) ^ ((c3 << 4) + f34))));
                        i3 -= 40503;
                    }
                    int i5 = m.ﾇ;
                    cArr2[i5] = cArr3[0];
                    cArr2[i5 + 1] = cArr3[1];
                    m.ﾇ = i5 + 2;
                } else {
                    str2 = new String(cArr2, 0, i);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f32 + 85;
        f29 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        String strIntern = m36("\ue3f2ѱ願Ⱘ\uf0c8ᇜ\ue45f\uec2e꽧袇≂렩麇拤亍➸♉槀㤋錹䬿ၳ䁫\ue1de", !(i % 2 == 0) ? ExpandableListView.getPackedPositionGroup(0L) + 23 : 90 / ExpandableListView.getPackedPositionGroup(1L)).intern();
        int i2 = f29 + 69;
        f32 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i2 % 2 != 0)) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f32 + 1;
        f29 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        return m36("\uf0c8ᇜ\ue45f\uec2e亍➸", i % 2 == 0 ? 28 % Color.red(1) : Color.red(0) + 6).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f32 + 85;
        f29 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            return FiveAd.class;
        }
        int i2 = 60 / 0;
        return FiveAd.class;
    }
}
