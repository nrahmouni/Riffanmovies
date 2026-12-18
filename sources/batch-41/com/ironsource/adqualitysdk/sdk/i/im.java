package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.Intent;
import com.google.protobuf.ByteString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class im {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f293 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f294 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Map<String, Object> f295;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f296;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Map<String, Integer> f297;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Map<String, Integer> f298;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f299;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m225() {
        f299 = (char) 1;
        f296 = new char[]{':'};
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m223(Context context, String str, JSONObject jSONObject, Object... objArr) {
        ih.ﻛ(context).ﻛ(new Intent(str).putExtra(ik.f247, jSONObject.toString()));
        int i = f293 + 97;
        f294 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i % 2 != 0)) {
            int i2 = 46 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m224(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f296;
            char c = f299;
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

    static {
        boolean z;
        m225();
        f295 = new HashMap();
        f298 = new HashMap();
        f297 = new HashMap();
        int i = f294 + 15;
        f293 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
        } else {
            throw null;
        }
    }
}
