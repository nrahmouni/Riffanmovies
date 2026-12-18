package wi;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: JsonElementBuilders.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class q {
    public final Map<String, kotlinx.serialization.json.b> a = new LinkedHashMap();

    public final JsonObject a() {
        return new JsonObject(this.a);
    }

    public final kotlinx.serialization.json.b b(String str, kotlinx.serialization.json.b bVar) {
        wh.p.g(str, "key");
        wh.p.g(bVar, "element");
        return this.a.put(str, bVar);
    }
}
