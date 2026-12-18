package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import c5.h;
import e5.h0;
import e5.k;
import e5.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: DefaultHttpDataSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b extends c5.d implements HttpDataSource {
    public static final Pattern u = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final AtomicReference<byte[]> v = new AtomicReference<>();
    public final boolean e;
    public final int f;
    public final int g;
    public final String h;

    @Nullable
    public final HttpDataSource.b i;
    public final HttpDataSource.b j;

    @Nullable
    public t<String> k;

    @Nullable
    public h l;

    @Nullable
    public HttpURLConnection m;

    @Nullable
    public InputStream n;
    public boolean o;
    public int p;
    public long q;
    public long r;
    public long s;
    public long t;

    public b(String str, int i, int i2, boolean z, @Nullable HttpDataSource.b bVar) {
        super(true);
        this.h = e5.a.d(str);
        this.j = new HttpDataSource.b();
        this.f = i;
        this.g = i2;
        this.e = z;
        this.i = bVar;
    }

    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            if (this.n != null) {
                n(this.m, g());
                try {
                    this.n.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.l, 3);
                }
            }
            this.n = null;
            h();
            if (this.o) {
                this.o = false;
                d();
            }
        } catch (Throwable th) {
            this.n = null;
            h();
            if (this.o) {
                this.o = false;
                d();
            }
            throw th;
        }
    }

    public static long i(HttpURLConnection httpURLConnection) {
        long j;
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (TextUtils.isEmpty(headerField)) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(headerField);
            } catch (NumberFormatException unused) {
                k.c("DefaultHttpDataSource", "Unexpected Content-Length [" + headerField + "]");
                j = -1;
            }
        }
        String headerField2 = httpURLConnection.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(headerField2)) {
            return j;
        }
        Matcher matcher = u.matcher(headerField2);
        if (!matcher.find()) {
            return j;
        }
        try {
            long j2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            if (j < 0) {
                return j2;
            }
            if (j == j2) {
                return j;
            }
            k.h("DefaultHttpDataSource", "Inconsistent headers [" + headerField + "] [" + headerField2 + "]");
            return Math.max(j, j2);
        } catch (NumberFormatException unused2) {
            k.c("DefaultHttpDataSource", "Unexpected Content-Range [" + headerField2 + "]");
            return j;
        }
    }

    public static URL j(URL url, String str) throws IOException {
        if (str == null) {
            throw new ProtocolException("Null location redirect");
        }
        URL url2 = new URL(url, str);
        String protocol = url2.getProtocol();
        if ("https".equals(protocol) || "http".equals(protocol)) {
            return url2;
        }
        throw new ProtocolException("Unsupported protocol redirect: " + protocol);
    }

    public static boolean k(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    public static void n(HttpURLConnection httpURLConnection, long j) {
        int i = h0.a;
        if (i == 19 || i == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
    }

    public long b(h hVar) throws HttpDataSource.HttpDataSourceException {
        this.l = hVar;
        long j = 0;
        this.t = 0L;
        this.s = 0L;
        e(hVar);
        try {
            HttpURLConnection httpURLConnectionL = l(hVar);
            this.m = httpURLConnectionL;
            try {
                this.p = httpURLConnectionL.getResponseCode();
                String responseMessage = this.m.getResponseMessage();
                int i = this.p;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = this.m.getHeaderFields();
                    h();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(this.p, responseMessage, headerFields, hVar);
                    if (this.p != 416) {
                        throw invalidResponseCodeException;
                    }
                    invalidResponseCodeException.initCause(new DataSourceException(0));
                    throw invalidResponseCodeException;
                }
                String contentType = this.m.getContentType();
                t<String> tVar = this.k;
                if (tVar != null && !tVar.evaluate(contentType)) {
                    h();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, hVar);
                }
                if (this.p == 200) {
                    long j2 = hVar.f;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                this.q = j;
                boolean zK = k(this.m);
                if (zK) {
                    this.r = hVar.g;
                } else {
                    long j3 = hVar.g;
                    if (j3 != -1) {
                        this.r = j3;
                    } else {
                        long jI = i(this.m);
                        this.r = jI != -1 ? jI - this.q : -1L;
                    }
                }
                try {
                    this.n = this.m.getInputStream();
                    if (zK) {
                        this.n = new GZIPInputStream(this.n);
                    }
                    this.o = true;
                    f(hVar);
                    return this.r;
                } catch (IOException e) {
                    h();
                    throw new HttpDataSource.HttpDataSourceException(e, hVar, 1);
                }
            } catch (IOException e2) {
                h();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect", e2, hVar, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect", e3, hVar, 1);
        }
    }

    public final long g() {
        long j = this.r;
        return j == -1 ? j : j - this.t;
    }

    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final void h() {
        HttpURLConnection httpURLConnection = this.m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                k.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.m = null;
        }
    }

    public final HttpURLConnection l(h hVar) throws IOException {
        h hVar2 = hVar;
        URL url = new URL(hVar2.a.toString());
        int i = hVar2.b;
        byte[] bArr = hVar2.c;
        long j = hVar2.f;
        long j2 = hVar2.g;
        int i2 = 1;
        boolean zD = hVar2.d(1);
        if (!this.e) {
            return m(url, i, bArr, j, j2, zD, true, hVar2.d);
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i3 > 20) {
                throw new NoRouteToHostException("Too many redirects: " + i4);
            }
            byte[] bArr2 = bArr;
            int i5 = i2;
            long j3 = j2;
            long j4 = j;
            HttpURLConnection httpURLConnectionM = m(url, i, bArr, j, j2, zD, false, hVar2.d);
            int responseCode = httpURLConnectionM.getResponseCode();
            String headerField = httpURLConnectionM.getHeaderField("Location");
            if ((i == i5 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM.disconnect();
                url = j(url, headerField);
            } else {
                if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM;
                }
                httpURLConnectionM.disconnect();
                url = j(url, headerField);
                bArr2 = null;
                i = i5;
            }
            i3 = i4;
            i2 = i5;
            bArr = bArr2;
            j2 = j3;
            j = j4;
            hVar2 = hVar;
        }
    }

    public final int p(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.r;
        if (j != -1) {
            long j2 = j - this.t;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = this.n.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.r == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.t += (long) i3;
        c(i3);
        return i3;
    }

    public final void q() throws IOException {
        if (this.s == this.q) {
            return;
        }
        byte[] andSet = v.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (true) {
            long j = this.s;
            long j2 = this.q;
            if (j == j2) {
                v.set(andSet);
                return;
            }
            int i = this.n.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (i == -1) {
                throw new EOFException();
            }
            this.s += (long) i;
            c(i);
        }
    }

    public final HttpURLConnection m(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) throws IOException {
        String str;
        boolean z3;
        HttpURLConnection httpURLConnectionO = o(url);
        httpURLConnectionO.setConnectTimeout(this.f);
        httpURLConnectionO.setReadTimeout(this.g);
        HashMap map2 = new HashMap();
        HttpDataSource.b bVar = this.i;
        if (bVar != null) {
            map2.putAll(bVar.a());
        }
        map2.putAll(this.j.a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionO.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j != 0 || j2 != -1) {
            String str2 = "bytes=" + j + "-";
            if (j2 != -1) {
                str2 = str2 + ((j + j2) - 1);
            }
            httpURLConnectionO.setRequestProperty("Range", str2);
        }
        httpURLConnectionO.setRequestProperty("User-Agent", this.h);
        if (z) {
            str = "gzip";
        } else {
            str = "identity";
        }
        httpURLConnectionO.setRequestProperty("Accept-Encoding", str);
        httpURLConnectionO.setInstanceFollowRedirects(z2);
        if (bArr != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        httpURLConnectionO.setDoOutput(z3);
        httpURLConnectionO.setRequestMethod(h.b(i));
        if (bArr != null) {
            httpURLConnectionO.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionO.connect();
            OutputStream outputStream = httpURLConnectionO.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionO.connect();
        }
        return httpURLConnectionO;
    }

    @VisibleForTesting
    public HttpURLConnection o(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            q();
            return p(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.l, 2);
        }
    }
}
