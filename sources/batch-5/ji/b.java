package ji;

import hi.t1;
import ih.s;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.JobCancellationException;

/* JADX INFO: compiled from: ChannelCoroutine.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b<E> extends hi.a<s> implements a<E> {
    public final a<E> d;

    @Override // ji.m
    public boolean A() {
        return this.d.A();
    }

    @Override // ji.l
    public Object E(mh.c<? super E> cVar) {
        return this.d.E(cVar);
    }

    @Override // ji.m
    public boolean J(Throwable th) {
        return this.d.J(th);
    }

    public void V(Throwable th) {
        CancellationException cancellationExceptionL0 = t1.L0(this, th, null, 1, null);
        this.d.a(cancellationExceptionL0);
        T(cancellationExceptionL0);
    }

    @Override // ji.l
    public c<E> iterator() {
        return this.d.iterator();
    }

    @Override // ji.m
    public Object o(E e) {
        return this.d.o(e);
    }

    @Override // ji.l
    public Object p(mh.c<? super kotlinx.coroutines.channels.a<? extends E>> cVar) {
        Object objP = this.d.p(cVar);
        nh.a.f();
        return objP;
    }

    @Override // ji.l
    public pi.e<kotlinx.coroutines.channels.a<E>> v() {
        return this.d.v();
    }

    @Override // ji.m
    public Object w(E e, mh.c<? super s> cVar) {
        return this.d.w(e, cVar);
    }

    @Override // ji.l
    public Object x() {
        return this.d.x();
    }

    @Override // ji.m
    public void y(vh.l<? super Throwable, s> lVar) {
        this.d.y(lVar);
    }

    public final a<E> W0() {
        return this.d;
    }

    public b(kotlin.coroutines.d dVar, a<E> aVar, boolean z, boolean z2) {
        super(dVar, z, z2);
        this.d = aVar;
    }

    @Override // ji.l
    public final void a(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(t1.M(this), null, this);
        }
        V(cancellationException);
    }
}
