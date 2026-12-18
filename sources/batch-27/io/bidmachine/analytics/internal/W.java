package io.bidmachine.analytics.internal;

import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class W implements V {
    private final SQLiteOpenHelper a;
    private final ih.h b = kotlin.b.b(new a());

    public static final class a extends Lambda implements vh.a<S> {
        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final S invoke() {
            return new S(W.this.a);
        }
    }

    public Object b(List<Q> list) {
        S sA = a();
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(U.a((Q) it.next()));
        }
        return sA.a(arrayList);
    }

    public Object a(String str, List<String> list) {
        return a().a(str, list);
    }

    public final Object b() {
        return a().a();
    }

    public W(SQLiteOpenHelper sQLiteOpenHelper) {
        this.a = sQLiteOpenHelper;
    }

    public Object a(String str, String str2) {
        return a(a().a(str, str2));
    }

    public Object c(List<Q> list) {
        S sA = a();
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(U.a((Q) it.next()));
        }
        return sA.b(arrayList);
    }

    public Object a(String str, String str2, int i) {
        return a(a().a(str, str2, Integer.valueOf(i)));
    }

    private final S a() {
        return (S) this.b.getValue();
    }

    private final Object a(Object obj) {
        try {
            Result.a aVar = Result.Companion;
            kotlin.c.b(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(jh.t.r(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(U.a((T) it.next()));
            }
            return Result.constructor-impl(arrayList);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    public Object a(List<Q> list) {
        S sA = a();
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(U.a((Q) it.next()));
        }
        return sA.c(arrayList);
    }

    public Object a(Q q) {
        return a().a(U.a(q));
    }
}
