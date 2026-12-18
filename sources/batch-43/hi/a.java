package hi;

import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class a<T> extends t1 implements mh.c<T>, i0 {
    public final kotlin.coroutines.d c;

    public void T0(Throwable th, boolean z) {
    }

    public void U0(T t) {
    }

    @Override // mh.c
    public final void resumeWith(Object obj) {
        Object objV0 = v0(e0.d(obj, null, 1, null));
        if (objV0 == u1.b) {
            return;
        }
        S0(objV0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0(Object obj) {
        if (!(obj instanceof b0)) {
            U0(obj);
        } else {
            b0 b0Var = (b0) obj;
            T0(b0Var.a, b0Var.a());
        }
    }

    public String Y() {
        return k0.a(this) + " was cancelled";
    }

    @Override // mh.c
    public final kotlin.coroutines.d getContext() {
        return this.c;
    }

    public kotlin.coroutines.d getCoroutineContext() {
        return this.c;
    }

    public final void o0(Throwable th) {
        h0.a(this.c, th);
    }

    public String x0() {
        String strB = CoroutineContextKt.b(this.c);
        if (strB == null) {
            return super.x0();
        }
        return '\"' + strB + "\":" + super.x0();
    }

    public a(kotlin.coroutines.d dVar, boolean z, boolean z2) {
        super(z2);
        if (z) {
            p0((m1) dVar.get(m1.X7));
        }
        this.c = dVar.plus(this);
    }

    public void S0(Object obj) {
        Q(obj);
    }

    public final <R> void V0(CoroutineStart coroutineStart, R r, vh.p<? super R, ? super mh.c<? super T>, ? extends Object> pVar) {
        coroutineStart.invoke(pVar, r, this);
    }

    public boolean isActive() {
        return super.isActive();
    }
}
