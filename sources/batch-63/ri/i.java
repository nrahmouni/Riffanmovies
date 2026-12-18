package ri;

import di.n;
import di.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jh.t;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlinx.serialization.SerializersCacheKt;
import vi.i0;
import vi.i1;
import vi.j1;
import vi.k0;
import vi.r1;
import vi.t0;
import vi.v0;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class i {
    public static final b<? extends Object> b(di.c<Object> cVar, List<? extends b<Object>> list) {
        Object[] array = list.toArray(new b[0]);
        p.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        b[] bVarArr = (b[]) array;
        return i1.c(cVar, (b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    public static final b<? extends Object> a(di.c<Object> cVar, List<? extends n> list, List<? extends b<Object>> list2) {
        if (p.b(cVar, s.b(Collection.class)) ? true : p.b(cVar, s.b(List.class)) ? true : p.b(cVar, s.b(List.class)) ? true : p.b(cVar, s.b(ArrayList.class))) {
            return new vi.f(list2.get(0));
        }
        if (p.b(cVar, s.b(HashSet.class))) {
            return new k0(list2.get(0));
        }
        if (p.b(cVar, s.b(Set.class)) ? true : p.b(cVar, s.b(Set.class)) ? true : p.b(cVar, s.b(LinkedHashSet.class))) {
            return new v0(list2.get(0));
        }
        if (p.b(cVar, s.b(HashMap.class))) {
            return new i0(list2.get(0), list2.get(1));
        }
        if (p.b(cVar, s.b(Map.class)) ? true : p.b(cVar, s.b(Map.class)) ? true : p.b(cVar, s.b(LinkedHashMap.class))) {
            return new t0(list2.get(0), list2.get(1));
        }
        if (p.b(cVar, s.b(Map.Entry.class))) {
            return si.a.j(list2.get(0), list2.get(1));
        }
        if (p.b(cVar, s.b(Pair.class))) {
            return si.a.l(list2.get(0), list2.get(1));
        }
        if (p.b(cVar, s.b(Triple.class))) {
            return si.a.n(list2.get(0), list2.get(1), list2.get(2));
        }
        if (!i1.l(cVar)) {
            return null;
        }
        di.e eVarD = list.get(0).d();
        p.e(eVarD, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return si.a.a((di.c) eVarD, list2.get(0));
    }

    public static final <T> b<T> c(b<T> bVar, boolean z) {
        if (z) {
            return si.a.s(bVar);
        }
        p.e(bVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return bVar;
    }

    public static final b<? extends Object> d(di.c<Object> cVar, List<? extends n> list, List<? extends b<Object>> list2) {
        p.g(cVar, "<this>");
        p.g(list, "types");
        p.g(list2, "serializers");
        b<? extends Object> bVarA = a(cVar, list, list2);
        return bVarA == null ? b(cVar, list2) : bVarA;
    }

    public static final b<Object> e(yi.c cVar, n nVar) {
        p.g(cVar, "<this>");
        p.g(nVar, "type");
        b<Object> bVarF = f(cVar, nVar, true);
        if (bVarF != null) {
            return bVarF;
        }
        i1.m(j1.c(nVar));
        throw new KotlinNothingValueException();
    }

    public static final <T> b<T> g(di.c<T> cVar) {
        p.g(cVar, "<this>");
        b<T> bVarB = i1.b(cVar);
        return bVarB == null ? r1.b(cVar) : bVarB;
    }

    public static final b<Object> h(yi.c cVar, n nVar) {
        p.g(cVar, "<this>");
        p.g(nVar, "type");
        return f(cVar, nVar, false);
    }

    public static final List<b<Object>> i(yi.c cVar, List<? extends n> list, boolean z) {
        ArrayList arrayList;
        p.g(cVar, "<this>");
        p.g(list, "typeArguments");
        if (z) {
            arrayList = new ArrayList(t.r(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(h.b(cVar, (n) it.next()));
            }
        } else {
            arrayList = new ArrayList(t.r(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                b<Object> bVarD = h.d(cVar, (n) it2.next());
                if (bVarD == null) {
                    return null;
                }
                arrayList.add(bVarD);
            }
        }
        return arrayList;
    }

    public static final b<Object> f(yi.c cVar, n nVar, boolean z) {
        b<Object> bVarA;
        b<? extends Object> bVarB;
        di.c cVarC = j1.c(nVar);
        boolean zC = nVar.c();
        List arguments = nVar.getArguments();
        ArrayList arrayList = new ArrayList(t.r(arguments, 10));
        Iterator it = arguments.iterator();
        while (it.hasNext()) {
            n type = ((o) it.next()).getType();
            if (type != null) {
                arrayList.add(type);
            } else {
                throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + nVar).toString());
            }
        }
        if (arrayList.isEmpty()) {
            bVarA = SerializersCacheKt.a(cVarC, zC);
        } else {
            Object objB = SerializersCacheKt.b(cVarC, arrayList, zC);
            if (z) {
                if (Result.m17isFailureimpl(objB)) {
                    objB = null;
                }
                bVarA = (b) objB;
            } else {
                if (Result.m15exceptionOrNullimpl(objB) != null) {
                    return null;
                }
                bVarA = (b) objB;
            }
        }
        if (bVarA != null) {
            return bVarA;
        }
        if (arrayList.isEmpty()) {
            bVarB = yi.c.c(cVar, cVarC, null, 2, null);
        } else {
            List<b<Object>> listE = h.e(cVar, arrayList, z);
            if (listE == null) {
                return null;
            }
            b<? extends Object> bVarA2 = h.a(cVarC, arrayList, listE);
            if (bVarA2 == null) {
                bVarB = cVar.b(cVarC, listE);
            } else {
                bVarB = bVarA2;
            }
        }
        if (bVarB == null) {
            return null;
        }
        return c(bVarB, zC);
    }
}
