package org.eclipse.jetty.servlet;

import gh.k;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.UnavailableException;
import uk.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class Holder<T> extends uk.a implements e {
    public static final vk.c r = vk.b.a(Holder.class);
    public final Source j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient Class<? extends T> f33k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map<String, String> f34l = new HashMap(3);
    public String m;
    public boolean n;
    public boolean o;
    public String p;
    public org.eclipse.jetty.servlet.c q;

    public enum Source {
        EMBEDDED,
        JAVAX_API,
        DESCRIPTOR,
        ANNOTATION
    }

    public class b {
        public b() {
        }

        public String getInitParameter(String str) {
            return Holder.this.getInitParameter(str);
        }

        public Enumeration getInitParameterNames() {
            return Holder.this.o0();
        }

        public k getServletContext() {
            return Holder.this.q.P0();
        }
    }

    public class c {
        public c() {
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Source.values().length];
            a = iArr;
            try {
                iArr[Source.JAVAX_API.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Source.DESCRIPTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Source.ANNOTATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void d0() throws Exception {
        String str;
        if (this.f33k == null && ((str = this.m) == null || str.equals(""))) {
            throw new UnavailableException("No class for Servlet or Filter for " + this.p);
        }
        if (this.f33k == null) {
            try {
                this.f33k = tk.k.c(Holder.class, this.m);
                vk.c cVar = r;
                if (cVar.f()) {
                    cVar.i("Holding {}", new Object[]{this.f33k});
                }
            } catch (Exception e) {
                r.e(e);
                throw new UnavailableException(e.getMessage());
            }
        }
    }

    public void e0() throws Exception {
        if (this.n) {
            return;
        }
        this.f33k = null;
    }

    public String getInitParameter(String str) {
        Map<String, String> map = this.f34l;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public String getName() {
        return this.p;
    }

    public String m0() {
        return this.m;
    }

    public Class<? extends T> n0() {
        return this.f33k;
    }

    public Enumeration o0() {
        Map<String, String> map = this.f34l;
        return map == null ? Collections.enumeration(Collections.EMPTY_LIST) : Collections.enumeration(map.keySet());
    }

    public org.eclipse.jetty.servlet.c p0() {
        return this.q;
    }

    public Source q0() {
        return this.j;
    }

    public boolean r0() {
        return this.o;
    }

    public void s0(String str) {
        this.m = str;
        this.f33k = null;
        if (this.p == null) {
            this.p = str + "-" + Integer.toHexString(hashCode());
        }
    }

    public void t0(Class<? extends T> cls) {
        this.f33k = cls;
        if (cls != null) {
            this.m = cls.getName();
            if (this.p == null) {
                this.p = cls.getName() + "-" + Integer.toHexString(hashCode());
            }
        }
    }

    public String toString() {
        return this.p;
    }

    public void u0(String str, String str2) {
        this.f34l.put(str, str2);
    }

    public void v0(String str) {
        this.p = str;
    }

    public void w0(org.eclipse.jetty.servlet.c cVar) {
        this.q = cVar;
    }

    public void z(Appendable appendable, String str) throws IOException {
        appendable.append(this.p).append("==").append(this.m).append(" - ").append(uk.a.g0(this)).append("\n");
        uk.b.p0(appendable, str, new Collection[]{this.f34l.entrySet()});
    }

    public Holder(Source source) {
        this.j = source;
        int i = a.a[source.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            this.o = true;
        } else {
            this.o = false;
        }
    }
}
