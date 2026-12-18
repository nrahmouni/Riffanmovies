package xi;

import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: WriteMode.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class q0 {
    public static final ti.f a(ti.f fVar, yi.c cVar) {
        ti.f fVarA;
        wh.p.g(fVar, "<this>");
        wh.p.g(cVar, "module");
        if (!wh.p.b(fVar.getKind(), ti.h.a.a)) {
            return fVar.isInline() ? a(fVar.d(0), cVar) : fVar;
        }
        ti.f fVarB = ti.b.b(cVar, fVar);
        return (fVarB == null || (fVarA = a(fVarB, cVar)) == null) ? fVar : fVarA;
    }

    public static final WriteMode b(wi.a aVar, ti.f fVar) {
        wh.p.g(aVar, "<this>");
        wh.p.g(fVar, "desc");
        ti.h kind = fVar.getKind();
        if (kind instanceof ti.d) {
            return WriteMode.POLY_OBJ;
        }
        if (wh.p.b(kind, ti.i.b.a)) {
            return WriteMode.LIST;
        }
        if (!wh.p.b(kind, ti.i.c.a)) {
            return WriteMode.OBJ;
        }
        ti.f fVarA = a(fVar.d(0), aVar.a());
        ti.h kind2 = fVarA.getKind();
        if ((kind2 instanceof ti.e) || wh.p.b(kind2, ti.h.b.a)) {
            return WriteMode.MAP;
        }
        if (aVar.e().b()) {
            return WriteMode.LIST;
        }
        throw w.d(fVarA);
    }
}
