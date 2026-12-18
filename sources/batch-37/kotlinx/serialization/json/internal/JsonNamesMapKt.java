package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jh.b0;
import kotlin.collections.a;
import kotlinx.serialization.SerializationException;
import ti.f;
import wh.p;
import wi.o;
import xi.t;
import xi.u;

/* JADX INFO: compiled from: JsonNamesMap.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class JsonNamesMapKt {
    public static final u.a<Map<String, Integer>> a = new u.a<>();

    public static final Map<String, Integer> a(f fVar) {
        String[] strArrNames;
        p.g(fVar, "<this>");
        int iE = fVar.e();
        Map<String, Integer> mapA = null;
        for (int i = 0; i < iE; i++) {
            List listG = fVar.g(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof o) {
                    arrayList.add(obj);
                }
            }
            o oVar = (o) b0.t0(arrayList);
            if (oVar != null && (strArrNames = oVar.names()) != null) {
                for (String str : strArrNames) {
                    if (mapA == null) {
                        mapA = t.a(fVar.e());
                    }
                    p.d(mapA);
                    b(mapA, fVar, str, i);
                }
            }
        }
        return mapA == null ? a.h() : mapA;
    }

    public static final u.a<Map<String, Integer>> c() {
        return a;
    }

    public static final int d(f fVar, wi.a aVar, String str) {
        p.g(fVar, "<this>");
        p.g(aVar, "json");
        p.g(str, "name");
        int iC = fVar.c(str);
        if (iC != -3 || !aVar.e().j()) {
            return iC;
        }
        Integer num = (Integer) ((Map) wi.t.a(aVar).b(fVar, a, new JsonNamesMapKt$getJsonNameIndex$alternativeNamesMap$1(fVar))).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int e(f fVar, wi.a aVar, String str, String str2) {
        p.g(fVar, "<this>");
        p.g(aVar, "json");
        p.g(str, "name");
        p.g(str2, "suffix");
        int iD = d(fVar, aVar, str);
        if (iD != -3) {
            return iD;
        }
        throw new SerializationException(fVar.h() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static /* synthetic */ int f(f fVar, wi.a aVar, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return e(fVar, aVar, str, str2);
    }

    public static final void b(Map<String, Integer> map, f fVar, String str, int i) {
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for property " + fVar.f(i) + " is already one of the names for property " + fVar.f(((Number) a.i(map, str)).intValue()) + " in " + fVar);
    }
}
