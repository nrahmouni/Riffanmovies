package nk;

import java.io.IOException;
import org.eclipse.jetty.http.HttpException;

/* JADX INFO: compiled from: BlockingHttpConnection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e extends b {
    public static final vk.c D = vk.b.a(e.class);

    public ik.j e() throws IOException {
        ik.k kVar;
        ik.j jVar;
        ik.j jVar2;
        try {
            b.Q(this);
            ik.j jVar3 = this;
            while (((ik.b) this).b.isOpen() && jVar3 == this) {
                try {
                    try {
                        if (!((b) this).h.isComplete() && !((ik.b) this).b.z()) {
                            ((b) this).h.a();
                        }
                        if (((b) this).l.a() && !((b) this).l.isComplete() && !((ik.b) this).b.w()) {
                            ((b) this).l.z();
                        }
                        ((ik.b) this).b.flush();
                        if (((b) this).h.isComplete() && ((b) this).l.isComplete()) {
                            P();
                            if (((b) this).n.w() == 101 && (jVar2 = (ik.j) ((b) this).j.getAttribute("org.eclipse.jetty.io.Connection")) != null) {
                                jVar3 = jVar2;
                            }
                            if (!((b) this).l.s() && !((ik.b) this).b.w()) {
                                D.g("Safety net oshut!!! Please open a bugzilla", new Object[0]);
                                ((ik.b) this).b.o();
                            }
                        }
                        if (((ik.b) this).b.z() && ((b) this).l.p() && !((b) this).j.y().t()) {
                            kVar = ((ik.b) this).b;
                            kVar.close();
                        }
                    } catch (HttpException e) {
                        vk.c cVar = D;
                        if (cVar.f()) {
                            cVar.i("uri=" + ((b) this).g, new Object[0]);
                            cVar.i("fields=" + ((b) this).i, new Object[0]);
                            cVar.a(e);
                        }
                        ((b) this).l.B(e.getStatus(), e.getReason(), null, true);
                        ((b) this).h.reset();
                        ((ik.b) this).b.o();
                        if (((b) this).h.isComplete() && ((b) this).l.isComplete()) {
                            P();
                            if (((b) this).n.w() == 101 && (jVar = (ik.j) ((b) this).j.getAttribute("org.eclipse.jetty.io.Connection")) != null) {
                                jVar3 = jVar;
                            }
                            if (!((b) this).l.s() && !((ik.b) this).b.w()) {
                                cVar.g("Safety net oshut!!! Please open a bugzilla", new Object[0]);
                                ((ik.b) this).b.o();
                            }
                        }
                        if (((ik.b) this).b.z() && ((b) this).l.p() && !((b) this).j.y().t()) {
                            kVar = ((ik.b) this).b;
                        }
                    }
                } catch (Throwable th) {
                    if (((b) this).h.isComplete() && ((b) this).l.isComplete()) {
                        P();
                        if (((b) this).n.w() == 101) {
                        }
                        if (!((b) this).l.s() && !((ik.b) this).b.w()) {
                            D.g("Safety net oshut!!! Please open a bugzilla", new Object[0]);
                            ((ik.b) this).b.o();
                        }
                    }
                    if (((ik.b) this).b.z() && ((b) this).l.p() && !((b) this).j.y().t()) {
                        ((ik.b) this).b.close();
                    }
                    throw th;
                }
            }
            b.Q(null);
            ((b) this).h.q();
            ((b) this).l.q();
            return jVar3;
        } catch (Throwable th2) {
            b.Q(null);
            ((b) this).h.q();
            ((b) this).l.q();
            throw th2;
        }
    }

    public e(f fVar, ik.k kVar, p pVar) {
        super(fVar, kVar, pVar);
    }

    public void E() throws IOException {
        super.E();
    }
}
