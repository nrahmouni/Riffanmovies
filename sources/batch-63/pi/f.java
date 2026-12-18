package pi;

import ih.s;
import vh.l;
import vh.q;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f<Q> implements e<Q> {
    public final Object a;
    public final q<Object, h<?>, Object, s> b;
    public final q<Object, Object, Object, Object> c;
    public final q<h<?>, Object, Object, l<Throwable, s>> d;

    @Override // pi.g
    public q<h<?>, Object, Object, l<Throwable, s>> a() {
        return this.d;
    }

    @Override // pi.g
    public q<Object, Object, Object, Object> b() {
        return this.c;
    }

    @Override // pi.g
    public q<Object, h<?>, Object, s> c() {
        return this.b;
    }

    @Override // pi.g
    public Object d() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(Object obj, q<Object, ? super h<?>, Object, s> qVar, q<Object, Object, Object, ? extends Object> qVar2, q<? super h<?>, Object, Object, ? extends l<? super Throwable, s>> qVar3) {
        this.a = obj;
        this.b = qVar;
        this.c = qVar2;
        this.d = qVar3;
    }
}
