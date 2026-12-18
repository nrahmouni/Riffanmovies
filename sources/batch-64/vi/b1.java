package vi;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b1<Key, Value, Collection, Builder extends Map<Key, Value>> extends a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {
    public final ri.b<Key> a;
    public final ri.b<Value> b;

    public b1(ri.b<Key> bVar, ri.b<Value> bVar2) {
        super(null);
        this.a = bVar;
        this.b = bVar2;
    }

    public /* synthetic */ b1(ri.b bVar, ri.b bVar2, wh.i iVar) {
        this(bVar, bVar2);
    }

    public abstract ti.f getDescriptor();

    public final ri.b<Key> m() {
        return this.a;
    }

    public final ri.b<Value> n() {
        return this.b;
    }

    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public final void g(ui.c cVar, Builder builder, int i, int i2) {
        wh.p.g(cVar, "decoder");
        wh.p.g(builder, "builder");
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
        ci.e eVarJ = ci.i.j(ci.i.k(0, i2 * 2), 2);
        int iE = eVarJ.e();
        int iF = eVarJ.f();
        int iG = eVarJ.g();
        if ((iG <= 0 || iE > iF) && (iG >= 0 || iF > iE)) {
            return;
        }
        while (true) {
            h(cVar, i + iE, builder, false);
            if (iE == iF) {
                return;
            } else {
                iE += iG;
            }
        }
    }

    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public final void h(ui.c cVar, int i, Builder builder, boolean z) {
        int iP;
        wh.p.g(cVar, "decoder");
        wh.p.g(builder, "builder");
        Object objC = ui.c.a.c(cVar, getDescriptor(), i, this.a, null, 8, null);
        if (z) {
            iP = cVar.p(getDescriptor());
            if (!(iP == i + 1)) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i + ", returned index for value: " + iP).toString());
            }
        } else {
            iP = i + 1;
        }
        int i2 = iP;
        builder.put(objC, (!builder.containsKey(objC) || (this.b.getDescriptor().getKind() instanceof ti.e)) ? ui.c.a.c(cVar, getDescriptor(), i2, this.b, null, 8, null) : cVar.A(getDescriptor(), i2, this.b, kotlin.collections.a.i(builder, objC)));
    }

    public void serialize(ui.f fVar, Collection collection) {
        wh.p.g(fVar, "encoder");
        int iE = e(collection);
        ti.f descriptor = getDescriptor();
        ui.d dVarA = fVar.A(descriptor, iE);
        Iterator itD = d(collection);
        int i = 0;
        while (itD.hasNext()) {
            Map.Entry entry = (Map.Entry) itD.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            dVarA.y(getDescriptor(), i, m(), key);
            dVarA.y(getDescriptor(), i2, n(), value);
            i = i2 + 1;
        }
        dVarA.c(descriptor);
    }
}
