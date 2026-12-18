package kotlinx.serialization;

import di.c;
import ih.s;
import java.util.List;
import jh.l;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import ri.b;
import ti.a;
import ti.f;
import ti.h;
import ui.e;
import vi.j1;
import wh.p;

/* JADX INFO: compiled from: ContextualSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ContextualSerializer<T> implements b<T> {
    public final c<T> a;
    public final b<T> b;
    public final List<b<?>> c;
    public final f d;

    public ContextualSerializer(c<T> cVar, b<T> bVar, b<?>[] bVarArr) {
        p.g(cVar, "serializableClass");
        p.g(bVarArr, "typeArgumentsSerializers");
        this.a = cVar;
        this.b = bVar;
        this.c = l.d(bVarArr);
        this.d = ti.b.c(SerialDescriptorsKt.c("kotlinx.serialization.ContextualSerializer", h.a.a, new f[0], new vh.l<a, s>(this) { // from class: kotlinx.serialization.ContextualSerializer$descriptor$1
            public final /* synthetic */ ContextualSerializer<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((a) obj);
                return s.a;
            }

            public final void invoke(a aVar) {
                f descriptor;
                p.g(aVar, "$this$buildSerialDescriptor");
                b bVar2 = this.this$0.b;
                List annotations = (bVar2 == null || (descriptor = bVar2.getDescriptor()) == null) ? null : descriptor.getAnnotations();
                if (annotations == null) {
                    annotations = jh.s.h();
                }
                aVar.h(annotations);
            }
        }), cVar);
    }

    public final b<T> b(yi.c cVar) {
        b<T> bVarB = cVar.b(this.a, this.c);
        if (bVarB != null || (bVarB = this.b) != null) {
            return bVarB;
        }
        j1.d(this.a);
        throw new KotlinNothingValueException();
    }

    public T deserialize(e eVar) {
        p.g(eVar, "decoder");
        return (T) eVar.e(b(eVar.a()));
    }

    public f getDescriptor() {
        return this.d;
    }

    public void serialize(ui.f fVar, T t) {
        p.g(fVar, "encoder");
        p.g(t, "value");
        fVar.j(b(fVar.a()), t);
    }
}
