package com.od.c;

import com.jiagu.sdk.OSETSDKProtected;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a {
    private static volatile a b;
    public final X509TrustManager a = new C0022a(this);

    /* JADX INFO: renamed from: com.od.c.a$a, reason: collision with other inner class name */
    @com.qihoo.SdkProtected.OSETSDK.a
    public class C0022a implements X509TrustManager {
        static {
            OSETSDKProtected.interface11(345);
        }

        public C0022a(a aVar) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public native void checkClientTrusted(X509Certificate[] x509CertificateArr, String str);

        @Override // javax.net.ssl.X509TrustManager
        public native void checkServerTrusted(X509Certificate[] x509CertificateArr, String str);

        @Override // javax.net.ssl.X509TrustManager
        public native X509Certificate[] getAcceptedIssuers();
    }

    static {
        OSETSDKProtected.interface11(346);
    }

    private a() {
    }

    public static native a a();

    public native OkHttpClient b();
}
