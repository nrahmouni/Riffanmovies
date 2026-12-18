package io.bidmachine.analytics.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class S {
    public static final a b = new a(null);
    private final SQLiteOpenHelper a;

    public static final class b extends Lambda implements vh.l<List<? extends T>, ih.s> {
        public final /* synthetic */ SQLiteDatabase a;
        public final /* synthetic */ ContentValues b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
            super(1);
            this.a = sQLiteDatabase;
            this.b = contentValues;
        }

        public final void a(List<T> list) {
            SQLiteDatabase sQLiteDatabase = this.a;
            ContentValues contentValues = this.b;
            String[] strArrA = null;
            String strA = list != null ? q.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((T) it.next()).c());
                }
                strArrA = q.a(arrayList);
            }
            sQLiteDatabase.update("monitor_record", contentValues, strA, strArrA);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return ih.s.a;
        }
    }

    public static final class c extends Lambda implements vh.l<List<? extends T>, ih.s> {
        public final /* synthetic */ SQLiteDatabase a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SQLiteDatabase sQLiteDatabase) {
            super(1);
            this.a = sQLiteDatabase;
        }

        public final void a(List<T> list) {
            SQLiteDatabase sQLiteDatabase = this.a;
            String[] strArrA = null;
            String strA = list != null ? q.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((T) it.next()).c());
                }
                strArrA = q.a(arrayList);
            }
            sQLiteDatabase.delete("monitor_record", strA, strArrA);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return ih.s.a;
        }
    }

    private final Object a(boolean z, List<T> list) {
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

    public final Object b(List<T> list) {
        return a(false, list);
    }

    public final Object c(List<T> list) {
        return a(true, list);
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public final Object a(List<T> list) {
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

    public S(SQLiteOpenHelper sQLiteOpenHelper) {
        this.a = sQLiteOpenHelper;
    }

    public final Object a(String str, List<String> list) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    writableDatabase.delete("monitor_record", "session_id != ? OR " + q.a(list, "name NOT IN"), q.a(jh.b0.n0(jh.r.b(str), list)));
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
                    Cursor cursorQuery = readableDatabase.query("monitor_record", new String[]{"id", "name", "timestamp", "session_id", com.safedk.android.analytics.brandsafety.creatives.discoveries.f.B, "error"}, str, strArr, null, null, "timestamp DESC", str2);
                    while (cursorQuery.moveToNext()) {
                        try {
                            try {
                                Result.a aVar2 = Result.Companion;
                                String string = cursorQuery.getString(0);
                                String string2 = cursorQuery.getString(1);
                                long j = cursorQuery.getLong(2);
                                Result.constructor-impl(Boolean.valueOf(arrayList.add(new T(string, string2, cursorQuery.getString(3), j, s0.a(cursorQuery.getBlob(4), string), s0.a(cursorQuery.getBlob(5), string)))));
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

    public final Object a(String str, String str2) {
        return a(str, str2, (Integer) null);
    }

    public final Object a(String str, String str2, Integer num) {
        return a("name = ? AND session_id = ? AND is_reserved = 0", new String[]{str, str2}, num != null ? num.toString() : null);
    }

    public final Object a(T t) {
        Object obj;
        synchronized (this.a) {
            try {
                Result.a aVar = Result.Companion;
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", t.c());
                    contentValues.put("name", t.d());
                    contentValues.put("timestamp", Long.valueOf(t.f()));
                    contentValues.put("session_id", t.e());
                    contentValues.put(com.safedk.android.analytics.brandsafety.creatives.discoveries.f.B, s0.b(t.a(), t.c()));
                    contentValues.put("error", s0.b(t.b(), t.c()));
                    writableDatabase.insert("monitor_record", null, contentValues);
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

    public final Object a() {
        return a(false, (List<T>) null);
    }
}
