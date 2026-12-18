package kotlinx.serialization.internal;

import ih.s;
import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import ri.b;
import ti.a;
import ti.f;
import ti.i;
import vh.l;
import vi.r0;
import wh.p;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class MapEntrySerializer<K, V> extends r0<K, V, Map.Entry<? extends K, ? extends V>> {
    public final f c;

    /* JADX INFO: compiled from: Tuples.kt */
    public static final class a<K, V> implements Map.Entry<K, V>, xh.a {
        public final K a;
        public final V b;

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p.b(getKey(), aVar.getKey()) && p.b(getValue(), aVar.getValue());
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return ((getKey() == null ? 0 : getKey().hashCode()) * 31) + (getValue() != null ? getValue().hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "MapEntry(key=" + getKey() + ", value=" + getValue() + ')';
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        public a(K k2, V v2) {
            this.a = k2;
            this.b = v2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapEntrySerializer(final b<K> bVar, final b<V> bVar2) {
        super(bVar, bVar2, null);
        p.g(bVar, "keySerializer");
        p.g(bVar2, "valueSerializer");
        this.c = SerialDescriptorsKt.c("kotlin.collections.Map.Entry", i.c.a, new f[0], new l<ti.a, s>() { // from class: kotlinx.serialization.internal.MapEntrySerializer$descriptor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((a) obj);
                return s.a;
            }

            public final void invoke(a aVar) {
                p.g(aVar, "$this$buildSerialDescriptor");
                a.b(aVar, "key", bVar.getDescriptor(), null, false, 12, null);
                a.b(aVar, "value", bVar2.getDescriptor(), null, false, 12, null);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public K a(Map.Entry<? extends K, ? extends V> entry) {
        p.g(entry, "<this>");
        return entry.getKey();
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public V b(Map.Entry<? extends K, ? extends V> entry) {
        p.g(entry, "<this>");
        return entry.getValue();
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public Map.Entry<K, V> c(K k2, V v2) {
        return new a(k2, v2);
    }

    public f getDescriptor() {
        return this.c;
    }
}
