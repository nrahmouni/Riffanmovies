package com.unity3d.services.core.extensions;

import hi.h;
import hi.i0;
import hi.j0;
import hi.m0;
import ih.s;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import qi.a;
import qi.b;
import vh.l;
import wh.n;
import wh.p;

/* JADX INFO: compiled from: CoroutineExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CoroutineExtensionsKt {
    private static final LinkedHashMap<Object, m0<?>> deferreds = new LinkedHashMap<Object, m0<?>>() { // from class: com.unity3d.services.core.extensions.CoroutineExtensionsKt$deferreds$1
        public /* bridge */ boolean containsValue(m0<?> m0Var) {
            return super.containsValue((Object) m0Var);
        }

        public /* bridge */ boolean remove(Object obj, m0<?> m0Var) {
            return super.remove(obj, (Object) m0Var);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof m0) {
                return containsValue((m0<?>) obj);
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (obj != null && (obj2 instanceof m0)) {
                return remove(obj, (m0<?>) obj2);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Object, m0<?>> entry) {
            p.g(entry, "eldest");
            return size() > 100;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Object, m0<?>>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, m0<?>>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<m0<?>> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Object> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<m0<?>> values() {
            return getValues();
        }
    };
    private static final a mutex = b.b(false, 1, null);

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2, reason: invalid class name */
    /* JADX INFO: compiled from: CoroutineExtensions.kt */
    @d(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2", f = "CoroutineExtensions.kt", l = {53, 45}, m = "invokeSuspend")
    public static final class AnonymousClass2<T> extends SuspendLambda implements vh.p<i0, c<? super T>, Object> {
        public final /* synthetic */ l<c<? super T>, Object> $action;
        public final /* synthetic */ Object $key;
        private /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Object obj, l<? super c<? super T>, ? extends Object> lVar, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$key = obj;
            this.$action = lVar;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$key, this.$action, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(i0 i0Var, c<? super T> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            i0 i0Var = (i0) this.L$0;
            a mutex = CoroutineExtensionsKt.getMutex();
            Object obj2 = this.$key;
            l<c<? super T>, Object> lVar = this.$action;
            n.c(0);
            mutex.a(null, this);
            n.c(1);
            try {
                LinkedHashMap<Object, m0<?>> deferreds = CoroutineExtensionsKt.getDeferreds();
                m0<?> m0VarB = deferreds.get(obj2);
                if (m0VarB == null) {
                    m0VarB = h.b(i0Var, null, null, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(lVar, null), 3, null);
                    deferreds.put(obj2, m0VarB);
                }
                m0<?> m0Var = m0VarB;
                mutex.b(null);
                n.c(0);
                Object objQ = m0Var.q(this);
                n.c(1);
                return objQ;
            } catch (Throwable th) {
                mutex.b(null);
                throw th;
            }
        }

        public final Object invokeSuspend(Object obj) {
            i0 i0Var;
            a mutex;
            l<c<? super T>, Object> lVar;
            Object obj2;
            Object objF = nh.a.f();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            kotlin.c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        lVar = (l) this.L$3;
                        obj2 = this.L$2;
                        mutex = (a) this.L$1;
                        i0Var = (i0) this.L$0;
                        kotlin.c.b(obj);
                    }
                    return obj;
                }
                kotlin.c.b(obj);
                i0Var = (i0) this.L$0;
                mutex = CoroutineExtensionsKt.getMutex();
                Object obj3 = this.$key;
                lVar = this.$action;
                this.L$0 = i0Var;
                this.L$1 = mutex;
                this.L$2 = obj3;
                this.L$3 = lVar;
                this.label = 1;
                if (mutex.a(null, this) == objF) {
                    return objF;
                }
                obj2 = obj3;
                LinkedHashMap<Object, m0<?>> deferreds = CoroutineExtensionsKt.getDeferreds();
                m0<?> m0VarB = deferreds.get(obj2);
                if (m0VarB == null) {
                    m0VarB = h.b(i0Var, null, null, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(lVar, null), 3, null);
                    deferreds.put(obj2, m0VarB);
                }
                m0<?> m0Var = m0VarB;
                mutex.b(null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                obj = m0Var.q(this);
                if (obj == objF) {
                    return objF;
                }
                return obj;
            } catch (Throwable th) {
                mutex.b(null);
                throw th;
            }
        }
    }

    public static final LinkedHashMap<Object, m0<?>> getDeferreds() {
        return deferreds;
    }

    public static final a getMutex() {
        return mutex;
    }

    public static final <T> Object memoize(Object obj, l<? super c<? super T>, ? extends Object> lVar, c<? super T> cVar) {
        return j0.e(new AnonymousClass2(obj, lVar, null), cVar);
    }

    private static final <T> Object memoize$$forInline(Object obj, l<? super c<? super T>, ? extends Object> lVar, c<? super T> cVar) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(obj, lVar, null);
        n.c(0);
        Object objE = j0.e(anonymousClass2, cVar);
        n.c(1);
        return objE;
    }

    public static final <R> Object runReturnSuspendCatching(vh.a<? extends R> aVar) {
        Object obj;
        p.g(aVar, "block");
        try {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(aVar.invoke());
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            Result.a aVar3 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        if (Result.isSuccess-impl(obj)) {
            return Result.constructor-impl(obj);
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        return th2 != null ? Result.constructor-impl(kotlin.c.a(th2)) : obj;
    }

    public static final <R> Object runSuspendCatching(vh.a<? extends R> aVar) {
        p.g(aVar, "block");
        try {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(aVar.invoke());
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            Result.a aVar3 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }
}
