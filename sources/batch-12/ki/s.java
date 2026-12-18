package ki;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s extends li.c<StateFlowImpl<?>> {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(StateFlowImpl<?> stateFlowImpl) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, r.a);
        return true;
    }

    public final Object e(mh.c<? super ih.s> cVar) {
        hi.o oVar = new hi.o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        if (!androidx.concurrent.futures.a.a(a, this, r.a, oVar)) {
            Result.a aVar = Result.Companion;
            oVar.resumeWith(Result.constructor-impl(ih.s.a));
        }
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objY == nh.a.f() ? objY : ih.s.a;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public mh.c<ih.s>[] b(StateFlowImpl<?> stateFlowImpl) {
        a.set(this, null);
        return li.b.a;
    }

    public final void g() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null || obj == r.b) {
                return;
            }
            if (obj == r.a) {
                if (androidx.concurrent.futures.a.a(a, this, obj, r.b)) {
                    return;
                }
            } else if (androidx.concurrent.futures.a.a(a, this, obj, r.a)) {
                Result.a aVar = Result.Companion;
                ((hi.o) obj).resumeWith(Result.constructor-impl(ih.s.a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = a.getAndSet(this, r.a);
        wh.p.d(andSet);
        return andSet == r.b;
    }
}
