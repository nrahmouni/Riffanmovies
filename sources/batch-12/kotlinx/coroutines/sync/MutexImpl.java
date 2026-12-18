package kotlinx.coroutines.sync;

import hi.k0;
import hi.n;
import hi.o;
import hi.o2;
import ih.s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import mi.a0;
import oh.f;
import pi.h;
import qi.a;
import qi.b;
import vh.l;
import vh.q;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MutexImpl extends SemaphoreImpl implements a {
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "owner");
    public final q<h<?>, Object, Object, l<Throwable, s>> h;
    private volatile Object owner;

    /* JADX INFO: compiled from: Mutex.kt */
    public final class CancellableContinuationWithOwner implements n<s>, o2 {
        public final o<s> a;
        public final Object b;

        public void B(Object obj) {
            this.a.B(obj);
        }

        public Object F(Throwable th) {
            return this.a.F(th);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void I(CoroutineDispatcher coroutineDispatcher, s sVar) {
            this.a.I(coroutineDispatcher, sVar);
        }

        public boolean d() {
            return this.a.d();
        }

        public void e(a0<?> a0Var, int i) {
            this.a.e(a0Var, i);
        }

        public d getContext() {
            return this.a.getContext();
        }

        public boolean isActive() {
            return this.a.isActive();
        }

        public boolean n(Throwable th) {
            return this.a.n(th);
        }

        public void resumeWith(Object obj) {
            this.a.resumeWith(obj);
        }

        public void z(l<? super Throwable, s> lVar) {
            this.a.z(lVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CancellableContinuationWithOwner(o<? super s> oVar, Object obj) {
            this.a = oVar;
            this.b = obj;
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public Object r(s sVar, Object obj, l<? super Throwable, s> lVar) {
            final MutexImpl mutexImpl = MutexImpl.this;
            Object objR = this.a.r(sVar, obj, new l<Throwable, s>() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$tryResume$token$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Throwable) obj2);
                    return s.a;
                }

                public final void invoke(Throwable th) {
                    MutexImpl.i.set(mutexImpl, this.b);
                    mutexImpl.b(this.b);
                }
            });
            if (objR != null) {
                MutexImpl.i.set(MutexImpl.this, this.b);
            }
            return objR;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void K(s sVar, l<? super Throwable, s> lVar) {
            MutexImpl.i.set(MutexImpl.this, this.b);
            o<s> oVar = this.a;
            final MutexImpl mutexImpl = MutexImpl.this;
            oVar.K(sVar, new l<Throwable, s>() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$resume$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return s.a;
                }

                public final void invoke(Throwable th) {
                    mutexImpl.b(this.b);
                }
            });
        }
    }

    public MutexImpl(boolean z) {
        super(1, z ? 1 : 0);
        this.owner = z ? null : b.c();
        this.h = new q<h<?>, Object, Object, l<? super Throwable, ? extends s>>() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1
            {
                super(3);
            }

            public final l<Throwable, s> invoke(h<?> hVar, final Object obj, Object obj2) {
                final MutexImpl mutexImpl = this.this$0;
                return new l<Throwable, s>() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((Throwable) obj3);
                        return s.a;
                    }

                    public final void invoke(Throwable th) {
                        mutexImpl.b(obj);
                    }
                };
            }
        };
    }

    public Object a(Object obj, c<? super s> cVar) {
        return o(this, obj, cVar);
    }

    public String toString() {
        return "Mutex@" + k0.b(this) + "[isLocked=" + n() + ",owner=" + i.get(this) + ']';
    }

    public static /* synthetic */ Object o(MutexImpl mutexImpl, Object obj, c<? super s> cVar) {
        if (mutexImpl.q(obj)) {
            return s.a;
        }
        Object objP = mutexImpl.p(obj, cVar);
        if (objP == nh.a.f()) {
            return objP;
        }
        return s.a;
    }

    public void b(Object obj) {
        boolean z;
        while (n()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != b.c()) {
                if (obj2 != obj && obj != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj2, b.c())) {
                        h();
                        return;
                    }
                } else {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public boolean m(Object obj) {
        while (n()) {
            Object obj2 = i.get(this);
            if (obj2 != b.c()) {
                if (obj2 != obj) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public boolean n() {
        if (g() == 0) {
            return true;
        }
        return false;
    }

    public final Object p(Object obj, c<? super s> cVar) {
        o oVarB = hi.q.b(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        try {
            c(new CancellableContinuationWithOwner(oVarB, obj));
            Object objY = oVarB.y();
            if (objY == nh.a.f()) {
                f.c(cVar);
            }
            if (objY == nh.a.f()) {
                return objY;
            }
            return s.a;
        } catch (Throwable th) {
            oVarB.P();
            throw th;
        }
    }

    public boolean q(Object obj) {
        int iR = r(obj);
        if (iR == 0) {
            return true;
        }
        if (iR != 1) {
            if (iR != 2) {
                throw new IllegalStateException("unexpected".toString());
            }
            throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
        }
        return false;
    }

    public final int r(Object obj) {
        while (!i()) {
            if (obj != null) {
                if (m(obj)) {
                    return 2;
                }
                if (n()) {
                    return 1;
                }
            } else {
                return 1;
            }
        }
        i.set(this, obj);
        return 0;
    }
}
