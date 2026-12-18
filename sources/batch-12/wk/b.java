package wk;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;
import tk.q;

/* JADX INFO: compiled from: FileResource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends f {
    public static final vk.c l = vk.b.a(b.class);
    public static boolean m = true;
    public File i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient URL f36j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient boolean f37k;

    public b(URL url) throws URISyntaxException, IOException {
        super(url, null);
        this.f36j = null;
        this.f37k = false;
        try {
            this.i = new File(new URI(url.toString()));
        } catch (URISyntaxException e) {
            throw e;
        } catch (Exception e2) {
            l.h(e2);
            try {
                URI uri = new URI("file:" + q.f(url.toString().substring(5)));
                if (uri.getAuthority() == null) {
                    this.i = new File(uri);
                } else {
                    this.i = new File("//" + uri.getAuthority() + q.d(url.getFile()));
                }
            } catch (Exception e3) {
                l.h(e3);
                k();
                Permission permission = this.e.getPermission();
                this.i = new File(permission == null ? url.getFile() : permission.getName());
            }
        }
        if (!this.i.isDirectory()) {
            if (this.d.endsWith("/")) {
                String str = this.d;
                this.d = str.substring(0, str.length() - 1);
                return;
            }
            return;
        }
        if (this.d.endsWith("/")) {
            return;
        }
        this.d += "/";
    }

    @Override // wk.f
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        Object obj2 = ((b) obj).i;
        File file = this.i;
        if (obj2 != file) {
            return file != null && file.equals(obj2);
        }
        return true;
    }

    @Override // wk.f, wk.e
    public boolean a() {
        return this.i.exists();
    }

    @Override // wk.f, wk.e
    public File b() {
        return this.i;
    }

    @Override // wk.f, wk.e
    public InputStream c() throws IOException {
        return new FileInputStream(this.i);
    }

    @Override // wk.f, wk.e
    public long d() {
        return this.i.lastModified();
    }

    @Override // wk.f, wk.e
    public boolean delete() throws SecurityException {
        return this.i.delete();
    }

    @Override // wk.f
    public int hashCode() {
        File file = this.i;
        return file == null ? super.hashCode() : file.hashCode();
    }

    public b(URL url, URLConnection uRLConnection, File file) {
        super(url, uRLConnection);
        this.f36j = null;
        this.f37k = false;
        this.i = file;
        if (!file.isDirectory() || this.d.endsWith("/")) {
            return;
        }
        this.d += "/";
    }
}
