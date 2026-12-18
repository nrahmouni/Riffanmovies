package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ki.b;
import ki.h;
import ki.r;
import ki.s;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.BufferOverflow;
import li.i;
import li.l;
import mh.c;
import mi.d0;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class StateFlowImpl<T> extends li.a<s> implements h<T>, b, i<T> {
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state");
    private volatile Object _state;
    public int e;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StateFlowImpl$collect$1, reason: invalid class name */
    /* JADX INFO: compiled from: StateFlow.kt */
    @d(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {384, 396, 401}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ StateFlowImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StateFlowImpl<T> stateFlowImpl, c<? super AnonymousClass1> cVar) {
            super(cVar);
            this.this$0 = stateFlowImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.collect(null, this);
        }
    }

    public final boolean p(Object obj, Object obj2) {
        int i;
        li.c[] cVarArrM;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !p.b(obj3, obj)) {
                return false;
            }
            if (p.b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.e;
            if ((i2 & 1) != 0) {
                this.e = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.e = i3;
            li.c[] cVarArrM2 = m();
            ih.s sVar = ih.s.a;
            while (true) {
                s[] sVarArr = (s[]) cVarArrM2;
                if (sVarArr != null) {
                    for (s sVar2 : sVarArr) {
                        if (sVar2 != null) {
                            sVar2.g();
                        }
                    }
                }
                synchronized (this) {
                    i = this.e;
                    if (i == i3) {
                        this.e = i3 + 1;
                        return true;
                    }
                    cVarArrM = m();
                    ih.s sVar3 = ih.s.a;
                }
                cVarArrM2 = cVarArrM;
                i3 = i;
            }
        }
    }

    public boolean a(T t, T t2) {
        if (t == null) {
            t = (T) l.a;
        }
        if (t2 == null) {
            t2 = (T) l.a;
        }
        return p(t, t2);
    }

    public void b() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ae */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:50:0x00da */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [li.c] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, ki.s] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00d8 -> B:34:0x00a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00ea -> B:34:0x00a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions count limit reached at block B:10:0x0026
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public java.lang.Object collect(ki.c<? super T> r11, mh.c<?> r12) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StateFlowImpl.collect(ki.c, mh.c):java.lang.Object");
    }

    public T getValue() {
        d0 d0Var = l.a;
        T t = (T) f.get(this);
        if (t == d0Var) {
            return null;
        }
        return t;
    }

    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public s i() {
        return new s();
    }

    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public s[] j(int i) {
        return new s[i];
    }

    public void setValue(T t) {
        if (t == null) {
            t = (T) l.a;
        }
        p(null, t);
    }

    public StateFlowImpl(Object obj) {
        this._state = obj;
    }

    public boolean c(T t) {
        setValue(t);
        return true;
    }

    public b<T> d(kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        return r.d(this, dVar, i, bufferOverflow);
    }

    public Object emit(T t, c<? super ih.s> cVar) {
        setValue(t);
        return ih.s.a;
    }
}
