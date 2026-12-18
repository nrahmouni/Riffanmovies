package i4;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import j3.u0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: CompositeMediaSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class e<T> extends i4.b {
    public final HashMap<T, b> f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Handler f18g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public c5.q f19h;

    /* JADX INFO: compiled from: CompositeMediaSource.java */
    public final class a implements b0 {
        public final T a;
        public b0.a b;

        public a(T t) {
            this.b = e.this.n(null);
            this.a = t;
        }

        public final boolean a(int i, @Nullable r.a aVar) {
            r.a aVarY;
            if (aVar != null) {
                aVarY = e.this.y(this.a, aVar);
                if (aVarY == null) {
                    return false;
                }
            } else {
                aVarY = null;
            }
            int iA = e.this.A(this.a, i);
            b0.a aVar2 = this.b;
            if (aVar2.a == iA && e5.h0.c(aVar2.b, aVarY)) {
                return true;
            }
            this.b = e.this.m(iA, aVarY, 0L);
            return true;
        }

        public final b0.c b(b0.c cVar) {
            long jZ = e.this.z(this.a, cVar.f);
            long jZ2 = e.this.z(this.a, cVar.g);
            return (jZ == cVar.f && jZ2 == cVar.g) ? cVar : new b0.c(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, jZ, jZ2);
        }

        public void c(int i, r.a aVar) {
            if (a(i, aVar) && e.this.F((r.a) e5.a.e(this.b.b))) {
                this.b.J();
            }
        }

        public void d(int i, @Nullable r.a aVar, b0.c cVar) {
            if (a(i, aVar)) {
                this.b.O(b(cVar));
            }
        }

        public void f(int i, @Nullable r.a aVar, b0.b bVar, b0.c cVar) {
            if (a(i, aVar)) {
                this.b.y(bVar, b(cVar));
            }
        }

        public void l(int i, @Nullable r.a aVar, b0.b bVar, b0.c cVar) {
            if (a(i, aVar)) {
                this.b.H(bVar, b(cVar));
            }
        }

        public void p(int i, @Nullable r.a aVar, b0.b bVar, b0.c cVar, IOException iOException, boolean z) {
            if (a(i, aVar)) {
                this.b.E(bVar, b(cVar), iOException, z);
            }
        }

        public void q(int i, r.a aVar) {
            if (a(i, aVar) && e.this.F((r.a) e5.a.e(this.b.b))) {
                this.b.I();
            }
        }

        public void s(int i, @Nullable r.a aVar, b0.b bVar, b0.c cVar) {
            if (a(i, aVar)) {
                this.b.B(bVar, b(cVar));
            }
        }

        public void t(int i, @Nullable r.a aVar, b0.c cVar) {
            if (a(i, aVar)) {
                this.b.m(b(cVar));
            }
        }

        public void v(int i, r.a aVar) {
            if (a(i, aVar)) {
                this.b.L();
            }
        }
    }

    public int A(T t, int i) {
        return i;
    }

    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public abstract void B(T t, r rVar, u0 u0Var);

    public boolean F(r.a aVar) {
        return true;
    }

    @Nullable
    public r.a y(T t, r.a aVar) {
        return aVar;
    }

    public long z(@Nullable T t, long j2) {
        return j2;
    }

    /* JADX INFO: compiled from: CompositeMediaSource.java */
    public static final class b {
        public final r a;
        public final r.b b;
        public final b0 c;

        public b(r rVar, r.b bVar, b0 b0Var) {
            this.a = rVar;
            this.b = bVar;
            this.c = b0Var;
        }
    }

    public final void D(T t, r rVar) {
        e5.a.a(!this.f.containsKey(t));
        d dVar = new d(this, t);
        a aVar = new a(t);
        this.f.put(t, new b(rVar, dVar, aVar));
        rVar.d((Handler) e5.a.e(this.f18g), aVar);
        rVar.j(dVar, this.f19h);
        if (r()) {
            return;
        }
        rVar.b(dVar);
    }

    public final void E(T t) {
        b bVar = (b) e5.a.e(this.f.remove(t));
        bVar.a.c(bVar.b);
        bVar.a.k(bVar.c);
    }

    @CallSuper
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator<b> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().a.maybeThrowSourceInfoRefreshError();
        }
    }

    @CallSuper
    public void p() {
        for (b bVar : this.f.values()) {
            bVar.a.b(bVar.b);
        }
    }

    @CallSuper
    public void q() {
        for (b bVar : this.f.values()) {
            bVar.a.i(bVar.b);
        }
    }

    @CallSuper
    public void s(@Nullable c5.q qVar) {
        this.f19h = qVar;
        this.f18g = new Handler();
    }

    @CallSuper
    public void u() {
        for (b bVar : this.f.values()) {
            bVar.a.c(bVar.b);
            bVar.a.k(bVar.c);
        }
        this.f.clear();
    }

    public final void w(T t) {
        b bVar = (b) e5.a.e(this.f.get(t));
        bVar.a.b(bVar.b);
    }

    public final void x(T t) {
        b bVar = (b) e5.a.e(this.f.get(t));
        bVar.a.i(bVar.b);
    }
}
