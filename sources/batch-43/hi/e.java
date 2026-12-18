package hi;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: Await.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e<T> {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(e.class, "notCompletedCount");
    public final m0<T>[] a;
    private volatile int notCompletedCount;

    /* JADX INFO: compiled from: Await.kt */
    public final class a extends s1 {
        public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer");
        private volatile Object _disposer;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final n<List<? extends T>> f123e;
        public w0 f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(n<? super List<? extends T>> nVar) {
            this.f123e = nVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            q((Throwable) obj);
            return ih.s.a;
        }

        public void q(Throwable th) {
            if (th != null) {
                Object objF = this.f123e.F(th);
                if (objF != null) {
                    this.f123e.B(objF);
                    e<T>.b bVarT = t();
                    if (bVarT != null) {
                        bVarT.h();
                        return;
                    }
                    return;
                }
                return;
            }
            if (e.b.decrementAndGet(e.this) == 0) {
                n<List<? extends T>> nVar = this.f123e;
                m0[] m0VarArr = e.this.a;
                ArrayList arrayList = new ArrayList(m0VarArr.length);
                for (m0 m0Var : m0VarArr) {
                    arrayList.add(m0Var.h());
                }
                nVar.resumeWith(Result.constructor-impl(arrayList));
            }
        }

        public final e<T>.b t() {
            return (b) h.get(this);
        }

        public final w0 u() {
            w0 w0Var = this.f;
            if (w0Var != null) {
                return w0Var;
            }
            wh.p.y("handle");
            return null;
        }

        public final void v(e<T>.b bVar) {
            h.set(this, bVar);
        }

        public final void w(w0 w0Var) {
            this.f = w0Var;
        }
    }

    /* JADX INFO: compiled from: Await.kt */
    public final class b extends l {
        public final e<T>.a[] a;

        public b(e<T>.a[] aVarArr) {
            this.a = aVarArr;
        }

        public final void h() {
            for (e<T>.a aVar : this.a) {
                aVar.u().dispose();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            g((Throwable) obj);
            return ih.s.a;
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.a + ']';
        }

        @Override // hi.m
        public void g(Throwable th) {
            h();
        }
    }

    public final Object c(mh.c<? super List<? extends T>> cVar) throws Throwable {
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        int length = this.a.length;
        a[] aVarArr = new a[length];
        for (int i = 0; i < length; i++) {
            m0 m0Var = this.a[i];
            m0Var.start();
            a aVar = new a(oVar);
            aVar.w(m0Var.s(aVar));
            ih.s sVar = ih.s.a;
            aVarArr[i] = aVar;
        }
        e<T>.b bVar = new b(aVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            aVarArr[i2].v(bVar);
        }
        if (oVar.d()) {
            bVar.h();
        } else {
            oVar.z(bVar);
        }
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(m0<? extends T>[] m0VarArr) {
        this.a = m0VarArr;
        this.notCompletedCount = m0VarArr.length;
    }
}
