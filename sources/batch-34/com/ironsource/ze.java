package com.ironsource;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ze {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements zh.d<Object, T> {
        private WeakReference<T> a;

        public a(T t) {
            this.a = new WeakReference<>(t);
        }

        public final WeakReference<T> a() {
            return this.a;
        }

        public final void a(WeakReference<T> weakReference) {
            wh.p.g(weakReference, "<set-?>");
            this.a = weakReference;
        }

        public T getValue(Object obj, di.k<?> kVar) {
            wh.p.g(obj, "thisRef");
            wh.p.g(kVar, "property");
            return this.a.get();
        }

        public void setValue(Object obj, di.k<?> kVar, T t) {
            wh.p.g(obj, "thisRef");
            wh.p.g(kVar, "property");
            this.a = new WeakReference<>(t);
        }
    }

    public static final <T> zh.d<Object, T> a(T t) {
        return new a(t);
    }

    public static /* synthetic */ zh.d a(Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return a(obj);
    }
}
