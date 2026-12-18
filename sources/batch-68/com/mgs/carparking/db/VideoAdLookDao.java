package com.mgs.carparking.db;

import ak.o;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.VideoAdLookEntity;
import f9.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class VideoAdLookDao {
    private static volatile VideoAdLookDao instance;

    public synchronized void deleteItem(String str) {
        DBHelper.getInstance().getWritableDatabase().delete("VIDEO_AD_LOOK", "CONTENT='" + str + "'", new String[0]);
    }

    public synchronized long getVideoLookTime(String str) {
        long j2;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = DBHelper.getInstance().getWritableDatabase().query("VIDEO_AD_LOOK", null, "content=?", new String[]{str}, null, null, null);
                j2 = 0;
                while (cursorQuery.moveToNext()) {
                    j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("VIDEOLOOKTIME"));
                }
                try {
                    cursorQuery.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                return 0L;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
        return j2;
    }

    public synchronized long insertVideoAd(String str) {
        Exception e;
        if (o.b(str)) {
            return 0L;
        }
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = writableDatabase.rawQuery("select * from VIDEO_AD_LOOK where CONTENT='" + str + "'", new String[0]);
                if (cursorRawQuery.getCount() > 0) {
                    b.c("数据已存在");
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return 0L;
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                }
            } catch (Exception e4) {
                b.c("获取搜索历史数据库失败 >>> " + Log.getStackTraceString(e4));
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e5) {
                        e = e5;
                        e.printStackTrace();
                    }
                }
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("CONTENT", str);
            return writableDatabase.insertWithOnConflict("VIDEO_AD_LOOK", "CONTENT", contentValues, 5);
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    public synchronized boolean isExist(String str) {
        Exception e;
        try {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from VIDEO_AD_LOOK where CONTENT='" + str + "'", new String[0]);
                if (cursorRawQuery.getCount() > 0) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return true;
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                }
                return false;
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e4) {
                        e = e4;
                        e.printStackTrace();
                    }
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized ArrayList<VideoAdLookEntity> queryItem(String str) {
        ArrayList<VideoAdLookEntity> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_collection where CONTENT='" + str + "'", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex("CONTENT");
                    do {
                        VideoAdLookEntity videoAdLookEntity = new VideoAdLookEntity();
                        videoAdLookEntity.setContent(cursorRawQuery.getString(columnIndex));
                        arrayList.add(videoAdLookEntity);
                    } while (cursorRawQuery.moveToNext());
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Exception e3) {
                b.c("获取搜索历史数据库失败 >>> " + Log.getStackTraceString(e3));
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e4) {
                        e = e4;
                        e.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
        return arrayList;
    }

    public synchronized void updateVideoLookTime(String str, long j2) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("VIDEOLOOKTIME", Long.valueOf(j2));
        writableDatabase.update("VIDEO_AD_LOOK", contentValues, "CONTENT='" + str + "'", null);
    }

    public static VideoAdLookDao getInstance() {
        if (instance == null) {
            synchronized (VideoAdLookDao.class) {
                if (instance == null) {
                    instance = new VideoAdLookDao();
                }
            }
        }
        return instance;
    }

    private VideoAdLookDao() {
    }

    public void clearHistory() {
        DBHelper.getInstance().getWritableDatabase().delete("VIDEO_AD_LOOK", "", new String[0]);
    }
}
