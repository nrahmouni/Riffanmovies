package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;
import com.qq.e.comm.managers.GDTAdSdk;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gx extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f82 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f83 = 5719860758020762456L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f84;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        cg cgVar = new cg(mo28());
        int i = f82 + 89;
        f84 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            throw null;
        }
        return cgVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m49(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f83);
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
        int i = f82 + 49;
        f84 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        return m49("⬻Ǻ纯ꬑ耝ﴨ⮸¦紞ꨎ蜵ﷺ⪩ܟ簃ꤺ蟦ﲤ⥕؊献ꧺ蛨\uf374⠤ԉ珋ꢣ蕧\uf205⼵", (i % 2 != 0 ? '%' : '6') != '6' ? TextUtils.lastIndexOf("", '8') + 11395 : 10956 - TextUtils.lastIndexOf("", '0')).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f84 + 117;
        f82 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m49("⬬洮꜐車㍱畩轞", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 17938).intern();
        int i3 = f82 + 7;
        f84 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f84 + 41;
        f82 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            return GDTAdSdk.class;
        }
        int i2 = 37 / 0;
        return GDTAdSdk.class;
    }
}
