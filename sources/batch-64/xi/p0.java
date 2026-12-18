package xi;

import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.JsonTreeDecoder;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class p0 {
    public static final <T> T a(wi.a aVar, kotlinx.serialization.json.b bVar, ri.a<T> aVar2) {
        c yVar;
        wh.p.g(aVar, "<this>");
        wh.p.g(bVar, "element");
        wh.p.g(aVar2, "deserializer");
        if (bVar instanceof JsonObject) {
            yVar = new JsonTreeDecoder(aVar, (JsonObject) bVar, null, null, 12, null);
        } else if (bVar instanceof kotlinx.serialization.json.a) {
            yVar = new d0(aVar, (kotlinx.serialization.json.a) bVar);
        } else {
            if (!(bVar instanceof wi.m ? true : wh.p.b(bVar, JsonNull.c))) {
                throw new NoWhenBranchMatchedException();
            }
            yVar = new y(aVar, (kotlinx.serialization.json.c) bVar);
        }
        return (T) yVar.e(aVar2);
    }

    public static final <T> T b(wi.a aVar, String str, JsonObject jsonObject, ri.a<T> aVar2) {
        wh.p.g(aVar, "<this>");
        wh.p.g(str, "discriminator");
        wh.p.g(jsonObject, "element");
        wh.p.g(aVar2, "deserializer");
        return (T) new JsonTreeDecoder(aVar, jsonObject, str, aVar2.getDescriptor()).e(aVar2);
    }
}
