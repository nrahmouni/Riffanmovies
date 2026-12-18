package io.bidmachine.analytics.internal;

import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class m0 implements l0 {
    private final SQLiteOpenHelper a;
    private final ih.h b = kotlin.b.b(new a());

    public static final class a extends Lambda implements vh.a<i0> {
        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final i0 invoke() {
            return new i0(m0.this.a);
        }
    }

    public Object b(List<h0> list) {
        i0 i0VarA = a();
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(k0.a((h0) it.next()));
        }
        return i0VarA.a(arrayList);
    }

    public Object a(List<String> list, List<h0.a> list2) {
        a().b(list);
        i0 i0VarA = a();
        ArrayList arrayList = new ArrayList(jh.t.r(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(k0.a((h0.a) it.next()).toString());
        }
        i0VarA.c(arrayList);
        Result.a aVar = Result.Companion;
        return Result.constructor-impl(ih.s.a);
    }

    public final Object b() {
        return a().b();
    }

    public m0(SQLiteOpenHelper sQLiteOpenHelper) {
        this.a = sQLiteOpenHelper;
    }

    public Object a(String str) {
        return a(a().a(str));
    }

    public Object b(h0 h0Var) {
        return a().a(k0.a(h0Var));
    }

    public Object c(List<h0> list) {
        i0 i0VarA = a();
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(k0.a((h0) it.next()));
        }
        return i0VarA.d(arrayList);
    }

    private final i0 a() {
        return (i0) this.b.getValue();
    }

    public Object a(String str, h0.a aVar) {
        Object objA = a().a(str, k0.a(aVar).toString());
        try {
            Result.a aVar2 = Result.Companion;
            kotlin.c.b(objA);
            j0 j0Var = (j0) objA;
            return Result.constructor-impl(j0Var != null ? k0.a(j0Var) : null);
        } catch (Throwable th) {
            Result.a aVar3 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    private final Object a(Object obj) {
        try {
            Result.a aVar = Result.Companion;
            kotlin.c.b(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(jh.t.r(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(k0.a((j0) it.next()));
            }
            return Result.constructor-impl(arrayList);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    public Object a(String str, List<h0.a> list) {
        i0 i0VarA = a();
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(k0.a((h0.a) it.next()).toString());
        }
        return i0VarA.a(str, arrayList);
    }

    public Object a(List<h0> list) {
        i0 i0VarA = a();
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(k0.a((h0) it.next()));
        }
        return i0VarA.e(arrayList);
    }

    public Object a(h0 h0Var) {
        return a().c(k0.a(h0Var));
    }
}
