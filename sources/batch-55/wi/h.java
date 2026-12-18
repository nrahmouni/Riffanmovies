package wi;

import fi.w;
import fi.x;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import xi.o0;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h {
    public static final kotlinx.serialization.json.c a(Boolean bool) {
        return bool == null ? JsonNull.c : new m(bool, false);
    }

    public static final kotlinx.serialization.json.c b(Number number) {
        return number == null ? JsonNull.c : new m(number, false);
    }

    public static final kotlinx.serialization.json.c c(String str) {
        return str == null ? JsonNull.c : new m(str, true);
    }

    public static final Void d(kotlinx.serialization.json.b bVar, String str) {
        throw new IllegalArgumentException("Element " + wh.s.b(bVar.getClass()) + " is not a " + str);
    }

    public static final Boolean e(kotlinx.serialization.json.c cVar) {
        wh.p.g(cVar, "<this>");
        return o0.d(cVar.e());
    }

    public static final String f(kotlinx.serialization.json.c cVar) {
        wh.p.g(cVar, "<this>");
        if (cVar instanceof JsonNull) {
            return null;
        }
        return cVar.e();
    }

    public static final double g(kotlinx.serialization.json.c cVar) {
        wh.p.g(cVar, "<this>");
        return Double.parseDouble(cVar.e());
    }

    public static final Double h(kotlinx.serialization.json.c cVar) {
        wh.p.g(cVar, "<this>");
        return w.n(cVar.e());
    }

    public static final float i(kotlinx.serialization.json.c cVar) {
        wh.p.g(cVar, "<this>");
        return Float.parseFloat(cVar.e());
    }

    public static final int j(kotlinx.serialization.json.c cVar) {
        wh.p.g(cVar, "<this>");
        return Integer.parseInt(cVar.e());
    }

    public static final JsonObject k(kotlinx.serialization.json.b bVar) {
        wh.p.g(bVar, "<this>");
        JsonObject jsonObject = bVar instanceof JsonObject ? (JsonObject) bVar : null;
        if (jsonObject != null) {
            return jsonObject;
        }
        d(bVar, "JsonObject");
        throw new KotlinNothingValueException();
    }

    public static final kotlinx.serialization.json.c l(kotlinx.serialization.json.b bVar) {
        wh.p.g(bVar, "<this>");
        kotlinx.serialization.json.c cVar = bVar instanceof kotlinx.serialization.json.c ? (kotlinx.serialization.json.c) bVar : null;
        if (cVar != null) {
            return cVar;
        }
        d(bVar, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    public static final long m(kotlinx.serialization.json.c cVar) {
        wh.p.g(cVar, "<this>");
        return Long.parseLong(cVar.e());
    }

    public static final Long n(kotlinx.serialization.json.c cVar) {
        wh.p.g(cVar, "<this>");
        return x.s(cVar.e());
    }
}
