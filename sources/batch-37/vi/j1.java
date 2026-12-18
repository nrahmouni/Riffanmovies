package vi;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Platform.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j1 {
    public static final ti.f[] a = new ti.f[0];

    public static final ti.f[] b(List<? extends ti.f> list) {
        if (list == null || list.isEmpty()) {
            list = null;
        }
        if (list != null) {
            Object[] array = list.toArray(new ti.f[0]);
            wh.p.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            ti.f[] fVarArr = (ti.f[]) array;
            if (fVarArr != null) {
                return fVarArr;
            }
        }
        return a;
    }

    public static final Set<String> a(ti.f fVar) {
        wh.p.g(fVar, "<this>");
        if (fVar instanceof n) {
            return ((n) fVar).a();
        }
        HashSet hashSet = new HashSet(fVar.e());
        int iE = fVar.e();
        for (int i = 0; i < iE; i++) {
            hashSet.add(fVar.f(i));
        }
        return hashSet;
    }

    public static final di.c<Object> c(di.n nVar) {
        wh.p.g(nVar, "<this>");
        di.e eVarD = nVar.d();
        if (eVarD instanceof di.c) {
            return (di.c) eVarD;
        }
        throw new IllegalStateException(("Only KClass supported as classifier, got " + eVarD).toString());
    }

    public static final Void d(di.c<?> cVar) {
        wh.p.g(cVar, "<this>");
        throw new SerializationException("Serializer for class '" + cVar.f() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }
}
