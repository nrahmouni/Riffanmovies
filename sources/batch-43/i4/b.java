package i4;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import j3.u0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: BaseMediaSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class b implements r {
    public final ArrayList<r.b> a = new ArrayList<>(1);
    public final HashSet<r.b> b = new HashSet<>(1);
    public final b0.a c = new b0.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Looper f131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public u0 f132e;

    public final b0.a o(r.a aVar, long j) {
        e5.a.a(aVar != null);
        return this.c.P(0, aVar, j);
    }

    public void p() {
    }

    public void q() {
    }

    public abstract void s(@Nullable c5.q qVar);

    public abstract void u();

    @Override // i4.r
    public final void b(r.b bVar) {
        boolean z = !this.b.isEmpty();
        this.b.remove(bVar);
        if (z && this.b.isEmpty()) {
            p();
        }
    }

    @Override // i4.r
    public final void c(r.b bVar) {
        this.a.remove(bVar);
        if (!this.a.isEmpty()) {
            b(bVar);
            return;
        }
        this.f131d = null;
        this.f132e = null;
        this.b.clear();
        u();
    }

    @Override // i4.r
    public final void d(Handler handler, b0 b0Var) {
        this.c.j(handler, b0Var);
    }

    @Override // i4.r
    public final void i(r.b bVar) {
        e5.a.e(this.f131d);
        boolean zIsEmpty = this.b.isEmpty();
        this.b.add(bVar);
        if (zIsEmpty) {
            q();
        }
    }

    @Override // i4.r
    public final void k(b0 b0Var) {
        this.c.M(b0Var);
    }

    public final b0.a m(int i, @Nullable r.a aVar, long j) {
        return this.c.P(i, aVar, j);
    }

    public final b0.a n(@Nullable r.a aVar) {
        return this.c.P(0, aVar, 0L);
    }

    public final boolean r() {
        return !this.b.isEmpty();
    }

    public final void t(u0 u0Var) {
        this.f132e = u0Var;
        Iterator<r.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(this, u0Var);
        }
    }

    @Override // i4.r
    public final void j(r.b bVar, @Nullable c5.q qVar) {
        boolean z;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f131d;
        if (looper != null && looper != looperMyLooper) {
            z = false;
        } else {
            z = true;
        }
        e5.a.a(z);
        u0 u0Var = this.f132e;
        this.a.add(bVar);
        if (this.f131d == null) {
            this.f131d = looperMyLooper;
            this.b.add(bVar);
            s(qVar);
        } else if (u0Var != null) {
            i(bVar);
            bVar.a(this, u0Var);
        }
    }
}
