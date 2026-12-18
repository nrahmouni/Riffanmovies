package com.inmobi.media;

import android.util.Base64;
import android.util.Log;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class a4 {
    public static final /* synthetic */ int a = 0;

    public static byte[] a(String str) {
        int i;
        if (str != null) {
            int length = str.length() % 4;
            i = length + ((((length ^ 4) & ((-length) | length)) >> 31) & 4);
        } else {
            i = 0;
        }
        String strValueOf = String.valueOf(str != null ? fi.d0.i1(str).toString() : null);
        for (int i2 = 0; i2 < i; i2++) {
            strValueOf = strValueOf + com.ironsource.zb.T;
        }
        byte[] bytes = strValueOf.getBytes(fi.c.b);
        wh.p.f(bytes, "this as java.lang.String).getBytes(charset)");
        return Base64.decode(bytes, 2);
    }

    public static String a(String str, byte[] bArr) {
        byte[] bArrDoFinal;
        wh.p.g(str, "data");
        wh.p.f("a4", "TAG");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
            wh.p.f(cipher, "getInstance(...)");
            cipher.init(1, secretKeySpec);
            byte[] bytes = str.getBytes(fi.c.b);
            wh.p.f(bytes, "this as java.lang.String).getBytes(charset)");
            bArrDoFinal = cipher.doFinal(bytes);
        } catch (Throwable th) {
            Log.d("a4", "SDK encountered unexpected error in getting encrypted AES bytes; " + th.getMessage());
            bArrDoFinal = null;
        }
        byte[] bArrEncode = Base64.encode(bArrDoFinal, 2);
        wh.p.f(bArrEncode, "encode(...)");
        String str2 = new String(bArrEncode, fi.c.b);
        wh.p.f("a4", "TAG");
        return str2;
    }
}
