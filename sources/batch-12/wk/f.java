package wk;

import java.io.File;
import java.io.FilePermission;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;

/* JADX INFO: compiled from: URLResource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class f extends e {
    public static final vk.c h = vk.b.a(f.class);
    public URL c;
    public String d;
    public URLConnection e;
    public InputStream f;
    public transient boolean g;

    public f(URL url, URLConnection uRLConnection) {
        this.f = null;
        this.g = e.b;
        this.c = url;
        this.d = url.toString();
        this.e = uRLConnection;
    }

    @Override // wk.e
    public boolean a() {
        try {
            synchronized (this) {
                if (k() && this.f == null) {
                    this.f = this.e.getInputStream();
                }
            }
        } catch (IOException e) {
            h.h(e);
        }
        return this.f != null;
    }

    @Override // wk.e
    public synchronized InputStream c() throws IOException {
        if (!k()) {
            throw new IOException("Invalid resource");
        }
        try {
            InputStream inputStream = this.f;
            if (inputStream != null) {
                this.f = null;
                this.e = null;
                return inputStream;
            }
            InputStream inputStream2 = this.e.getInputStream();
            this.e = null;
            return inputStream2;
        } catch (Throwable th) {
            this.e = null;
            throw th;
        }
    }

    @Override // wk.e
    public synchronized void i() {
        InputStream inputStream = this.f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                h.h(e);
            }
            this.f = null;
        }
        if (this.e != null) {
            this.e = null;
        }
    }

    public synchronized boolean k() {
        if (this.e == null) {
            try {
                URLConnection uRLConnectionOpenConnection = this.c.openConnection();
                this.e = uRLConnectionOpenConnection;
                uRLConnectionOpenConnection.setUseCaches(this.g);
            } catch (IOException e) {
                h.h(e);
            }
        }
        return this.e != null;
    }

    @Override // wk.e
    public boolean delete() throws SecurityException {
        throw new SecurityException("Delete not supported");
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && this.d.equals(((f) obj).d);
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public boolean l() {
        return this.g;
    }

    public String toString() {
        return this.d;
    }

    @Override // wk.e
    public File b() throws IOException {
        if (k()) {
            Permission permission = this.e.getPermission();
            if (permission instanceof FilePermission) {
                return new File(permission.getName());
            }
        }
        try {
            return new File(this.c.getFile());
        } catch (Exception e) {
            h.h(e);
            return null;
        }
    }

    @Override // wk.e
    public long d() {
        if (k()) {
            return this.e.getLastModified();
        }
        return -1L;
    }

    public f(URL url, URLConnection uRLConnection, boolean z) {
        this(url, uRLConnection);
        this.g = z;
    }
}
