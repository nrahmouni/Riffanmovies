package xi;

import java.lang.annotation.Annotation;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Polymorphic.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class i0 {
    public static final void f(ri.g<?> gVar, ri.g<Object> gVar2, String str) {
    }

    public static final void b(ti.h hVar) {
        wh.p.g(hVar, "kind");
        if (hVar instanceof ti.h.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        }
        if (hVar instanceof ti.e) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        }
        if (hVar instanceof ti.d) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself".toString());
        }
    }

    public static final String c(ti.f fVar, wi.a aVar) {
        wh.p.g(fVar, "<this>");
        wh.p.g(aVar, "json");
        for (Annotation annotation : fVar.getAnnotations()) {
            if (annotation instanceof wi.d) {
                return ((wi.d) annotation).discriminator();
            }
        }
        return aVar.e().c();
    }

    public static final <T> T d(wi.f fVar, ri.a<T> aVar) {
        kotlinx.serialization.json.c cVarL;
        wh.p.g(fVar, "<this>");
        wh.p.g(aVar, "deserializer");
        if (!(aVar instanceof vi.b) || fVar.d().e().k()) {
            return (T) aVar.deserialize(fVar);
        }
        String strC = c(aVar.getDescriptor(), fVar.d());
        kotlinx.serialization.json.b bVarV = fVar.v();
        ti.f descriptor = aVar.getDescriptor();
        if (bVarV instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) bVarV;
            kotlinx.serialization.json.b bVar = (kotlinx.serialization.json.b) jsonObject.get(strC);
            String strE = (bVar == null || (cVarL = wi.h.l(bVar)) == null) ? null : cVarL.e();
            ri.a aVarC = ((vi.b) aVar).c(fVar, strE);
            if (aVarC != null) {
                return (T) p0.b(fVar.d(), strC, jsonObject, aVarC);
            }
            e(strE, jsonObject);
            throw new KotlinNothingValueException();
        }
        throw w.e(-1, "Expected " + wh.s.b(JsonObject.class) + " as the serialized body of " + descriptor.h() + ", but had " + wh.s.b(bVarV.getClass()));
    }

    public static final Void e(String str, JsonObject jsonObject) {
        String str2;
        wh.p.g(jsonObject, "jsonTree");
        if (str == null) {
            str2 = "missing class discriminator ('null')";
        } else {
            str2 = "class discriminator '" + str + '\'';
        }
        throw w.f(-1, "Polymorphic serializer was not found for " + str2, jsonObject.toString());
    }
}
