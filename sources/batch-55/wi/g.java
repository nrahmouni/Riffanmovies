package wi;

/* JADX INFO: compiled from: JsonElementBuilders.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g {
    public static final kotlinx.serialization.json.b a(q qVar, String str, Boolean bool) {
        wh.p.g(qVar, "<this>");
        wh.p.g(str, "key");
        return qVar.b(str, h.a(bool));
    }

    public static final kotlinx.serialization.json.b b(q qVar, String str, Number number) {
        wh.p.g(qVar, "<this>");
        wh.p.g(str, "key");
        return qVar.b(str, h.b(number));
    }

    public static final kotlinx.serialization.json.b c(q qVar, String str, String str2) {
        wh.p.g(qVar, "<this>");
        wh.p.g(str, "key");
        return qVar.b(str, h.c(str2));
    }
}
