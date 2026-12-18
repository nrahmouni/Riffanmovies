package com.google.common.base;

import java.io.Serializable;
import k5.h;
import k5.l;
import k5.p;
import k5.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Suppliers {

    public static class MemoizingSupplier<T> implements p<T>, Serializable {
        private static final long serialVersionUID = 0;
        public final p<T> delegate;
        public volatile transient boolean initialized;
        public transient T value;

        @Override // k5.p
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t = this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        return t;
                    }
                }
            }
            return (T) h.a(this.value);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.initialized) {
                obj = "<supplier that returned " + this.value + ">";
            } else {
                obj = this.delegate;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }

        public MemoizingSupplier(p<T> pVar) {
            this.delegate = (p) l.m(pVar);
        }
    }

    public static class a<T> implements p<T> {
        public static final p<Void> c = new q();
        public volatile p<T> a;
        public T b;

        public static /* synthetic */ Void b() {
            throw new IllegalStateException();
        }

        @Override // k5.p
        public T get() {
            p<T> pVar = this.a;
            p<T> pVar2 = (p<T>) c;
            if (pVar != pVar2) {
                synchronized (this) {
                    if (this.a != pVar2) {
                        T t = this.a.get();
                        this.b = t;
                        this.a = pVar2;
                        return t;
                    }
                }
            }
            return (T) h.a(this.b);
        }

        public String toString() {
            Object obj = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == c) {
                obj = "<supplier that returned " + this.b + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }

        public a(p<T> pVar) {
            this.a = (p) l.m(pVar);
        }
    }

    public static <T> p<T> a(p<T> pVar) {
        if ((pVar instanceof a) || (pVar instanceof MemoizingSupplier)) {
            return pVar;
        }
        return pVar instanceof Serializable ? new MemoizingSupplier(pVar) : new a(pVar);
    }
}
