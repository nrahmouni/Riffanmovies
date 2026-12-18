package com.ironsource.adqualitysdk.sdk.i;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class jd {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f118 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f119 = {':', '\\', 'R', 'j', 'j', 'h', 'o', 'q', 'g', 197, 191, 200};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f120 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f121;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private JSONObject f122;

    public jd(JSONObject jSONObject) {
        this(jSONObject, UUID.randomUUID().toString());
    }

    public jd(JSONObject jSONObject, String str) {
        this.f122 = jSONObject;
        this.f121 = str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m144(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f119, i, cArr, 0, i2);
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
                    int i9 = h.ﾇ;
                    if (i9 >= i2) {
                        break;
                    }
                    cArr[i9] = (char) (cArr[i9] - iArr[2]);
                    h.ﾇ = i9 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m146() {
        int i = f118 + 95;
        f120 = i % 128;
        if ((i % 2 == 0 ? '\b' : '\'') == '\'') {
            return this.f121;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m147() {
        int i = f120 + 61;
        int i2 = i % 128;
        f118 = i2;
        int i3 = i % 2;
        JSONObject jSONObject = this.f122;
        int i4 = i2 + 57;
        f120 = i4 % 128;
        int i5 = i4 % 2;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final JSONObject m145() throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put(m144(false, new int[]{0, 8, 0, 5}, "\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000").intern(), this.f122);
        jSONObjectJsonObjectInit.put(m144(true, new int[]{8, 4, 89, 1}, "\u0000\u0001\u0001\u0000").intern(), this.f121);
        int i = f120 + 105;
        f118 = i % 128;
        int i2 = i % 2;
        return jSONObjectJsonObjectInit;
    }
}
