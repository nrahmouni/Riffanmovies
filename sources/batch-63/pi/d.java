package pi;

import ih.s;
import kotlinx.coroutines.selects.SelectKt;
import vh.l;
import vh.q;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d implements c {
    public final Object a;
    public final q<Object, h<?>, Object, s> b;
    public final q<h<?>, Object, Object, l<Throwable, s>> c;
    public final q<Object, Object, Object, Object> d;

    /* JADX WARN: Multi-variable type inference failed */
    public d(Object obj, q<Object, ? super h<?>, Object, s> qVar, q<? super h<?>, Object, Object, ? extends l<? super Throwable, s>> qVar2) {
        this.a = obj;
        this.b = qVar;
        this.c = qVar2;
        this.d = SelectKt.c();
    }

    @Override // pi.g
    public q<h<?>, Object, Object, l<Throwable, s>> a() {
        return this.c;
    }

    @Override // pi.g
    public q<Object, Object, Object, Object> b() {
        return this.d;
    }

    @Override // pi.g
    public q<Object, h<?>, Object, s> c() {
        return this.b;
    }

    @Override // pi.g
    public Object d() {
        return this.a;
    }

    public /* synthetic */ d(Object obj, q qVar, q qVar2, int i, wh.i iVar) {
        this(obj, qVar, (i & 4) != 0 ? null : qVar2);
    }
}
