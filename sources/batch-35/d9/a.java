package d9;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.mgs.carparking.db.DBHelper;
import com.mgs.carparking.download.DownloadEntity;

/* JADX INFO: compiled from: DownloadDao.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public static volatile a a;

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public int b(String str, String str2, int i, long j, long j2) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(i));
        contentValues.put("curr_position", Long.valueOf(j));
        contentValues.put("length", Long.valueOf(j2));
        return writableDatabase.update("download_history", contentValues, "file_name=? AND url=?", new String[]{str2, str});
    }

    public int delete(String str, String str2) {
        return DBHelper.getInstance().getWritableDatabase().delete("download_history", "file_name=? AND url=?", new String[]{str2, str});
    }

    public long update(DownloadEntity downloadEntity) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", downloadEntity.getUrl());
        contentValues.put("file_name", downloadEntity.c());
        contentValues.put("file_type", Integer.valueOf(downloadEntity.d()));
        contentValues.put("length", Long.valueOf(downloadEntity.getLength()));
        contentValues.put("status", Integer.valueOf(downloadEntity.f()));
        contentValues.put("create_time", Long.valueOf(downloadEntity.a()));
        contentValues.put("local_path", downloadEntity.getLocalPath());
        contentValues.put("origin_file_name", downloadEntity.e());
        contentValues.put("curr_position", Long.valueOf(downloadEntity.b()));
        return writableDatabase.replace("download_history", null, contentValues);
    }
}
