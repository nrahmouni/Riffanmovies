package io.bidmachine.analytics.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mgs.carparking.dbtable.VideoStayTimeEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i0 {
    public static final a b = new a(null);
    private final SQLiteOpenHelper a;

    public static final class b extends Lambda implements vh.l<List<? extends j0>, ih.s> {
        public final /* synthetic */ SQLiteDatabase a;
        public final /* synthetic */ ContentValues b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
            super(1);
            this.a = sQLiteDatabase;
            this.b = contentValues;
        }

        public final void a(List<j0> list) {
            SQLiteDatabase sQLiteDatabase = this.a;
            ContentValues contentValues = this.b;
            String[] strArrA = null;
            String strA = list != null ? q.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((j0) it.next()).c());
                }
                strArrA = q.a(arrayList);
            }
            sQLiteDatabase.update("reader_record", contentValues, strA, strArrA);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return ih.s.a;
        }
    }

    public static final class c extends Lambda implements vh.l<List<? extends j0>, ih.s> {
        public final /* synthetic */ SQLiteDatabase a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SQLiteDatabase sQLiteDatabase) {
            super(1);
            this.a = sQLiteDatabase;
        }

        public final void a(List<j0> list) {
            SQLiteDatabase sQLiteDatabase = this.a;
            String[] strArrA = null;
            String strA = list != null ? q.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((j0) it.next()).c());
                }
                strArrA = q.a(arrayList);
            }
            sQLiteDatabase.delete("reader_record", strA, strArrA);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return ih.s.a;
        }
    }

    private final Object a(boolean z, List<j0> list) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_reserved", Boolean.valueOf(z));
                    q.a(list, writableDatabase, 0, new b(writableDatabase, contentValues), 2, null);
                    ih.s sVar = ih.s.a;
                    th.b.a(writableDatabase, null);
                    obj = Result.constructor-impl(sVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(writableDatabase, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th3));
            }
        }
        return obj;
    }

    private final String a() {
        return "(LENGTH(error) = 0 OR error IS NULL)";
    }

    public final Object b(List<String> list) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    writableDatabase.delete("reader_record", q.a(list, "name NOT IN"), q.a(list));
                    ih.s sVar = ih.s.a;
                    th.b.a(writableDatabase, null);
                    obj = Result.constructor-impl(sVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(writableDatabase, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th3));
            }
        }
        return obj;
    }

    public final Object c(List<String> list) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(s0.c((String) it.next()));
                }
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    writableDatabase.delete("reader_record", q.a(arrayList, "rule NOT IN"), q.a(arrayList));
                    ih.s sVar = ih.s.a;
                    th.b.a(writableDatabase, null);
                    obj = Result.constructor-impl(sVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(writableDatabase, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th3));
            }
        }
        return obj;
    }

    public final Object d(List<j0> list) {
        return a(false, list);
    }

    public final Object e(List<j0> list) {
        return a(true, list);
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public final Object a(List<j0> list) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    q.a(list, writableDatabase, 0, new c(writableDatabase), 2, null);
                    ih.s sVar = ih.s.a;
                    th.b.a(writableDatabase, null);
                    obj = Result.constructor-impl(sVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(writableDatabase, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th3));
            }
        }
        return obj;
    }

    public final Object b() {
        return a(false, (List<j0>) null);
    }

    public final Object c(j0 j0Var) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    writableDatabase.update("reader_record", b(j0Var), "id = ?", new String[]{j0Var.c()});
                    ih.s sVar = ih.s.a;
                    th.b.a(writableDatabase, null);
                    obj = Result.constructor-impl(sVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(writableDatabase, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th3));
            }
        }
        return obj;
    }

    public i0(SQLiteOpenHelper sQLiteOpenHelper) {
        this.a = sQLiteOpenHelper;
    }

    private final ContentValues b(j0 j0Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", j0Var.c());
        contentValues.put(VideoStayTimeEntry.NAME, j0Var.d());
        contentValues.put("timestamp", Long.valueOf(j0Var.f()));
        contentValues.put("data_hash", j0Var.a());
        contentValues.put("rule", s0.c(j0Var.e()));
        contentValues.put("error", s0.b(j0Var.b(), j0Var.c()));
        contentValues.put("is_dirty", Boolean.valueOf(j0Var.g()));
        return contentValues;
    }

    public final Object a(String str, List<String> list) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(s0.c((String) it.next()));
                }
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    writableDatabase.delete("reader_record", "name = ? AND " + a() + " AND " + q.a(arrayList, "rule IN"), q.a(jh.b0.n0(jh.r.b(str), arrayList)));
                    ih.s sVar = ih.s.a;
                    th.b.a(writableDatabase, null);
                    obj = Result.constructor-impl(sVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(writableDatabase, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th3));
            }
        }
        return obj;
    }

    private final Object a(String str, String[] strArr, String str2) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                SQLiteDatabase readableDatabase = this.a.getReadableDatabase();
                try {
                    Cursor cursorQuery = readableDatabase.query("reader_record", new String[]{"id", VideoStayTimeEntry.NAME, "timestamp", "data_hash", "rule", "error", "is_dirty"}, str, strArr, null, null, "timestamp DESC", str2);
                    while (cursorQuery.moveToNext()) {
                        try {
                            try {
                                Result.a aVar2 = Result.Companion;
                                String string = cursorQuery.getString(0);
                                Result.constructor-impl(Boolean.valueOf(arrayList.add(new j0(string, cursorQuery.getString(1), cursorQuery.getLong(2), cursorQuery.getString(3), s0.a(cursorQuery.getString(4)), s0.a(cursorQuery.getBlob(5), string), cursorQuery.getInt(6) == 1))));
                            } catch (Throwable th) {
                                Result.a aVar3 = Result.Companion;
                                Result.constructor-impl(kotlin.c.a(th));
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                th.b.a(cursorQuery, th2);
                                throw th3;
                            }
                        }
                    }
                    ih.s sVar = ih.s.a;
                    th.b.a(cursorQuery, null);
                    th.b.a(readableDatabase, null);
                    Result.constructor-impl(sVar);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        th.b.a(readableDatabase, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                Result.a aVar4 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th6));
            }
        }
        return Result.constructor-impl(arrayList);
    }

    public static /* synthetic */ Object a(i0 i0Var, String str, String[] strArr, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            strArr = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return i0Var.a(str, strArr, str2);
    }

    public final Object a(String str) {
        return a(this, "name = ? AND is_reserved = 0 AND is_dirty = 1", new String[]{str}, null, 4, null);
    }

    public final Object a(String str, String str2) {
        Object objA = a(this, "name = ? AND rule = ? AND " + a(), new String[]{str, s0.c(str2)}, null, 4, null);
        if (Result.isFailure-impl(objA)) {
            Throwable exc = Result.exceptionOrNull-impl(objA);
            if (exc == null) {
                exc = new Exception();
            }
            return Result.constructor-impl(kotlin.c.a(exc));
        }
        if (Result.isFailure-impl(objA)) {
            objA = null;
        }
        List list = (List) objA;
        return Result.constructor-impl(list != null ? (j0) jh.b0.X(list) : null);
    }

    public final Object a(j0 j0Var) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    writableDatabase.insert("reader_record", null, b(j0Var));
                    ih.s sVar = ih.s.a;
                    th.b.a(writableDatabase, null);
                    obj = Result.constructor-impl(sVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(writableDatabase, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th3));
            }
        }
        return obj;
    }
}
