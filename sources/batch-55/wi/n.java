package wi;

import fi.i0;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import xi.w;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class n implements ri.b<m> {
    public static final n a = new n();
    public static final ti.f b = SerialDescriptorsKt.a("kotlinx.serialization.json.JsonLiteral", ti.e.i.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public m deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        kotlinx.serialization.json.b bVarV = i.d(eVar).v();
        if (bVarV instanceof m) {
            return (m) bVarV;
        }
        throw w.f(-1, "Unexpected JSON element, expected JsonLiteral, had " + wh.s.b(bVarV.getClass()), bVarV.toString());
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, m mVar) {
        wh.p.g(fVar, "encoder");
        wh.p.g(mVar, "value");
        i.c(fVar);
        if (mVar.f()) {
            fVar.q(mVar.e());
            return;
        }
        Long lN = h.n(mVar);
        if (lN != null) {
            fVar.w(lN.longValue());
            return;
        }
        ih.n nVarH = i0.h(mVar.e());
        if (nVarH != null) {
            fVar.s(si.a.w(ih.n.b).getDescriptor()).w(nVarH.f());
            return;
        }
        Double dH = h.h(mVar);
        if (dH != null) {
            fVar.u(dH.doubleValue());
            return;
        }
        Boolean boolE = h.e(mVar);
        if (boolE != null) {
            fVar.l(boolE.booleanValue());
        } else {
            fVar.q(mVar.e());
        }
    }

    public ti.f getDescriptor() {
        return b;
    }
}
