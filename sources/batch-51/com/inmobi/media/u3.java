package com.inmobi.media;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class u3 extends SQLiteOpenHelper {
    public static final /* synthetic */ int a = 0;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        wh.p.g(sQLiteDatabase, "db");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        wh.p.g(sQLiteDatabase, "db");
    }

    public u3(Context context) {
        super(context, "com.im_10.8.3.db", (SQLiteDatabase.CursorFactory) null, 1);
    }
}
