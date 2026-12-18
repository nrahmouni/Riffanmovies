package vi;

import java.util.Iterator;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class u<Element, Collection, Builder> extends a<Element, Collection, Builder> {
    public final ri.b<Element> a;

    public u(ri.b<Element> bVar) {
        super(null);
        this.a = bVar;
    }

    public /* synthetic */ u(ri.b bVar, wh.i iVar) {
        this(bVar);
    }

    public abstract ti.f getDescriptor();

    public abstract void insert(Builder builder, int i, Element element);

    @Override // vi.a
    public final void g(ui.c cVar, Builder builder, int i, int i2) {
        wh.p.g(cVar, "decoder");
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
        for (int i3 = 0; i3 < i2; i3++) {
            h(cVar, i + i3, builder, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vi.a
    public void h(ui.c cVar, int i, Builder builder, boolean z) {
        wh.p.g(cVar, "decoder");
        insert(builder, i, ui.c.a.c(cVar, getDescriptor(), i, this.a, null, 8, null));
    }

    public void serialize(ui.f fVar, Collection collection) {
        wh.p.g(fVar, "encoder");
        int iE = e(collection);
        ti.f descriptor = getDescriptor();
        ui.d dVarA = fVar.A(descriptor, iE);
        Iterator<Element> itD = d(collection);
        for (int i = 0; i < iE; i++) {
            dVarA.y(getDescriptor(), i, this.a, itD.next());
        }
        dVarA.c(descriptor);
    }
}
