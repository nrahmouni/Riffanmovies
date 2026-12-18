package ti;

import io.bidmachine.ads.networks.gam_dynamic.GAMConfig;
import vi.t1;
import wh.p;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class b {
    public static final di.c<?> a(f fVar) {
        p.g(fVar, "<this>");
        if (fVar instanceof c) {
            return ((c) fVar).b;
        }
        if (fVar instanceof t1) {
            return a(((t1) fVar).j());
        }
        return null;
    }

    public static final f b(yi.c cVar, f fVar) {
        ri.b bVarC;
        p.g(cVar, "<this>");
        p.g(fVar, "descriptor");
        di.c<?> cVarA = a(fVar);
        if (cVarA == null || (bVarC = yi.c.c(cVar, cVarA, null, 2, null)) == null) {
            return null;
        }
        return bVarC.getDescriptor();
    }

    public static final f c(f fVar, di.c<?> cVar) {
        p.g(fVar, "<this>");
        p.g(cVar, GAMConfig.KEY_CONTEXT);
        return new c(fVar, cVar);
    }
}
