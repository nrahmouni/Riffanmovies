package kotlin;

import ih.h;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class SafePublicationLazyImpl<T> implements h<T>, Serializable {
    public static final a Companion = new a(null);
    public static final AtomicReferenceFieldUpdater<SafePublicationLazyImpl<?>, Object> a = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    private volatile Object _value;

    /* JADX INFO: renamed from: final, reason: not valid java name */
    private final Object f0final;
    private volatile vh.a<? extends T> initializer;

    /* JADX INFO: compiled from: LazyJVM.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    public SafePublicationLazyImpl(vh.a<? extends T> aVar) {
        p.g(aVar, "initializer");
        this.initializer = aVar;
        ih.p pVar = ih.p.a;
        this._value = pVar;
        this.f0final = pVar;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    public T getValue() {
        T t = (T) this._value;
        ih.p pVar = ih.p.a;
        if (t != pVar) {
            return t;
        }
        vh.a<? extends T> aVar = this.initializer;
        if (aVar != null) {
            T t2 = (T) aVar.invoke();
            if (androidx.concurrent.futures.a.a(a, this, pVar, t2)) {
                this.initializer = null;
                return t2;
            }
        }
        return (T) this._value;
    }

    public boolean isInitialized() {
        return this._value != ih.p.a;
    }

    public String toString() {
        if (isInitialized()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
