package t;

import java.util.Iterator;

/* JADX INFO: compiled from: PlayComponent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d implements q.c {
    public final a a;

    public void a(int i) {
        c cVarB = this.a.B();
        if (cVarB == null || cVarB.e() == null) {
            return;
        }
        this.a.g0(cVarB.e().get(i));
    }

    public void b() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void c() {
        this.a.i0();
    }

    public void d() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void f() {
        this.a.f0(true);
    }

    public void g(boolean z) {
        if (!(z && this.a.D() != null)) {
            Iterator<q.d> it = this.a.E().iterator();
            while (it.hasNext()) {
                it.next().onDestroy();
            }
        } else {
            a aVarB = e.a().b();
            if (aVarB == null || !this.a.toString().equals(aVarB.toString())) {
                return;
            }
            aVarB.T();
        }
    }

    public d(a aVar) {
        this.a = aVar;
    }

    public void e() {
        e.a().e(true);
        this.a.P();
    }
}
