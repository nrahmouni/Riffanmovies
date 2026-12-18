package wk;

import java.io.File;
import java.io.IOException;
import java.net.JarURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: compiled from: JarFileResource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c extends d {
    public static final vk.c s = vk.b.a(c.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public JarFile f38k;
    public File l;
    public String[] m;
    public JarEntry n;
    public boolean o;
    public String p;
    public String q;
    public boolean r;

    @Override // wk.d, wk.f, wk.e
    public synchronized void i() {
        this.m = null;
        this.n = null;
        this.l = null;
        if (!l() && this.f38k != null) {
            try {
                s.i("Closing JarFile " + this.f38k.getName(), new Object[0]);
                this.f38k.close();
            } catch (IOException e) {
                s.h(e);
            }
        }
        this.f38k = null;
        super.i();
    }

    @Override // wk.d, wk.f
    public boolean k() {
        try {
            super.k();
            if (this.i == null) {
                this.n = null;
                this.l = null;
                this.f38k = null;
                this.m = null;
            }
            return this.f38k != null;
        } catch (Throwable th) {
            if (this.i == null) {
                this.n = null;
                this.l = null;
                this.f38k = null;
                this.m = null;
            }
            throw th;
        }
    }

    @Override // wk.d
    public synchronized void m() throws IOException {
        super.m();
        this.n = null;
        this.l = null;
        this.f38k = null;
        this.m = null;
        int iIndexOf = this.d.indexOf("!/") + 2;
        this.p = this.d.substring(0, iIndexOf);
        String strSubstring = this.d.substring(iIndexOf);
        this.q = strSubstring;
        if (strSubstring.length() == 0) {
            this.q = null;
        }
        this.f38k = this.i.getJarFile();
        this.l = new File(this.f38k.getName());
    }

    @Override // wk.d, wk.f, wk.e
    public boolean a() {
        boolean z = true;
        if (this.r) {
            return true;
        }
        if (this.d.endsWith("!/")) {
            String str = this.d;
            try {
                return e.e(str.substring(4, str.length() - 2)).a();
            } catch (Exception e) {
                s.h(e);
                return false;
            }
        }
        boolean zK = k();
        if (this.p != null && this.q == null) {
            this.o = zK;
            return true;
        }
        JarFile jarFile = null;
        if (zK) {
            jarFile = this.f38k;
        } else {
            try {
                JarURLConnection jarURLConnection = (JarURLConnection) new URL(this.p).openConnection();
                jarURLConnection.setUseCaches(l());
                jarFile = jarURLConnection.getJarFile();
            } catch (Exception e2) {
                s.h(e2);
            }
        }
        if (jarFile != null && this.n == null && !this.o) {
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                String strReplace = jarEntryNextElement.getName().replace('\\', '/');
                if (!strReplace.equals(this.q)) {
                    if (!this.q.endsWith("/")) {
                        if (strReplace.startsWith(this.q) && strReplace.length() > this.q.length() && strReplace.charAt(this.q.length()) == '/') {
                            this.o = true;
                            break;
                        }
                    } else if (strReplace.startsWith(this.q)) {
                        this.o = true;
                        break;
                    }
                } else {
                    this.n = jarEntryNextElement;
                    this.o = this.q.endsWith("/");
                    break;
                }
            }
            if (this.o && !this.d.endsWith("/")) {
                this.d += "/";
                try {
                    this.c = new URL(this.d);
                } catch (MalformedURLException e3) {
                    s.e(e3);
                }
            }
        }
        if (!this.o && this.n == null) {
            z = false;
        }
        this.r = z;
        return z;
    }

    public c(URL url, boolean z) {
        super(url, z);
    }

    @Override // wk.f, wk.e
    public long d() {
        JarEntry jarEntry;
        if (k() && this.l != null) {
            if (a() && (jarEntry = this.n) != null) {
                return jarEntry.getTime();
            }
            return this.l.lastModified();
        }
        return -1L;
    }
}
