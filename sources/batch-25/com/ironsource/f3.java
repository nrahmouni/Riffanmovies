package com.ironsource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class f3 implements lt<JSONArray> {
    private final List<e3> a = new ArrayList();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[kt.values().length];
            try {
                iArr[kt.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kt.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    private final List<e3> a() {
        List<e3> list = this.a;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            e3 e3Var = (e3) next;
            if ((e3Var.e() == ht.b || e3Var.e() == ht.f) ? false : true) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(jh.t.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((e3) it2.next()).a());
        }
        Set setF0 = jh.b0.F0(arrayList2);
        List<e3> list2 = this.a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list2) {
            e3 e3Var2 = (e3) obj;
            if (e3Var2.e() == ht.b && !setF0.contains(e3Var2.a())) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    private final List<e3> b() {
        List<e3> list = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((e3) obj).e() != ht.f) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void a(e3 e3Var) {
        wh.p.g(e3Var, "event");
        this.a.add(e3Var);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public JSONArray a(kt ktVar) {
        wh.p.g(ktVar, "mode");
        int i = a.a[ktVar.ordinal()];
        if (i == 1) {
            List<e3> listB = b();
            ArrayList arrayList = new ArrayList(jh.t.r(listB, 10));
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(((e3) it.next()).d());
            }
            return new JSONArray((Collection) arrayList);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        List<e3> listA = a();
        ArrayList arrayList2 = new ArrayList(jh.t.r(listA, 10));
        Iterator<T> it2 = listA.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((e3) it2.next()).c());
        }
        return new JSONArray((Collection) arrayList2);
    }
}
