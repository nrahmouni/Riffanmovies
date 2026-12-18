package ql;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Icon.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    public static final Logger h = Logger.getLogger(m.class.getName());
    public final om.c a;
    public final int b;
    public final int c;
    public final int d;
    public final URI e;
    public final byte[] f;
    public a g;

    public d(String str, int i, int i2, int i3, URI uri) {
        this((str == null || str.length() <= 0) ? null : om.c.f(str), i, i2, i3, uri, null);
    }

    public d(om.c cVar, int i, int i2, int i3, URI uri, byte[] bArr) {
        this.a = cVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = uri;
        this.f = bArr;
    }

    public d a() {
        return new d(f(), h(), e(), c(), g(), b());
    }

    public byte[] b() {
        return this.f;
    }

    public int c() {
        return this.d;
    }

    public a d() {
        return this.g;
    }

    public int e() {
        return this.c;
    }

    public om.c f() {
        return this.a;
    }

    public URI g() {
        return this.e;
    }

    public int h() {
        return this.b;
    }

    public void i(a aVar) {
        if (this.g != null) {
            throw new IllegalStateException("Final value has been set already, model is immutable");
        }
        this.g = aVar;
    }

    public List<il.k> j() {
        ArrayList arrayList = new ArrayList();
        if (f() == null) {
            Logger logger = h;
            logger.warning("UPnP specification violation of: " + d());
            logger.warning("Invalid icon, missing mime type: " + this);
        }
        if (h() == 0) {
            Logger logger2 = h;
            logger2.warning("UPnP specification violation of: " + d());
            logger2.warning("Invalid icon, missing width: " + this);
        }
        if (e() == 0) {
            Logger logger3 = h;
            logger3.warning("UPnP specification violation of: " + d());
            logger3.warning("Invalid icon, missing height: " + this);
        }
        if (c() == 0) {
            Logger logger4 = h;
            logger4.warning("UPnP specification violation of: " + d());
            logger4.warning("Invalid icon, missing bitmap depth: " + this);
        }
        if (g() == null) {
            arrayList.add(new il.k(getClass(), "uri", "URL is required"));
        } else {
            try {
                if (g().toURL() == null) {
                    throw new MalformedURLException();
                }
            } catch (IllegalArgumentException unused) {
            } catch (MalformedURLException e) {
                arrayList.add(new il.k(getClass(), "uri", "URL must be valid: " + e.getMessage()));
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Icon(" + h() + "x" + e() + ", MIME: " + f() + ") " + g();
    }
}
