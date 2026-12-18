package androidx.core.util;

import android.util.LruCache;
import ih.s;
import vh.l;
import vh.p;
import vh.r;

/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class LruCacheKt {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$4, reason: invalid class name */
    /* JADX INFO: compiled from: LruCache.kt */
    public static final class AnonymousClass4<K, V> extends LruCache<K, V> {
        public final /* synthetic */ l<K, V> $create;
        public final /* synthetic */ r<Boolean, K, V, V, s> $onEntryRemoved;
        public final /* synthetic */ p<K, V, Integer> $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(int i, p<? super K, ? super V, Integer> pVar, l<? super K, ? extends V> lVar, r<? super Boolean, ? super K, ? super V, ? super V, s> rVar) {
            super(i);
            this.$sizeOf = pVar;
            this.$create = lVar;
            this.$onEntryRemoved = rVar;
        }

        @Override // android.util.LruCache
        public V create(K k) {
            wh.p.g(k, "key");
            return (V) this.$create.invoke(k);
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean z, K k, V v, V v2) {
            wh.p.g(k, "key");
            wh.p.g(v, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(z), k, v, v2);
        }

        @Override // android.util.LruCache
        public int sizeOf(K k, V v) {
            wh.p.g(k, "key");
            wh.p.g(v, "value");
            return ((Number) this.$sizeOf.invoke(k, v)).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i, p<? super K, ? super V, Integer> pVar, l<? super K, ? extends V> lVar, r<? super Boolean, ? super K, ? super V, ? super V, s> rVar) {
        wh.p.g(pVar, "sizeOf");
        wh.p.g(lVar, "create");
        wh.p.g(rVar, "onEntryRemoved");
        return new AnonymousClass4(i, pVar, lVar, rVar);
    }

    public static /* synthetic */ LruCache lruCache$default(int i, p pVar, l lVar, r rVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            pVar = new p() { // from class: androidx.core.util.LruCacheKt.lruCache.1
                /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                public final Integer m4invoke(Object obj2, Object obj3) {
                    wh.p.g(obj2, "<anonymous parameter 0>");
                    wh.p.g(obj3, "<anonymous parameter 1>");
                    return 1;
                }
            };
        }
        if ((i2 & 4) != 0) {
            lVar = new l() { // from class: androidx.core.util.LruCacheKt.lruCache.2
                public final Object invoke(Object obj2) {
                    wh.p.g(obj2, "it");
                    return null;
                }
            };
        }
        if ((i2 & 8) != 0) {
            rVar = new r() { // from class: androidx.core.util.LruCacheKt.lruCache.3
                public final void invoke(boolean z, Object obj2, Object obj3, Object obj4) {
                    wh.p.g(obj2, "<anonymous parameter 1>");
                    wh.p.g(obj3, "<anonymous parameter 2>");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke(((Boolean) obj2).booleanValue(), obj3, obj4, obj5);
                    return s.a;
                }
            };
        }
        wh.p.g(pVar, "sizeOf");
        wh.p.g(lVar, "create");
        wh.p.g(rVar, "onEntryRemoved");
        return new AnonymousClass4(i, pVar, lVar, rVar);
    }
}
