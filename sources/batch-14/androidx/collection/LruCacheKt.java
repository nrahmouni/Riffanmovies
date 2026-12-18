package androidx.collection;

import ih.s;
import vh.l;
import vh.p;
import vh.r;

/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class LruCacheKt {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$4, reason: invalid class name */
    /* JADX INFO: compiled from: LruCache.kt */
    public static final class AnonymousClass4<K, V> extends LruCache<K, V> {
        public final /* synthetic */ l $create;
        public final /* synthetic */ int $maxSize;
        public final /* synthetic */ r $onEntryRemoved;
        public final /* synthetic */ p $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(p pVar, l lVar, r rVar, int i, int i2) {
            super(i2);
            this.$sizeOf = pVar;
            this.$create = lVar;
            this.$onEntryRemoved = rVar;
            this.$maxSize = i;
        }

        public V create(K k) {
            wh.p.h(k, "key");
            return (V) this.$create.invoke(k);
        }

        public void entryRemoved(boolean z, K k, V v, V v2) {
            wh.p.h(k, "key");
            wh.p.h(v, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(z), k, v, v2);
        }

        public int sizeOf(K k, V v) {
            wh.p.h(k, "key");
            wh.p.h(v, "value");
            return ((Number) this.$sizeOf.invoke(k, v)).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i, p<? super K, ? super V, Integer> pVar, l<? super K, ? extends V> lVar, r<? super Boolean, ? super K, ? super V, ? super V, s> rVar) {
        wh.p.h(pVar, "sizeOf");
        wh.p.h(lVar, "create");
        wh.p.h(rVar, "onEntryRemoved");
        return new AnonymousClass4(pVar, lVar, rVar, i, i);
    }

    public static /* synthetic */ LruCache lruCache$default(int i, p pVar, l lVar, r rVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            pVar = new p() { // from class: androidx.collection.LruCacheKt.lruCache.1
                public final int invoke(Object obj2, Object obj3) {
                    wh.p.h(obj2, "<anonymous parameter 0>");
                    wh.p.h(obj3, "<anonymous parameter 1>");
                    return 1;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public /* bridge */ /* synthetic */ Object m1invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(invoke(obj2, obj3));
                }
            };
        }
        p pVar2 = pVar;
        if ((i2 & 4) != 0) {
            lVar = new l() { // from class: androidx.collection.LruCacheKt.lruCache.2
                public final Object invoke(Object obj2) {
                    wh.p.h(obj2, "it");
                    return null;
                }
            };
        }
        l lVar2 = lVar;
        if ((i2 & 8) != 0) {
            rVar = new r() { // from class: androidx.collection.LruCacheKt.lruCache.3
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke(((Boolean) obj2).booleanValue(), obj3, obj4, obj5);
                    return s.a;
                }

                public final void invoke(boolean z, Object obj2, Object obj3, Object obj4) {
                    wh.p.h(obj2, "<anonymous parameter 1>");
                    wh.p.h(obj3, "<anonymous parameter 2>");
                }
            };
        }
        r rVar2 = rVar;
        wh.p.h(pVar2, "sizeOf");
        wh.p.h(lVar2, "create");
        wh.p.h(rVar2, "onEntryRemoved");
        return new AnonymousClass4(pVar2, lVar2, rVar2, i, i);
    }
}
