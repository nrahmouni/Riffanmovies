package io.bidmachine.analytics.internal;

import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class q {

    public static final class a extends Lambda implements vh.l<Object, CharSequence> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final CharSequence invoke(Object obj) {
            return "?";
        }
    }

    public static final <T> void a(List<? extends T> list, SQLiteDatabase sQLiteDatabase, int i, vh.l<? super List<? extends T>, ih.s> lVar) {
        if (list == null) {
            lVar.invoke(null);
            return;
        }
        sQLiteDatabase.beginTransaction();
        try {
            Iterator<T> it = jh.b0.K(list, i).iterator();
            while (it.hasNext()) {
                lVar.invoke((List) it.next());
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    public static /* synthetic */ void a(List list, SQLiteDatabase sQLiteDatabase, int i, vh.l lVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 100;
        }
        a(list, sQLiteDatabase, i, lVar);
    }

    public static final String[] a(List<String> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final String a(List<? extends Object> list, String str) {
        if (list == null) {
            return null;
        }
        return str + " (" + jh.b0.f0(list, ",", null, null, 0, null, a.a, 30, null) + ')';
    }
}
