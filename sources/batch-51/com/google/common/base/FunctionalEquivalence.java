package com.google.common.base;

import java.io.Serializable;
import k5.e;
import k5.i;
import k5.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class FunctionalEquivalence<F, T> extends Equivalence<F> implements Serializable {
    private static final long serialVersionUID = 0;
    private final e<? super F, ? extends T> function;
    private final Equivalence<T> resultEquivalence;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FunctionalEquivalence)) {
            return false;
        }
        FunctionalEquivalence functionalEquivalence = (FunctionalEquivalence) obj;
        return this.function.equals(functionalEquivalence.function) && this.resultEquivalence.equals(functionalEquivalence.resultEquivalence);
    }

    public int hashCode() {
        return i.b(new Object[]{this.function, this.resultEquivalence});
    }

    public boolean doEquivalent(F f, F f2) {
        return this.resultEquivalence.equivalent(this.function.apply(f), this.function.apply(f2));
    }

    public int doHash(F f) {
        return this.resultEquivalence.hash(this.function.apply(f));
    }

    public String toString() {
        return this.resultEquivalence + ".onResultOf(" + this.function + ")";
    }

    public FunctionalEquivalence(e<? super F, ? extends T> eVar, Equivalence<T> equivalence) {
        this.function = (e) l.m(eVar);
        this.resultEquivalence = (Equivalence) l.m(equivalence);
    }
}
