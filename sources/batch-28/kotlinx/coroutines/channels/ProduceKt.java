package kotlinx.coroutines.channels;

import hi.i0;
import hi.m1;
import hi.n;
import hi.o;
import ih.s;
import ji.i;
import ji.j;
import ji.l;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import mh.c;
import oh.f;
import vh.p;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ProduceKt {
    public static final <E> l<E> b(i0 i0Var, d dVar, int i, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, vh.l<? super Throwable, s> lVar, p<? super j<? super E>, ? super c<? super s>, ? extends Object> pVar) {
        i iVar = new i(CoroutineContextKt.d(i0Var, dVar), ji.d.b(i, bufferOverflow, null, 4, null));
        if (lVar != null) {
            iVar.s(lVar);
        }
        iVar.V0(coroutineStart, iVar, pVar);
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object a(j<?> jVar, vh.a<s> aVar, c<? super s> cVar) {
        ProduceKt$awaitClose$1 produceKt$awaitClose$1;
        if (cVar instanceof ProduceKt$awaitClose$1) {
            produceKt$awaitClose$1 = (ProduceKt$awaitClose$1) cVar;
            int i = produceKt$awaitClose$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                produceKt$awaitClose$1.label = i - Integer.MIN_VALUE;
            } else {
                produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(cVar);
            }
        } else {
            produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(cVar);
        }
        Object obj = produceKt$awaitClose$1.result;
        Object objF = nh.a.f();
        int i2 = produceKt$awaitClose$1.label;
        try {
            if (i2 == 0) {
                kotlin.c.b(obj);
                if (!(produceKt$awaitClose$1.getContext().get(m1.X7) == jVar)) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                produceKt$awaitClose$1.L$0 = jVar;
                produceKt$awaitClose$1.L$1 = aVar;
                produceKt$awaitClose$1.label = 1;
                final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(produceKt$awaitClose$1), 1);
                oVar.E();
                jVar.y(new vh.l<Throwable, s>() { // from class: kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return s.a;
                    }

                    public final void invoke(Throwable th) {
                        n<s> nVar = oVar;
                        Result.a aVar2 = Result.Companion;
                        nVar.resumeWith(Result.constructor-impl(s.a));
                    }
                });
                Object objY = oVar.y();
                if (objY == nh.a.f()) {
                    f.c(produceKt$awaitClose$1);
                }
                if (objY == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (vh.a) produceKt$awaitClose$1.L$1;
                kotlin.c.b(obj);
            }
            aVar.invoke();
            return s.a;
        } catch (Throwable th) {
            aVar.invoke();
            throw th;
        }
    }

    public static final <E> l<E> c(i0 i0Var, d dVar, int i, p<? super j<? super E>, ? super c<? super s>, ? extends Object> pVar) {
        return b(i0Var, dVar, i, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, pVar);
    }

    public static /* synthetic */ l d(i0 i0Var, d dVar, int i, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, vh.l lVar, p pVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dVar = EmptyCoroutineContext.INSTANCE;
        }
        d dVar2 = dVar;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if ((i2 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        if ((i2 & 16) != 0) {
            lVar = null;
        }
        return b(i0Var, dVar2, i3, bufferOverflow2, coroutineStart2, lVar, pVar);
    }

    public static /* synthetic */ l e(i0 i0Var, d dVar, int i, p pVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dVar = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return c(i0Var, dVar, i, pVar);
    }
}
