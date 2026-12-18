package il;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.logging.Logger;
import org.fourthline.cling.model.ValidationException;
import org.seamless.util.URIUtil;

/* JADX INFO: compiled from: Namespace.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g {
    public static final Logger c = Logger.getLogger(g.class.getName());
    public final URI a;
    public final String b;

    public g() {
        this("");
    }

    public g(String str) {
        this(URI.create(str));
    }

    public URI a(String str) {
        try {
            return new URI(this.a.getScheme(), null, this.a.getHost(), this.a.getPort(), this.b + str, null, null);
        } catch (URISyntaxException unused) {
            return URI.create(this.a + str);
        }
    }

    public URI b() {
        return this.a;
    }

    public URI c(ql.l lVar) {
        return a(l(lVar) + "/action");
    }

    public URI d(ql.a aVar) {
        return a(g(aVar.t()) + "/desc");
    }

    public URI e(ql.l lVar) {
        return a(l(lVar) + "/desc");
    }

    public String f(ql.a aVar) {
        return this.b + g(aVar.t()) + "/desc";
    }

    public URI h(ql.l lVar) {
        return a(l(lVar) + "/event/cb");
    }

    public String i(ql.l lVar) {
        return this.b + l(lVar) + "/event/cb";
    }

    public URI j(ql.l lVar) {
        return a(l(lVar) + "/event");
    }

    public URI k(ql.d dVar) {
        return a(g(dVar.d()) + "/" + dVar.g().toString());
    }

    public g(URI uri) {
        this.a = uri;
        this.b = uri.getPath();
    }

    public String g(ql.a aVar) {
        if (aVar.r().b() != null) {
            return "/dev/" + URIUtil.d(aVar.r().b().a());
        }
        throw new IllegalStateException("Can't generate local URI prefix without UDN");
    }

    public sl.c[] getResources(ql.a aVar) throws ValidationException {
        if (!aVar.A()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        c.fine("Discovering local resources of device graph");
        for (sl.c cVar : aVar.a(this)) {
            Logger logger = c;
            logger.finer("Discovered: " + cVar);
            if (!hashSet.add(cVar)) {
                logger.finer("Local resource already exists, queueing validation error");
                arrayList.add(new k(getClass(), "resources", "Local URI namespace conflict between resources of device: " + cVar));
            }
        }
        if (arrayList.size() <= 0) {
            return (sl.c[]) hashSet.toArray(new sl.c[hashSet.size()]);
        }
        throw new ValidationException("Validation of device graph failed, call getErrors() on exception", arrayList);
    }

    public String l(ql.l lVar) {
        if (lVar.f() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(g(lVar.d()));
            sb.append("/svc/" + lVar.f().b() + "/" + lVar.f().a());
            return sb.toString();
        }
        throw new IllegalStateException("Can't generate local URI prefix without service ID");
    }

    public boolean m(URI uri) {
        return uri.toString().endsWith("/action");
    }

    public boolean n(URI uri) {
        return uri.toString().endsWith("/cb");
    }

    public boolean o(URI uri) {
        return uri.toString().endsWith("/event");
    }

    public URI p(ql.a aVar, URI uri) {
        if (!uri.isAbsolute() && !uri.getPath().startsWith("/")) {
            return a(g(aVar) + "/" + uri);
        }
        return uri;
    }
}
