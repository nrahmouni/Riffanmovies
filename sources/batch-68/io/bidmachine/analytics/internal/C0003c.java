package io.bidmachine.analytics.internal;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Result;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0003c extends SQLiteOpenHelper {
    public static final a a = new a(null);

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.c$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public C0003c(Context context) {
        super(context, "BMAnalytics.db", (SQLiteDatabase.CursorFactory) null, 2);
    }

    private final Object a(SQLiteDatabase sQLiteDatabase) {
        try {
            Result.a aVar = Result.Companion;
            Cursor cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{RewardPlus.NAME}, "type = ?", new String[]{"table"}, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        Result.a aVar2 = Result.Companion;
                        String string = cursorQuery.getString(0);
                        if (!wh.p.b(string, "android_metadata") && !wh.p.b(string, "sqlite_master")) {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + string);
                        }
                        Result.constructor-impl(ih.s.a);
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
            return Result.constructor-impl(sVar);
        } catch (Throwable th4) {
            Result.a aVar4 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th4));
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE monitor_record (id TEXT,name TEXT,timestamp INTEGER,session_id TEXT,data BLOB,error BLOB,is_reserved INTEGER DEFAULT 0)");
        sQLiteDatabase.execSQL("CREATE TABLE reader_record (id TEXT,name TEXT,timestamp INTEGER,data_hash TEXT,rule TEXT,error BLOB,is_dirty INTEGER,is_reserved INTEGER DEFAULT 0)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i3) {
        onUpgrade(sQLiteDatabase, i, i3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i3) {
        a(sQLiteDatabase);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS monitor_record");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS reader_record");
        onCreate(sQLiteDatabase);
    }
}
