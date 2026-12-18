package vi;

import java.util.ArrayList;
import kotlinx.serialization.MissingFieldException;

/* JADX INFO: compiled from: PluginExceptions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k1 {
    public static final void a(int i, int i2, ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(fVar.f(i4));
            }
            i3 >>>= 1;
        }
        throw new MissingFieldException(arrayList, fVar.h());
    }
}
