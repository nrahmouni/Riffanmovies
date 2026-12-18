package io.bidmachine.util.network;

import ih.s;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import th.a;
import th.b;
import wh.p;

/* JADX INFO: compiled from: NetworkUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class NetworkUtilsKt {
    public static final void disconnectSafely(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            httpURLConnection.disconnect();
            s sVar = s.a;
        } catch (Throwable unused) {
        }
    }

    public static final boolean isHttp(URL url) {
        p.g(url, "<this>");
        return p.b("http", url.getProtocol()) || p.b("https", url.getProtocol());
    }

    public static final byte[] readBytes(URLConnection uRLConnection) throws IOException {
        p.g(uRLConnection, "<this>");
        InputStream inputStream = uRLConnection.getInputStream();
        try {
            p.f(inputStream, "it");
            byte[] bArrC = a.c(inputStream);
            b.a(inputStream, null);
            return bArrC;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(inputStream, th);
                throw th2;
            }
        }
    }

    public static final byte[] readBytesSafely(URLConnection uRLConnection) {
        p.g(uRLConnection, "<this>");
        try {
            return readBytes(uRLConnection);
        } catch (Throwable unused) {
            return null;
        }
    }
}
