package com.unity3d.ads.core.extensions;

import fi.c;
import java.net.URLConnection;
import java.util.Arrays;
import okio.ByteString;
import wh.p;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class StringExtensionsKt {
    public static final String getSHA256Hash(String str) {
        p.g(str, "<this>");
        byte[] bytes = str.getBytes(c.b);
        p.f(bytes, "this as java.lang.String).getBytes(charset)");
        String strHex = ByteString.of(Arrays.copyOf(bytes, bytes.length)).sha256().hex();
        p.f(strHex, "bytes.sha256().hex()");
        return strHex;
    }

    public static final String guessMimeType(String str) {
        p.g(str, "<this>");
        return URLConnection.guessContentTypeFromName(str);
    }
}
