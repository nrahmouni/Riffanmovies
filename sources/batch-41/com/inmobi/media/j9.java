package com.inmobi.media;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class j9 {
    public static final boolean a(mb mbVar) {
        String str;
        wh.p.g(mbVar, "<this>");
        HashMap map = mbVar.c;
        return (map == null || (str = (String) map.get("Content-Encoding")) == null || !fi.b0.U(str, "gzip", false, 2, null)) ? false : true;
    }

    public static final String a(String str, HashMap map) {
        wh.p.g(str, "url");
        if (map == null) {
            return str;
        }
        p9.a(map);
        String strA = p9.a("&", (Map) map);
        StringBuilder sb = new StringBuilder(str);
        int length = strA.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(strA.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (strA.subSequence(i, length + 1).toString().length() > 0) {
            if (!fi.b0.U(str, "?", false, 2, null)) {
                sb.append("?");
            }
            if (!fi.y.A(str, "&", false, 2, null) && !fi.y.A(str, "?", false, 2, null)) {
                sb.append("&");
            }
            sb.append(strA);
        }
        String string = sb.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }

    public static final String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return new String(bArr, fi.c.b);
        } catch (UnsupportedEncodingException | Exception unused) {
            return "";
        }
    }
}
