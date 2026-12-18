package xi;

import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: JsonStreams.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a0 {
    public static final <T> void a(wi.a aVar, h0 h0Var, ri.g<? super T> gVar, T t) {
        wh.p.g(aVar, "<this>");
        wh.p.g(h0Var, "writer");
        wh.p.g(gVar, "serializer");
        new l0(h0Var, aVar, WriteMode.OBJ, new wi.j[WriteMode.values().length]).j(gVar, t);
    }
}
