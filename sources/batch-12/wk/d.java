package wk;

import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import tk.j;

/* JADX INFO: compiled from: JarResource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final vk.c f39j = vk.b.a(d.class);
    public JarURLConnection i;

    /* JADX INFO: compiled from: JarResource.java */
    public class a extends FilterInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            ((FilterInputStream) this).in = j.f();
        }
    }

    public d(URL url, boolean z) {
        super(url, null, z);
    }

    @Override // wk.f, wk.e
    public File b() throws IOException {
        return null;
    }

    @Override // wk.f, wk.e
    public synchronized void i() {
        this.i = null;
        super.i();
    }

    @Override // wk.f
    public synchronized boolean k() {
        super.k();
        try {
            if (this.i != this.e) {
                m();
            }
        } catch (IOException e) {
            f39j.h(e);
            this.i = null;
        }
        return this.i != null;
    }

    @Override // wk.f, wk.e
    public boolean a() {
        return this.d.endsWith("!/") ? k() : super.a();
    }

    public void m() throws IOException {
        this.i = (JarURLConnection) this.e;
    }

    @Override // wk.f, wk.e
    public InputStream c() throws IOException {
        k();
        if (!this.d.endsWith("!/")) {
            return new a(super.c());
        }
        String str = this.d;
        return new URL(str.substring(4, str.length() - 2)).openStream();
    }
}
