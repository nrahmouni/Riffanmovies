package kotlinx.serialization;

import di.c;
import ih.h;
import java.lang.annotation.Annotation;
import java.util.List;
import jh.s;
import kotlin.LazyThreadSafetyMode;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import ti.d;
import ti.f;
import vh.a;
import vh.l;
import vi.b;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class PolymorphicSerializer<T> extends b<T> {
    public final c<T> a;
    public List<? extends Annotation> b;
    public final h c;

    public PolymorphicSerializer(c<T> cVar) {
        p.g(cVar, "baseClass");
        this.a = cVar;
        this.b = s.h();
        this.c = kotlin.b.a(LazyThreadSafetyMode.PUBLICATION, new a<f>(this) { // from class: kotlinx.serialization.PolymorphicSerializer$descriptor$2
            public final /* synthetic */ PolymorphicSerializer<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            public final f invoke() {
                final PolymorphicSerializer<T> polymorphicSerializer = this.this$0;
                return ti.b.c(SerialDescriptorsKt.c("kotlinx.serialization.Polymorphic", d.a.a, new f[0], new l<ti.a, ih.s>() { // from class: kotlinx.serialization.PolymorphicSerializer$descriptor$2.1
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
                        ti.a.b(aVar, "type", si.a.H(v.a).getDescriptor(), null, false, 12, null);
                        ti.a.b(aVar, "value", SerialDescriptorsKt.d("kotlinx.serialization.Polymorphic<" + polymorphicSerializer.e().f() + '>', ti.h.a.a, new f[0], null, 8, null), null, false, 12, null);
                        aVar.h(polymorphicSerializer.b);
                    }
                }), this.this$0.e());
            }
        });
    }

    public c<T> e() {
        return this.a;
    }

    public f getDescriptor() {
        return (f) this.c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + e() + ')';
    }
}
