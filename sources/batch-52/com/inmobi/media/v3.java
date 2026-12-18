package com.inmobi.media;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class v3 {
    public static final SQLiteDatabase b;
    public static final v3 a = new v3();
    public static final Object c = new Object();

    public static final int a(String str, ContentValues contentValues, String str2, String[] strArr) {
        wh.p.g(str, "tableName");
        synchronized (c) {
            long jA = a(str, contentValues);
            if (jA == -1) {
                return b(str, contentValues, str2, strArr);
            }
            return (int) jA;
        }
    }

    public static final int b(String str, ContentValues contentValues, String str2, String[] strArr) {
        int iUpdateWithOnConflict;
        wh.p.g(str, "tableName");
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            if (sQLiteDatabase != null) {
                iUpdateWithOnConflict = sQLiteDatabase.updateWithOnConflict(str, contentValues, str2, strArr, 4);
            } else {
                wh.p.f("v3", "TAG");
                iUpdateWithOnConflict = -1;
            }
        }
        return iUpdateWithOnConflict;
    }

    static {
        try {
            b = new u3(Kb.d()).getWritableDatabase();
        } catch (Exception unused) {
        }
    }

    public static final long a(String str, ContentValues contentValues) {
        long jInsertWithOnConflict;
        wh.p.g(str, "tableName");
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            if (sQLiteDatabase != null) {
                jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict(str, null, contentValues, 4);
            } else {
                wh.p.f("v3", "TAG");
                jInsertWithOnConflict = -1;
            }
        }
        return jInsertWithOnConflict;
    }

    public static final List<ContentValues> b(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        Cursor cursorQuery;
        wh.p.g(str, "tableName");
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            cursorQuery = sQLiteDatabase != null ? sQLiteDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6) : null;
            ih.s sVar = ih.s.a;
        }
        if (cursorQuery != null) {
            try {
                ArrayList arrayList = new ArrayList();
                if (cursorQuery.moveToFirst()) {
                    do {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorQuery, contentValues);
                        arrayList.add(contentValues);
                    } while (cursorQuery.moveToNext());
                }
                th.b.a(cursorQuery, null);
                return arrayList;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    th.b.a(cursorQuery, th);
                    throw th2;
                }
            }
        }
        return jh.s.h();
    }

    public static final int a(String str, String str2, String[] strArr) {
        int iDelete;
        wh.p.g(str, "tableName");
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            if (sQLiteDatabase != null) {
                iDelete = sQLiteDatabase.delete(str, str2, strArr);
            } else {
                wh.p.f("v3", "TAG");
                iDelete = 0;
            }
        }
        return iDelete;
    }

    public static final void a(String str) {
        wh.p.g(str, "tableName");
        String str2 = "DROP TABLE IF EXISTS \"" + str + '\"';
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str2);
                ih.s sVar = ih.s.a;
            }
        }
    }

    public final void a(String str, String str2) {
        wh.p.g(str, "tableName");
        wh.p.g(str2, "tableSchema");
        String str3 = "CREATE TABLE IF NOT EXISTS " + str + str2 + ';';
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str3);
                ih.s sVar = ih.s.a;
            }
        }
    }

    public static final int a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        Cursor cursorQuery;
        int columnIndex;
        wh.p.g(str, "tableName");
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            cursorQuery = sQLiteDatabase != null ? sQLiteDatabase.query(str, new String[]{"COUNT(*) AS count"}, str2, strArr2, str3, str4, str5, str6) : null;
            ih.s sVar = ih.s.a;
        }
        int i = 0;
        try {
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("count")) >= 0) {
                        i = cursorQuery.getInt(columnIndex);
                    }
                    th.b.a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th.b.a(cursorQuery, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return i;
    }
}
