package org.eclipse.jetty.servlet;

import gh.d;
import gh.f;
import javax.servlet.ServletException;

/* JADX INFO: compiled from: FilterHolder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a extends Holder<d> {
    public static final vk.c u = vk.b.a(a.class);
    public transient d s;
    public transient C0015a t;

    /* JADX INFO: renamed from: org.eclipse.jetty.servlet.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FilterHolder.java */
    public class C0015a extends Holder<d>.b implements f {
        public C0015a() {
            super(a.this);
        }
    }

    public a() {
        this(Holder.Source.EMBEDDED);
    }

    public a(Holder.Source source) {
        super(source);
    }

    @Override // uk.a
    public void e0() throws Exception {
        d dVar = this.s;
        if (dVar != null) {
            try {
                x0(dVar);
            } catch (Exception e) {
                u.e(e);
            }
        }
        if (!((Holder) this).n) {
            this.s = null;
        }
        this.t = null;
        super.e0();
    }

    public void x0(Object obj) throws Exception {
        if (obj == null) {
            return;
        }
        d dVar = (d) obj;
        dVar.destroy();
        p0().J0(dVar);
    }

    public d y0() {
        return this.s;
    }

    @Override // uk.a
    public void d0() throws Exception {
        super.d0();
        if (d.class.isAssignableFrom(((Holder) this).k)) {
            if (this.s == null) {
                try {
                    this.s = ((b.a) ((Holder) this).q.P0()).j(n0());
                } catch (ServletException e) {
                    Throwable rootCause = e.getRootCause();
                    if (!(rootCause instanceof InstantiationException)) {
                        if (rootCause instanceof IllegalAccessException) {
                            throw ((IllegalAccessException) rootCause);
                        }
                        throw e;
                    }
                    throw ((InstantiationException) rootCause);
                }
            }
            C0015a c0015a = new C0015a();
            this.t = c0015a;
            this.s.a(c0015a);
            return;
        }
        String str = ((Holder) this).k + " is not a javax.servlet.Filter";
        super.stop();
        throw new IllegalStateException(str);
    }

    public String toString() {
        return getName();
    }
}
