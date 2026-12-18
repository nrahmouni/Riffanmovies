package com.od.d;

import com.jiagu.sdk.OSETSDKProtected;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b {
    private static volatile b f;
    private RSAPublicKey a;
    private RSAPrivateKey b;
    private RSAPublicKey c;
    private final Map<String, String> d = new HashMap();
    private final Map<String, String> e = new HashMap();

    static {
        OSETSDKProtected.interface11(349);
    }

    private static native String a();

    private native String a(String str);

    private static native byte[] a(Cipher cipher, int i, byte[] bArr, int i2) throws IOException;

    private static native b b();

    private native String b(String str);

    public static native b c();

    public static native KeyFactory d();

    public static native KeyFactory e();

    public static native KeyFactory f();

    private static native void h(String str);

    public native String a(byte[] bArr);

    public native String a(byte[] bArr, RSAPublicKey rSAPublicKey);

    public native void a(String str, String str2);

    public native void b(String str, String str2);

    public native String c(String str);

    public native byte[] d(String str);

    public native String e(String str);

    public native String f(String str);

    public native String g(String str);
}
