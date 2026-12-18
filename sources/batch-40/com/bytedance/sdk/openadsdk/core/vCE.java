package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class vCE {
    private static final Object EO = new Object();
    private EO IlO;
    private Context MY;

    public class EO {
        private SQLiteDatabase MY = null;

        private synchronized void Cc() {
            try {
                synchronized (vCE.EO) {
                    SQLiteDatabase sQLiteDatabase = this.MY;
                    if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                        vCE vce = vCE.this;
                        SQLiteDatabase writableDatabase = vce.new IlO(vce.EO()).getWritableDatabase();
                        this.MY = writableDatabase;
                        writableDatabase.setLockingEnabled(false);
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO("DBHelper", th.getMessage());
                if (vCE()) {
                    throw th;
                }
            }
        }

        private synchronized boolean vCE() {
            SQLiteDatabase sQLiteDatabase;
            sQLiteDatabase = this.MY;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        public synchronized void EO() {
            Cc();
            SQLiteDatabase sQLiteDatabase = this.MY;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.setTransactionSuccessful();
        }

        public SQLiteDatabase IlO() {
            Cc();
            return this.MY;
        }

        public synchronized void MY() {
            Cc();
            SQLiteDatabase sQLiteDatabase = this.MY;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.beginTransaction();
        }

        public synchronized void tV() {
            Cc();
            SQLiteDatabase sQLiteDatabase = this.MY;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }

        public EO() {
        }

        public synchronized void IlO(String str) throws SQLException {
            try {
                Cc();
                this.MY.execSQL(str);
            } catch (Throwable th) {
                if (vCE()) {
                    throw th;
                }
            }
        }

        public synchronized Cursor IlO(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursorQuery;
            try {
                Cc();
                cursorQuery = this.MY.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO("DBHelper", th.getMessage());
                MY my = new MY();
                if (vCE()) {
                    throw th;
                }
                cursorQuery = my;
            }
            return cursorQuery;
        }

        public synchronized int IlO(String str, ContentValues contentValues, String str2, String[] strArr) {
            int iUpdate;
            try {
                Cc();
                iUpdate = this.MY.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.EO("DBHelper", e.getMessage());
                if (vCE()) {
                    throw e;
                }
                iUpdate = 0;
            }
            return iUpdate;
        }

        public synchronized long IlO(String str, String str2, ContentValues contentValues) {
            long jReplace;
            try {
                Cc();
                jReplace = this.MY.replace(str, str2, contentValues);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.EO("DBHelper", e.getMessage());
                if (vCE()) {
                    throw e;
                }
                jReplace = -1;
            }
            return jReplace;
        }

        public synchronized int IlO(String str, String str2, String[] strArr) {
            int iDelete;
            try {
                Cc();
                iDelete = this.MY.delete(str, str2, strArr);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.EO("DBHelper", e.getMessage());
                if (vCE()) {
                    throw e;
                }
                iDelete = 0;
            }
            return iDelete;
        }
    }

    public class IlO extends SQLiteOpenHelper {
        public final Context IlO;

        private void IlO(SQLiteDatabase sQLiteDatabase, Context context) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.tV.IlO());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.DmF.EO());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.bWL.IlO());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.hp.IlO());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.kBB.MY.IlO());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.zPa.EO());
            sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.IlO.MY.MY.EO());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.NV.IlO.EO.EO());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.ea.IlO());
        }

        public IlO(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 11);
            this.IlO = context;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0039 */
        private ArrayList<String> tV(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayList = new ArrayList<>();
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(0);
                        if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                            arrayList.add(string);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
            return arrayList;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                IlO(sQLiteDatabase, this.IlO);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO("DBHelper", th.getMessage());
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i > i2) {
                try {
                    EO(sQLiteDatabase);
                    IlO(sQLiteDatabase, vCE.this.MY);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO(th.getMessage(), new Object[0]);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            try {
                if (i > i2) {
                    EO(sQLiteDatabase);
                }
                IlO(sQLiteDatabase, vCE.this.MY);
                switch (i) {
                    case 1:
                        IlO(sQLiteDatabase);
                        break;
                    case 2:
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                        IlO(sQLiteDatabase);
                        break;
                    case 3:
                        sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.bWL.IlO());
                        IlO(sQLiteDatabase);
                        break;
                    case 4:
                        sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.IlO.MY.MY.EO());
                        IlO(sQLiteDatabase);
                        break;
                    case 5:
                        sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.hp.IlO());
                        IlO(sQLiteDatabase);
                        break;
                    case 6:
                        IlO(sQLiteDatabase);
                        break;
                }
            } catch (Throwable unused) {
            }
            if (i < 11) {
                try {
                    MY(sQLiteDatabase);
                    com.bytedance.sdk.openadsdk.kBB.MY.IlO(sQLiteDatabase);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("DBHelper", th.getMessage());
                }
            }
        }

        private void EO(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayListTV = tV(sQLiteDatabase);
            if (arrayListTV != null && arrayListTV.size() > 0) {
                Iterator<String> it = arrayListTV.iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
                }
            }
        }

        private void MY(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.NV.IlO.EO.tV());
        }

        private void IlO(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.tV.MY());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.DmF.tV());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.bWL.MY());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.tV.hp.MY());
        }
    }

    public class MY extends AbstractCursor {
        private MY() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context EO() {
        Context context = this.MY;
        return context == null ? cl.IlO() : context;
    }

    public EO IlO() {
        return this.IlO;
    }

    public vCE(Context context) {
        Context applicationContext;
        try {
            if (context == null) {
                applicationContext = cl.IlO();
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.MY = applicationContext;
            if (this.IlO == null) {
                this.IlO = new EO();
            }
        } catch (Throwable unused) {
        }
    }
}
