package com.trello.rxlifecycle2;

import com.trello.rxlifecycle2.internal.Preconditions;
import fg.c;
import fg.e;
import fg.g;
import fg.i;
import fg.k;
import fg.p;
import fg.q;
import fg.t;
import fg.v;
import fg.w;
import io.reactivex.BackpressureStrategy;
import mm.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class LifecycleTransformer<T> implements q<T, T>, w<T, T> {
    public final k<?> observable;

    @Override // fg.q
    public p<T> apply(k<T> kVar) {
        return kVar.takeUntil(this.observable);
    }

    public a<T> apply(e<T> eVar) {
        return eVar.o(this.observable.toFlowable(BackpressureStrategy.LATEST));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LifecycleTransformer.class != obj.getClass()) {
            return false;
        }
        return this.observable.equals(((LifecycleTransformer) obj).observable);
    }

    public int hashCode() {
        return this.observable.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.observable + '}';
    }

    public LifecycleTransformer(k<?> kVar) {
        Preconditions.checkNotNull(kVar, "observable == null");
        this.observable = kVar;
    }

    @Override // fg.w
    public v<T> apply(t<T> tVar) {
        return tVar.o(this.observable.firstOrError());
    }

    public i<T> apply(g<T> gVar) {
        return gVar.e(this.observable.firstElement());
    }

    public c apply(fg.a aVar) {
        return fg.a.c(aVar, this.observable.flatMapCompletable(Functions.CANCEL_COMPLETABLE));
    }
}
