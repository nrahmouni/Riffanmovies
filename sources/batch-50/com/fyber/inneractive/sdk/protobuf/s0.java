package com.fyber.inneractive.sdk.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class s0 extends u0 {
    public static final Class c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) y1.e(obj, j);
        if (list instanceof r0) {
            objUnmodifiableList = ((r0) list).a();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof O0) && (list instanceof l0)) {
                c cVar = (c) ((l0) list);
                if (cVar.a) {
                    cVar.a = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        y1.a(j, obj, objUnmodifiableList);
    }

    public final List b(Object obj, long j) {
        return a(obj, j, 10);
    }

    public final void a(long j, Object obj, Object obj2) {
        List list = (List) y1.e(obj2, j);
        List listA = a(obj, j, list.size());
        int size = listA.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listA.addAll(list);
        }
        if (size > 0) {
            list = listA;
        }
        y1.a(j, obj, list);
    }

    public static List a(Object obj, long j, int i) {
        List list;
        List arrayList;
        List list2 = (List) y1.e(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof r0) {
                arrayList = new q0(i);
            } else if ((list2 instanceof O0) && (list2 instanceof l0)) {
                arrayList = ((l0) list2).b(i);
            } else {
                arrayList = new ArrayList(i);
            }
            y1.a(j, obj, arrayList);
            return arrayList;
        }
        if (c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList2 = new ArrayList(list2.size() + i);
            arrayList2.addAll(list2);
            y1.a(j, obj, arrayList2);
            list = arrayList2;
        } else if (list2 instanceof s1) {
            q0 q0Var = new q0(list2.size() + i);
            q0Var.addAll((s1) list2);
            y1.a(j, obj, q0Var);
            list = q0Var;
        } else {
            if (!(list2 instanceof O0) || !(list2 instanceof l0)) {
                return list2;
            }
            l0 l0Var = (l0) list2;
            if (((c) l0Var).a) {
                return list2;
            }
            l0 l0VarB = l0Var.b(list2.size() + i);
            y1.a(j, obj, l0VarB);
            return l0VarB;
        }
        return list;
    }
}
