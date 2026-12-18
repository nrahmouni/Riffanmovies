package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import com.facebook.ads.AdSettings;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gh extends gi {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f6 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f7 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f8 = -6771820301133283168L;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class mo29() {
        int i = f7 + 115;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f6 = i2;
        if (!(i % 2 == 0)) {
            int i3 = 45 / 0;
        }
        int i4 = i2 + 23;
        f7 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return AdSettings.class;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m26(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f8, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f8));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String mo27() {
        int i = f6 + 117;
        f7 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        return m26("讇軦ᣟ⚟诤踩᧲❑襡趧᭼⊚軥謩Ự—谩蚧ၻ⾌膩萇ᏻ\u2d2c蝢莲ᕫ⢖蓩脡࣬", i % 2 != 0 ? View.combineMeasuredStates(0, 0) : View.combineMeasuredStates(1, 0)).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String mo28() {
        int i = f6 + 105;
        f7 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? 'c' : ':') != ':') {
            m26("䌥\uddad檴\ud9a2䍃\udd6c殗\ud827䇇\udee2椛\udda9", TextUtils.getTrimmedLength("")).intern();
            throw null;
        }
        String strIntern = m26("䌥\uddad檴\ud9a2䍃\udd6c殗\ud827䇇\udee2椛\udda9", TextUtils.getTrimmedLength("")).intern();
        int i2 = f6 + 35;
        f7 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg mo30() {
        bn bnVar = new bn(mo28());
        int i = f6 + 5;
        f7 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? 'D' : 'A') != 'D') {
            return bnVar;
        }
        throw null;
    }
}
