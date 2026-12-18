package kotlinx.serialization.internal;

import ih.h;
import java.lang.annotation.Annotation;
import java.util.List;
import jh.s;
import kotlin.LazyThreadSafetyMode;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import ri.b;
import ti.f;
import ti.i;
import ui.c;
import ui.e;
import vh.a;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ObjectSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ObjectSerializer<T> implements b<T> {
    public final T a;
    public List<? extends Annotation> b;
    public final h c;

    public ObjectSerializer(final String str, T t3) {
        p.g(str, "serialName");
        p.g(t3, "objectInstance");
        this.a = t3;
        this.b = s.h();
        this.c = kotlin.b.a(LazyThreadSafetyMode.PUBLICATION, new a<f>() { // from class: kotlinx.serialization.internal.ObjectSerializer$descriptor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final f invoke() {
                final ObjectSerializer<T> objectSerializer = this;
                return SerialDescriptorsKt.c(str, i.d.a, new f[0], new l<ti.a, ih.s>() { // from class: kotlinx.serialization.internal.ObjectSerializer$descriptor$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((ti.a) obj);
                        return ih.s.a;
                    }

                    public final void invoke(ti.a aVar) {
                        p.g(aVar, "$this$buildSerialDescriptor");
                        aVar.h(objectSerializer.b);
                    }
                });
            }
        });
    }

    public T deserialize(e eVar) {
        p.g(eVar, "decoder");
        f descriptor = getDescriptor();
        c cVarB = eVar.b(descriptor);
        int iP = cVarB.p(getDescriptor());
        if (iP == -1) {
            ih.s sVar = ih.s.a;
            cVarB.c(descriptor);
            return this.a;
        }
        throw new SerializationException("Unexpected index " + iP);
    }

    public f getDescriptor() {
        return (f) this.c.getValue();
    }

    public void serialize(ui.f fVar, T t3) {
        p.g(fVar, "encoder");
        p.g(t3, "value");
        fVar.b(getDescriptor()).c(getDescriptor());
    }
}
