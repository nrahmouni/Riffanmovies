package com.fyber.inneractive.sdk.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class m0 {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    public static String a(byte[] bArr) {
        return new String(bArr, a);
    }

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
    }

    public static a0 a(Object obj, Object obj2) {
        E0 e0 = (E0) obj2;
        U u = (U) ((E0) obj).toBuilder();
        if (!u.a.getClass().isInstance(e0)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        u.c();
        U.a(u.b, (a0) ((b) e0));
        return u.b();
    }
}
