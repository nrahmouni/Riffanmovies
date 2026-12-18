package g0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.safedk.android.analytics.brandsafety.ImpressionLog;
import d0.k;
import d0.o;

/* JADX INFO: compiled from: DatabaseSourceInfoStorage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a extends SQLiteOpenHelper implements b {
    public static final String[] a = {"_id", ImpressionLog.D, "length", "mime"};

    @Override // g0.b
    public void a(String str, o oVar) {
        k.a(new Object[]{str, oVar});
        boolean z = get(str) != null;
        ContentValues contentValuesB = b(oVar);
        if (z) {
            getWritableDatabase().update("SourceInfo", contentValuesB, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, contentValuesB);
        }
    }

    public a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        k.c(context);
    }

    public final ContentValues b(o oVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ImpressionLog.D, oVar.a);
        contentValues.put("length", Long.valueOf(oVar.b));
        contentValues.put("mime", oVar.c);
        return contentValues;
    }

    public final o c(Cursor cursor) {
        return new o(cursor.getString(cursor.getColumnIndexOrThrow(ImpressionLog.D)), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // g0.b
    public o get(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        k.c(str);
        o oVarC = null;
        try {
            cursorQuery = getReadableDatabase().query("SourceInfo", a, "url=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        oVarC = c(cursorQuery);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return oVarC;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        k.c(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }
}
