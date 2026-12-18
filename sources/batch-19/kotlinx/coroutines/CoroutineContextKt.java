package kotlinx.coroutines;

import hi.f0;
import hi.i0;
import hi.m2;
import hi.n2;
import hi.q0;
import hi.u0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref;
import vh.p;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class CoroutineContextKt {
    public static final String b(kotlin.coroutines.d dVar) {
        return null;
    }

    public static final boolean c(kotlin.coroutines.d dVar) {
        return ((Boolean) dVar.fold(Boolean.FALSE, new p<Boolean, kotlin.coroutines.d.b, Boolean>() { // from class: kotlinx.coroutines.CoroutineContextKt$hasCopyableElements$1
            public final Boolean invoke(boolean z, kotlin.coroutines.d.b bVar) {
                return Boolean.valueOf(z || (bVar instanceof f0));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (kotlin.coroutines.d.b) obj2);
            }
        })).booleanValue();
    }

    public static final m2<?> f(oh.c cVar) {
        while (!(cVar instanceof q0) && (cVar = cVar.getCallerFrame()) != null) {
            if (cVar instanceof m2) {
                return (m2) cVar;
            }
        }
        return null;
    }

    public static final m2<?> g(mh.c<?> cVar, kotlin.coroutines.d dVar, Object obj) {
        if (!(cVar instanceof oh.c)) {
            return null;
        }
        if (!(dVar.get(n2.a) != null)) {
            return null;
        }
        m2<?> m2VarF = f((oh.c) cVar);
        if (m2VarF != null) {
            m2VarF.X0(dVar, obj);
        }
        return m2VarF;
    }

    public static final kotlin.coroutines.d a(kotlin.coroutines.d dVar, kotlin.coroutines.d dVar2, final boolean z) {
        boolean zC = c(dVar);
        boolean zC2 = c(dVar2);
        if (!zC && !zC2) {
            return dVar.plus(dVar2);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = dVar2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlin.coroutines.d dVar3 = (kotlin.coroutines.d) dVar.fold(emptyCoroutineContext, new p<kotlin.coroutines.d, kotlin.coroutines.d.b, kotlin.coroutines.d>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$folded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final kotlin.coroutines.d invoke(kotlin.coroutines.d dVar4, kotlin.coroutines.d.b bVar) {
                if (!(bVar instanceof f0)) {
                    return dVar4.plus(bVar);
                }
                kotlin.coroutines.d.b bVar2 = ((kotlin.coroutines.d) objectRef.element).get(bVar.getKey());
                if (bVar2 != null) {
                    Ref.ObjectRef<kotlin.coroutines.d> objectRef2 = objectRef;
                    objectRef2.element = ((kotlin.coroutines.d) objectRef2.element).minusKey(bVar.getKey());
                    return dVar4.plus(((f0) bVar).e(bVar2));
                }
                f0 f0VarL = (f0) bVar;
                if (z) {
                    f0VarL = f0VarL.l();
                }
                return dVar4.plus(f0VarL);
            }
        });
        if (zC2) {
            objectRef.element = ((kotlin.coroutines.d) objectRef.element).fold(emptyCoroutineContext, new p<kotlin.coroutines.d, kotlin.coroutines.d.b, kotlin.coroutines.d>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$1
                public final kotlin.coroutines.d invoke(kotlin.coroutines.d dVar4, kotlin.coroutines.d.b bVar) {
                    return bVar instanceof f0 ? dVar4.plus(((f0) bVar).l()) : dVar4.plus(bVar);
                }
            });
        }
        return dVar3.plus((kotlin.coroutines.d) objectRef.element);
    }

    public static final kotlin.coroutines.d d(i0 i0Var, kotlin.coroutines.d dVar) {
        kotlin.coroutines.d dVarA = a(i0Var.getCoroutineContext(), dVar, true);
        if (dVarA != u0.a() && dVarA.get(kotlin.coroutines.c.Z7) == null) {
            return dVarA.plus(u0.a());
        }
        return dVarA;
    }

    public static final kotlin.coroutines.d e(kotlin.coroutines.d dVar, kotlin.coroutines.d dVar2) {
        if (!c(dVar2)) {
            return dVar.plus(dVar2);
        }
        return a(dVar, dVar2, false);
    }
}
