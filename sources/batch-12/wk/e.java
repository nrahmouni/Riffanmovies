package wk;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: Resource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class e {
    public static final vk.c a = vk.b.a(e.class);
    public static boolean b = true;

    public static e h(URL url, boolean z) {
        if (url == null) {
            return null;
        }
        String externalForm = url.toExternalForm();
        if (!externalForm.startsWith("file:")) {
            if (externalForm.startsWith("jar:file:")) {
                return new c(url, z);
            }
            return externalForm.startsWith("jar:") ? new d(url, z) : new f(url, null, z);
        }
        try {
            return new b(url);
        } catch (Exception e) {
            a.d("EXCEPTION ", e);
            return new a(url, e.toString());
        }
    }

    public abstract boolean a();

    public abstract File b() throws IOException;

    public abstract InputStream c() throws IOException;

    public abstract long d();

    public abstract boolean delete() throws SecurityException;

    public abstract void i();

    public static e e(String str) throws IOException {
        return f(str, b);
    }

    public static e f(String str, boolean z) throws IOException {
        try {
            return g(new URL(str));
        } catch (MalformedURLException e) {
            if (str.startsWith("ftp:") || str.startsWith("file:") || str.startsWith("jar:")) {
                a.g("Bad Resource: " + str, new Object[0]);
                throw e;
            }
            try {
                if (str.startsWith("./")) {
                    str = str.substring(2);
                }
                File canonicalFile = new File(str).getCanonicalFile();
                URL urlJ = j(canonicalFile);
                URLConnection uRLConnectionOpenConnection = urlJ.openConnection();
                uRLConnectionOpenConnection.setUseCaches(z);
                return new b(urlJ, uRLConnectionOpenConnection, canonicalFile);
            } catch (Exception e2) {
                a.d("EXCEPTION ", e2);
                throw e;
            }
        }
    }

    public static e g(URL url) throws IOException {
        return h(url, b);
    }

    public static URL j(File file) throws MalformedURLException {
        return file.toURI().toURL();
    }

    public void finalize() {
        i();
    }
}
