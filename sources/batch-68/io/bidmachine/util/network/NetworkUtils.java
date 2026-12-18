package io.bidmachine.util.network;

import android.net.Uri;
import androidx.annotation.WorkerThread;
import io.bidmachine.util.Utils;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import wh.p;

/* JADX INFO: compiled from: NetworkUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class NetworkUtils {
    public static final String HEADER_LOCATION = "Location";
    public static final int HTTP_PERMANENT_REDIRECT = 308;
    public static final int HTTP_TEMPORARY_REDIRECT = 307;
    public static final NetworkUtils INSTANCE = new NetworkUtils();
    public static final String PROTOCOL_HTTP = "http";
    public static final String PROTOCOL_HTTPS = "https";

    private NetworkUtils() {
    }

    @WorkerThread
    public static final String findEndpoint(String str) {
        p.g(str, "urlString");
        return findEndpoint$default(str, 0, 2, null);
    }

    public static final String appendQueryParameters(String str, Map<String, String> map) {
        p.g(str, "url");
        p.g(map, "queryParameters");
        if (map.isEmpty()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        p.f(string, "parse(url).buildUpon().a…     }.build().toString()");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bd */
    /* JADX WARN: Code duplicated, block: B:45:0x00be */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8 */
    @WorkerThread
    public static final String findEndpoint(String str, int i) {
        p.g(str, "urlString");
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(str);
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            p.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setInstanceFollowRedirects(false);
            httpURLConnection2.setConnectTimeout(i);
            httpURLConnection2.setReadTimeout(i);
            try {
                switch (httpURLConnection2.getResponseCode()) {
                    case 301:
                    case 302:
                    case 303:
                    case 305:
                    case HTTP_TEMPORARY_REDIRECT /* 307 */:
                    case HTTP_PERMANENT_REDIRECT /* 308 */:
                        String headerField = httpURLConnection2.getHeaderField(HEADER_LOCATION);
                        boolean z = true;
                        if (headerField == null || headerField.length() == 0) {
                            String string = url.toString();
                            p.f(string, "url.toString()");
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            return string;
                        }
                        p.f(headerField, "nextUrl");
                        if (Utils.isHttpUrl(headerField)) {
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            p.f(headerField, "nextUrl");
                            String strFindEndpoint$default = findEndpoint$default(headerField, 0, 2, null);
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            return strFindEndpoint$default;
                        }
                        if (new URI(headerField).getScheme() != null) {
                            p.f(headerField, "nextUrl");
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            return headerField;
                        }
                        try {
                            String string2 = new URL(url, headerField).toString();
                            p.f(string2, "URL(url, nextUrl).toString()");
                            int length = string2.length() - 1;
                            int i3 = 0;
                            boolean z2 = false;
                            while (i3 <= length) {
                                boolean z4 = p.i(string2.charAt(!z2 ? i3 : length), 32) <= 0;
                                if (z2) {
                                    if (!z4) {
                                        if (string2.subSequence(i3, length + 1).toString().length() == 0) {
                                            z = false;
                                        }
                                        if (z) {
                                            p.f(headerField, "nextUrl");
                                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                            return headerField;
                                        }
                                        NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                        String strFindEndpoint$default2 = findEndpoint$default(string2, 0, 2, null);
                                        NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                        return strFindEndpoint$default2;
                                    }
                                    length--;
                                } else if (z4) {
                                    i3++;
                                } else {
                                    z2 = true;
                                }
                            }
                            if (string2.subSequence(i3, length + 1).toString().length() == 0) {
                                z = false;
                            }
                            if (z) {
                                p.f(headerField, "nextUrl");
                                NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                return headerField;
                            }
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            String strFindEndpoint$default3 = findEndpoint$default(string2, 0, 2, null);
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            return strFindEndpoint$default3;
                        } catch (Exception unused) {
                            p.f(headerField, "nextUrl");
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            return headerField;
                        }
                    case 304:
                    case 306:
                    default:
                        String string3 = url.toString();
                        p.f(string3, "url.toString()");
                        NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                        return string3;
                }
            } catch (Throwable unused2) {
                httpURLConnection = httpURLConnection2;
            }
            httpURLConnection = httpURLConnection2;
        } catch (Throwable unused3) {
        }
        NetworkUtilsKt.disconnectSafely(httpURLConnection);
        return str;
    }

    public static /* synthetic */ String findEndpoint$default(String str, int i, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 500;
        }
        return findEndpoint(str, i);
    }

    public static final void disconnectSafely(HttpURLConnection httpURLConnection) {
        NetworkUtilsKt.disconnectSafely(httpURLConnection);
    }
}
