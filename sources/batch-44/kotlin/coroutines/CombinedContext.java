package kotlin.coroutines;

import ih.s;
import java.io.Serializable;
import kotlin.coroutines.CombinedContext;
import kotlin.jvm.internal.Ref;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class CombinedContext implements d, Serializable {
    private final d.b element;
    private final d left;

    /* JADX INFO: compiled from: CoroutineContextImpl.kt */
    public static final class Serialized implements Serializable {
        public static final a Companion = new a(null);
        private static final long serialVersionUID = 0;
        private final d[] elements;

        /* JADX INFO: compiled from: CoroutineContextImpl.kt */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(i iVar) {
                this();
            }
        }

        public Serialized(d[] dVarArr) {
            p.g(dVarArr, "elements");
            this.elements = dVarArr;
        }

        private final Object readResolve() {
            d[] dVarArr = this.elements;
            d dVarPlus = EmptyCoroutineContext.INSTANCE;
            for (d dVar : dVarArr) {
                dVarPlus = dVarPlus.plus(dVar);
            }
            return dVarPlus;
        }

        public final d[] getElements() {
            return this.elements;
        }
    }

    public final int o() {
        int i = 2;
        CombinedContext combinedContext = this;
        while (true) {
            d dVar = combinedContext.left;
            combinedContext = dVar instanceof CombinedContext ? (CombinedContext) dVar : null;
            if (combinedContext == null) {
                return i;
            }
            i++;
        }
    }

    public CombinedContext(d dVar, d.b bVar) {
        p.g(dVar, "left");
        p.g(bVar, "element");
        this.left = dVar;
        this.element = bVar;
    }

    public static final String p(String str, d.b bVar) {
        p.g(str, "acc");
        p.g(bVar, "element");
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    public static final s r(d[] dVarArr, Ref.IntRef intRef, s sVar, d.b bVar) {
        p.g(sVar, "<unused var>");
        p.g(bVar, "element");
        int i = intRef.element;
        intRef.element = i + 1;
        dVarArr[i] = bVar;
        return s.a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CombinedContext) {
                CombinedContext combinedContext = (CombinedContext) obj;
                if (combinedContext.o() != o() || !combinedContext.n(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public <R> R fold(R r, vh.p<? super R, ? super d.b, ? extends R> pVar) {
        p.g(pVar, "operation");
        return (R) pVar.invoke(this.left.fold(r, pVar), this.element);
    }

    public <E extends d.b> E get(d.c<E> cVar) {
        p.g(cVar, "key");
        CombinedContext combinedContext = this;
        while (true) {
            E e = (E) combinedContext.element.get(cVar);
            if (e != null) {
                return e;
            }
            d dVar = combinedContext.left;
            if (!(dVar instanceof CombinedContext)) {
                return (E) dVar.get(cVar);
            }
            combinedContext = (CombinedContext) dVar;
        }
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    public d minusKey(d.c<?> cVar) {
        p.g(cVar, "key");
        if (this.element.get(cVar) != null) {
            return this.left;
        }
        d dVarMinusKey = this.left.minusKey(cVar);
        if (dVarMinusKey == this.left) {
            return this;
        }
        return dVarMinusKey == EmptyCoroutineContext.INSTANCE ? this.element : new CombinedContext(dVarMinusKey, this.element);
    }

    public final boolean n(CombinedContext combinedContext) {
        while (k(combinedContext.element)) {
            d dVar = combinedContext.left;
            if (!(dVar instanceof CombinedContext)) {
                p.e(dVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return k((d.b) dVar);
            }
            combinedContext = (CombinedContext) dVar;
        }
        return false;
    }

    public String toString() {
        return '[' + ((String) fold("", new vh.p() { // from class: mh.b
            public final Object invoke(Object obj, Object obj2) {
                return CombinedContext.p((String) obj, (kotlin.coroutines.d.b) obj2);
            }
        })) + ']';
    }

    private final Object writeReplace() {
        boolean z;
        int iO = o();
        final d[] dVarArr = new d[iO];
        final Ref.IntRef intRef = new Ref.IntRef();
        fold(s.a, new vh.p() { // from class: mh.a
            public final Object invoke(Object obj, Object obj2) {
                return CombinedContext.r(dVarArr, intRef, (s) obj, (kotlin.coroutines.d.b) obj2);
            }
        });
        if (intRef.element == iO) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new Serialized(dVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final boolean k(d.b bVar) {
        return p.b(get(bVar.getKey()), bVar);
    }

    public d plus(d dVar) {
        return d.a.b(this, dVar);
    }
}
