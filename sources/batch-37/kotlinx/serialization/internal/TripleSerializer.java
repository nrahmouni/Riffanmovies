package kotlinx.serialization.internal;

import ih.s;
import kotlin.Triple;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import ri.b;
import ti.a;
import ti.f;
import ui.c;
import ui.d;
import ui.e;
import vh.l;
import vi.b2;
import wh.p;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class TripleSerializer<A, B, C> implements b<Triple<? extends A, ? extends B, ? extends C>> {
    public final b<A> a;
    public final b<B> b;
    public final b<C> c;
    public final f d;

    public TripleSerializer(b<A> bVar, b<B> bVar2, b<C> bVar3) {
        p.g(bVar, "aSerializer");
        p.g(bVar2, "bSerializer");
        p.g(bVar3, "cSerializer");
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = SerialDescriptorsKt.b("kotlin.Triple", new f[0], new l<a, s>(this) { // from class: kotlinx.serialization.internal.TripleSerializer$descriptor$1
            public final /* synthetic */ TripleSerializer<A, B, C> this$0;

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
                p.g(aVar, "$this$buildClassSerialDescriptor");
                a.b(aVar, "first", this.this$0.a.getDescriptor(), null, false, 12, null);
                a.b(aVar, "second", this.this$0.b.getDescriptor(), null, false, 12, null);
                a.b(aVar, "third", this.this$0.c.getDescriptor(), null, false, 12, null);
            }
        });
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public Triple<A, B, C> deserialize(e eVar) {
        p.g(eVar, "decoder");
        c cVarB = eVar.b(getDescriptor());
        return cVarB.j() ? d(cVarB) : e(cVarB);
    }

    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, Triple<? extends A, ? extends B, ? extends C> triple) {
        p.g(fVar, "encoder");
        p.g(triple, "value");
        d dVarB = fVar.b(getDescriptor());
        dVarB.y(getDescriptor(), 0, this.a, triple.getFirst());
        dVarB.y(getDescriptor(), 1, this.b, triple.getSecond());
        dVarB.y(getDescriptor(), 2, this.c, triple.getThird());
        dVarB.c(getDescriptor());
    }

    public f getDescriptor() {
        return this.d;
    }

    public final Triple<A, B, C> d(c cVar) {
        Object objC = c.a.c(cVar, getDescriptor(), 0, this.a, null, 8, null);
        Object objC2 = c.a.c(cVar, getDescriptor(), 1, this.b, null, 8, null);
        Object objC3 = c.a.c(cVar, getDescriptor(), 2, this.c, null, 8, null);
        cVar.c(getDescriptor());
        return new Triple<>(objC, objC2, objC3);
    }

    public final Triple<A, B, C> e(c cVar) {
        Object objA = b2.a();
        Object objA2 = b2.a();
        Object objA3 = b2.a();
        while (true) {
            int iP = cVar.p(getDescriptor());
            if (iP != -1) {
                if (iP != 0) {
                    if (iP != 1) {
                        if (iP == 2) {
                            objA3 = c.a.c(cVar, getDescriptor(), 2, this.c, null, 8, null);
                        } else {
                            throw new SerializationException("Unexpected index " + iP);
                        }
                    } else {
                        objA2 = c.a.c(cVar, getDescriptor(), 1, this.b, null, 8, null);
                    }
                } else {
                    objA = c.a.c(cVar, getDescriptor(), 0, this.a, null, 8, null);
                }
            } else {
                cVar.c(getDescriptor());
                if (objA != b2.a()) {
                    if (objA2 != b2.a()) {
                        if (objA3 != b2.a()) {
                            return new Triple<>(objA, objA2, objA3);
                        }
                        throw new SerializationException("Element 'third' is missing");
                    }
                    throw new SerializationException("Element 'second' is missing");
                }
                throw new SerializationException("Element 'first' is missing");
            }
        }
    }
}
