package kotlinx.serialization.json;

import ih.h;
import kotlin.LazyThreadSafetyMode;
import ri.f;
import wi.p;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@f(with = p.class)
public final class JsonNull extends c {
    public static final JsonNull c = new JsonNull();
    public static final String d = "null";
    public static final /* synthetic */ h<ri.b<Object>> e = kotlin.b.a(LazyThreadSafetyMode.PUBLICATION, new vh.a<ri.b<Object>>() { // from class: kotlinx.serialization.json.JsonNull$$cachedSerializer$delegate$1
        public final ri.b<Object> invoke() {
            return p.a;
        }
    });

    public JsonNull() {
        super(null);
    }

    public String e() {
        return d;
    }
}
