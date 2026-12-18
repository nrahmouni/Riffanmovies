package sl;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

/* JADX INFO: compiled from: Resource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c<M> {
    public URI a;
    public M b;

    public void c(List<Runnable> list, il.d dVar) {
    }

    public void e() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && b().equals(((c) obj).b());
    }

    public M a() {
        return this.b;
    }

    public URI b() {
        return this.a;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") URI: " + b();
    }

    public c(URI uri, M m) {
        try {
            this.a = new URI(null, null, uri.getPath(), uri.getQuery(), null);
            this.b = m;
            if (m != null) {
            } else {
                throw new IllegalArgumentException("Model instance must not be null");
            }
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean d(URI uri) {
        return uri.equals(b());
    }

    public int hashCode() {
        return b().hashCode();
    }
}
