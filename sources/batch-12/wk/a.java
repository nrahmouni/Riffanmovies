package wk;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: compiled from: BadResource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a extends f {
    public String i;

    public a(URL url, String str) {
        super(url, null);
        this.i = str;
    }

    @Override // wk.f, wk.e
    public boolean a() {
        return false;
    }

    @Override // wk.f, wk.e
    public File b() {
        return null;
    }

    @Override // wk.f, wk.e
    public long d() {
        return -1L;
    }

    @Override // wk.f, wk.e
    public InputStream c() throws IOException {
        throw new FileNotFoundException(this.i);
    }

    @Override // wk.f, wk.e
    public boolean delete() throws SecurityException {
        throw new SecurityException(this.i);
    }

    @Override // wk.f
    public String toString() {
        return super.toString() + "; BadResource=" + this.i;
    }
}
