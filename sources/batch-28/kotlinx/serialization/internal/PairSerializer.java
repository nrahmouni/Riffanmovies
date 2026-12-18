package kotlinx.serialization.internal;

import ih.i;
import ih.s;
import kotlin.Pair;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import ri.b;
import ti.a;
import ti.f;
import vh.l;
import vi.r0;
import wh.p;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class PairSerializer<K, V> extends r0<K, V, Pair<? extends K, ? extends V>> {
    public final f c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairSerializer(final b<K> bVar, final b<V> bVar2) {
        super(bVar, bVar2, null);
        p.g(bVar, "keySerializer");
        p.g(bVar2, "valueSerializer");
        this.c = SerialDescriptorsKt.b("kotlin.Pair", new f[0], new l<a, s>() { // from class: kotlinx.serialization.internal.PairSerializer$descriptor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((a) obj);
                return s.a;
            }

            public final void invoke(a aVar) {
                p.g(aVar, "$this$buildClassSerialDescriptor");
                a.b(aVar, "first", bVar.getDescriptor(), null, false, 12, null);
                a.b(aVar, "second", bVar2.getDescriptor(), null, false, 12, null);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public K a(Pair<? extends K, ? extends V> pair) {
        p.g(pair, "<this>");
        return (K) pair.getFirst();
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public V b(Pair<? extends K, ? extends V> pair) {
        p.g(pair, "<this>");
        return (V) pair.getSecond();
    }

    public f getDescriptor() {
        return this.c;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public Pair<K, V> c(K k2, V v2) {
        return i.a(k2, v2);
    }
}
