package vi;

import java.util.Iterator;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a<Element, Collection, Builder> implements ri.b<Collection> {
    public a() {
    }

    public /* synthetic */ a(wh.i iVar) {
        this();
    }

    public abstract Builder a();

    public abstract int b(Builder builder);

    public abstract void c(Builder builder, int i);

    public abstract Iterator<Element> d(Collection collection);

    public abstract int e(Collection collection);

    public abstract void g(ui.c cVar, Builder builder, int i, int i2);

    public abstract void h(ui.c cVar, int i, Builder builder, boolean z);

    public abstract Builder k(Collection collection);

    public abstract Collection l(Builder builder);

    public static /* synthetic */ void i(a aVar, ui.c cVar, int i, Object obj, boolean z, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        aVar.h(cVar, i, obj, z);
    }

    public Collection deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return f(eVar, null);
    }

    public final Collection f(ui.e eVar, Collection collection) {
        Builder builderA;
        wh.p.g(eVar, "decoder");
        if (collection == null || (builderA = k(collection)) == null) {
            builderA = a();
        }
        int iB = b(builderA);
        ui.c cVarB = eVar.b(getDescriptor());
        if (!cVarB.j()) {
            while (true) {
                int iP = cVarB.p(getDescriptor());
                if (iP == -1) {
                    break;
                }
                i(this, cVarB, iB + iP, builderA, false, 8, null);
            }
        } else {
            g(cVarB, builderA, iB, j(cVarB, builderA));
        }
        cVarB.c(getDescriptor());
        return l(builderA);
    }

    public final int j(ui.c cVar, Builder builder) {
        int iD = cVar.D(getDescriptor());
        c(builder, iD);
        return iD;
    }
}
