package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import com.yandex.mobile.ads.common.MobileAds;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ha extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f86 = -7286542616561203748L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f87 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f88 = 1;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f88 + 89;
        f87 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m51("얥㋔⭠⎃\u181dႩ", 63337 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern();
        int i3 = f87 + 77;
        f88 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i3 % 2 == 0)) {
            return strIntern;
        }
        int i4 = 23 / 0;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m51(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.ﾇ) {
            g.ﾒ = i;
            char[] cArr2 = new char[cArr.length];
            g.ｋ = 0;
            while (true) {
                int i2 = g.ｋ;
                if (i2 < cArr.length) {
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f86);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f88 + 61;
        f87 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        String strIntern = m51("얿饮簋퍥뛑ᗬ\ue89c侳⍑虡敐㣎鿯犇톣땃ࡩ\uef5f䈷⇟蓫寓㽁鉨焉퐤ꯁ\u0efd\uedde䂘\u2455ﭽ帕㷍郣瞪쪬깞", (i % 2 != 0 ? '@' : 'I') != '@' ? ExpandableListView.getPackedPositionChild(0L) + 23774 : 27989 >> ExpandableListView.getPackedPositionChild(1L)).intern();
        int i2 = f88 + 87;
        f87 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i2 % 2 != 0)) {
            return strIntern;
        }
        int i3 = 38 / 0;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f87 + 81;
        f88 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? '>' : '#') == '#') {
            return MobileAds.class;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        cj cjVar = new cj(mo28());
        int i = f88 + 55;
        f87 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return cjVar;
    }
}
