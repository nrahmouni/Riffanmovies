package k7;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FileDownloadUrlConnection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c implements k7.b {
    public URLConnection a;

    /* JADX INFO: compiled from: FileDownloadUrlConnection.java */
    public static class a {
    }

    /* JADX INFO: compiled from: FileDownloadUrlConnection.java */
    public static class b implements t7.c.b {
        public b() {
            this(null);
        }

        public b(a aVar) {
        }

        public k7.b create(String str) throws IOException {
            return new c(str, (a) null);
        }
    }

    public c(String str, a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    public boolean f(String str, long j2) {
        return false;
    }

    public c(URL url, a aVar) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        this.a = uRLConnectionOpenConnection;
        if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnectionOpenConnection).setInstanceFollowRedirects(false);
        }
    }

    public void a() {
        try {
            this.a.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    public InputStream b() throws IOException {
        return this.a.getInputStream();
    }

    public void c(String str, String str2) {
        this.a.addRequestProperty(str, str2);
    }

    public Map<String, List<String>> d() {
        return this.a.getRequestProperties();
    }

    public Map<String, List<String>> e() {
        return this.a.getHeaderFields();
    }

    public void execute() throws IOException {
        this.a.connect();
    }

    public String g(String str) {
        return this.a.getHeaderField(str);
    }

    public int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.a;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    public boolean h(String str) throws ProtocolException {
        URLConnection uRLConnection = this.a;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }
}
