package vi;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: PluginGeneratedSerialDescriptor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l1 {
    public static final int a(ti.f fVar, ti.f[] fVarArr) {
        wh.p.g(fVar, "<this>");
        wh.p.g(fVarArr, "typeParams");
        int iHashCode = (fVar.h().hashCode() * 31) + Arrays.hashCode(fVarArr);
        Iterable iterableA = ti.g.a(fVar);
        Iterator it = iterableA.iterator();
        int iHashCode2 = 1;
        int i = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i2 = i * 31;
            String strH = ((ti.f) it.next()).h();
            if (strH != null) {
                iHashCode3 = strH.hashCode();
            }
            i = i2 + iHashCode3;
        }
        Iterator it2 = iterableA.iterator();
        while (it2.hasNext()) {
            int i3 = iHashCode2 * 31;
            ti.h kind = ((ti.f) it2.next()).getKind();
            iHashCode2 = i3 + (kind != null ? kind.hashCode() : 0);
        }
        return (((iHashCode * 31) + i) * 31) + iHashCode2;
    }
}
