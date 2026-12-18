package com.mgs.carparking.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.AdNumShowEntry;
import com.mgs.carparking.dbtable.VideoShareEntry;
import f9.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class VideoShareDao {
    private static volatile VideoShareDao instance;

    public synchronized void deleteStayTime(VideoShareEntry videoShareEntry) {
        DBHelper.getInstance().getWritableDatabase().delete("video_share", "id='" + videoShareEntry.getId() + "'", new String[0]);
    }

    public synchronized long insertStayTime(VideoShareEntry videoShareEntry) {
        if (videoShareEntry == null) {
            return 0L;
        }
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(AdNumShowEntry.ID, Integer.valueOf(videoShareEntry.getId()));
        contentValues.put("name", videoShareEntry.getName());
        return writableDatabase.insertWithOnConflict("video_share", AdNumShowEntry.ID, contentValues, 5);
    }

    public synchronized boolean isExist(int i) {
        Exception e;
        try {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_share where id='" + i + "'", new String[0]);
                if (cursorRawQuery.getCount() > 0) {
                    b.c("数据已存在");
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
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized ArrayList<VideoShareEntry> queryItemHistory(int i) {
        ArrayList<VideoShareEntry> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_share where id='" + i + "'", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex(AdNumShowEntry.ID);
                    int columnIndex2 = cursorRawQuery.getColumnIndex("name");
                    do {
                        VideoShareEntry videoShareEntry = new VideoShareEntry();
                        videoShareEntry.setId(cursorRawQuery.getInt(columnIndex));
                        videoShareEntry.setName(cursorRawQuery.getString(columnIndex2));
                        arrayList.add(videoShareEntry);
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

    public synchronized ArrayList<VideoShareEntry> queryStayTime() {
        ArrayList<VideoShareEntry> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_share order by id desc", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex(AdNumShowEntry.ID);
                    int columnIndex2 = cursorRawQuery.getColumnIndex("name");
                    do {
                        VideoShareEntry videoShareEntry = new VideoShareEntry();
                        videoShareEntry.setId(cursorRawQuery.getInt(columnIndex));
                        videoShareEntry.setName(cursorRawQuery.getString(columnIndex2));
                        arrayList.add(videoShareEntry);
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

    public static VideoShareDao getInstance() {
        if (instance == null) {
            synchronized (VideoShareDao.class) {
                if (instance == null) {
                    instance = new VideoShareDao();
                }
            }
        }
        return instance;
    }

    private VideoShareDao() {
    }

    public void clearHistory() {
        DBHelper.getInstance().getWritableDatabase().delete("video_share", "", new String[0]);
    }
}
