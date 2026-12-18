package d0;

import android.text.TextUtils;
import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: HttpUrlSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class h implements n {
    public final g0.b a;
    public final f0.b b;
    public o c;
    public HttpURLConnection d;
    public InputStream e;

    public h(String str, g0.b bVar, f0.b bVar2) {
        this.a = (g0.b) k.c(bVar);
        this.b = (f0.b) k.c(bVar2);
        o oVar = bVar.get(str);
        this.c = oVar == null ? new o(str, -2147483648L, m.g(str)) : oVar;
    }

    @Override // d0.n
    public void a(long j) throws ProxyCacheException {
        try {
            HttpURLConnection httpURLConnectionG = g(j, -1);
            this.d = httpURLConnectionG;
            String contentType = httpURLConnectionG.getContentType();
            this.e = new BufferedInputStream(this.d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.d;
            o oVar = new o(this.c.a, h(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.c = oVar;
            this.a.a(oVar.a, oVar);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.c.a + " with offset " + j, e);
        }
    }

    public synchronized String d() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.c.c)) {
            b();
        }
        return this.c.c;
    }

    @Override // d0.n
    public synchronized long length() throws ProxyCacheException {
        if (this.c.b == -2147483648L) {
            b();
        }
        return this.c.b;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0085 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.net.HttpURLConnection] */
    public final void b() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnectionG;
        j.a("Read content info from " + this.c.a);
        ?? r0 = 0;
        InputStream inputStream = null;
        try {
            try {
                httpURLConnectionG = g(0L, UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                try {
                    long jC = c(httpURLConnectionG);
                    String contentType = httpURLConnectionG.getContentType();
                    inputStream = httpURLConnectionG.getInputStream();
                    o oVar = new o(this.c.a, jC, contentType);
                    this.c = oVar;
                    this.a.a(oVar.a, oVar);
                    j.a("Source info fetched: " + this.c);
                    m.c(inputStream);
                    r0 = httpURLConnectionG;
                } catch (IOException unused) {
                    j.b("Error fetching info from " + this.c.a);
                    m.c(inputStream);
                    r0 = httpURLConnectionG;
                    if (httpURLConnectionG == null) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                m.c(inputStream);
                if (r0 != 0) {
                    r0.disconnect();
                }
                throw th;
            }
        } catch (IOException unused2) {
            httpURLConnectionG = null;
        } catch (Throwable th3) {
            th = th3;
            r0 = 0;
            m.c(inputStream);
            if (r0 != 0) {
                r0.disconnect();
            }
            throw th;
        }
        r0.disconnect();
    }

    public final long c(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    @Override // d0.n
    public void close() throws ProxyCacheException {
        Throwable e;
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException unused) {
                j.b("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue.");
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    public String e() {
        return this.c.a;
    }

    public final void f(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry entry : this.b.a(str).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final HttpURLConnection g(long j, int i) throws IOException, ProxyCacheException {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.c.a;
        int i2 = 0;
        do {
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(headerField);
            j.a(sb.toString());
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            f(httpURLConnection, headerField);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                headerField = httpURLConnection.getHeaderField("Location");
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    @Override // d0.n
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.e;
        if (inputStream == null) {
            throw new ProxyCacheException("Error reading data from " + this.c.a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new InterruptedProxyCacheException("Reading source " + this.c.a + " is interrupted", e);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading data from " + this.c.a, e2);
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.c + "}";
    }

    public final long h(HttpURLConnection httpURLConnection, long j, int i) throws IOException {
        long jC = c(httpURLConnection);
        if (i != 200) {
            if (i == 206) {
                return jC + j;
            }
            return this.c.b;
        }
        return jC;
    }

    public h(h hVar) {
        this.c = hVar.c;
        this.a = hVar.a;
        this.b = hVar.b;
    }
}
