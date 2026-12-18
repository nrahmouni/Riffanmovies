package vi;

import java.util.Iterator;
import vi.n1;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class p1<Element, Array, Builder extends n1<Array>> extends u<Element, Array, Builder> {
    public final ti.f b;

    public abstract Array q();

    public abstract void s(ui.d dVar, Array array, int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(ri.b<Element> bVar) {
        super(bVar, null);
        wh.p.g(bVar, "primitiveSerializer");
        this.b = new o1(bVar.getDescriptor());
    }

    public final Iterator<Element> d(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead".toString());
    }

    public final Array deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return (Array) f(eVar, null);
    }

    public final ti.f getDescriptor() {
        return this.b;
    }

    public final void insert(Builder builder, int i, Element element) {
        wh.p.g(builder, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead".toString());
    }

    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public final int b(Builder builder) {
        wh.p.g(builder, "<this>");
        return builder.d();
    }

    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public final void c(Builder builder, int i) {
        wh.p.g(builder, "<this>");
        builder.b(i);
    }

    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public final Array l(Builder builder) {
        wh.p.g(builder, "<this>");
        return (Array) builder.a();
    }

    public final void serialize(ui.f fVar, Array array) {
        wh.p.g(fVar, "encoder");
        int iE = e(array);
        ti.f fVar2 = this.b;
        ui.d dVarA = fVar.A(fVar2, iE);
        s(dVarA, array, iE);
        dVarA.c(fVar2);
    }

    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public final Builder a() {
        return (Builder) k(q());
    }
}
