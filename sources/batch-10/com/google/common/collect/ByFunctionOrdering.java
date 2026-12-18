package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class ByFunctionOrdering<F, T> extends Ordering<F> implements Serializable {
    private static final long serialVersionUID = 0;
    public final k5.e<F, ? extends T> function;
    public final Ordering<T> ordering;

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByFunctionOrdering)) {
            return false;
        }
        ByFunctionOrdering byFunctionOrdering = (ByFunctionOrdering) obj;
        return this.function.equals(byFunctionOrdering.function) && this.ordering.equals(byFunctionOrdering.ordering);
    }

    public int hashCode() {
        return k5.i.b(new Object[]{this.function, this.ordering});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public int compare(F f, F f2) {
        return this.ordering.compare(this.function.apply(f), this.function.apply(f2));
    }

    public String toString() {
        return this.ordering + ".onResultOf(" + this.function + ")";
    }

    public ByFunctionOrdering(k5.e<F, ? extends T> eVar, Ordering<T> ordering) {
        this.function = (k5.e) k5.l.m(eVar);
        this.ordering = (Ordering) k5.l.m(ordering);
    }
}
