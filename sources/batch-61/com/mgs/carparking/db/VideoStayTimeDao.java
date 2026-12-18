package com.mgs.carparking.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.AdNumShowEntry;
import com.mgs.carparking.dbtable.VideoStayTimeEntry;
import f9.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class VideoStayTimeDao {
    private static volatile VideoStayTimeDao instance;

    public synchronized void deleteStayTime(VideoStayTimeEntry videoStayTimeEntry) {
        DBHelper.getInstance().getWritableDatabase().delete("video_stay", "id='" + videoStayTimeEntry.getId() + "'", new String[0]);
    }

    public synchronized long insertStayTime(VideoStayTimeEntry videoStayTimeEntry) {
        if (videoStayTimeEntry == null) {
            return 0L;
        }
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(AdNumShowEntry.ID, Integer.valueOf(videoStayTimeEntry.getId()));
        contentValues.put("name", videoStayTimeEntry.getName());
        contentValues.put("duration", Long.valueOf(videoStayTimeEntry.getDuration()));
        return writableDatabase.insertWithOnConflict("video_stay", AdNumShowEntry.ID, contentValues, 5);
    }

    public synchronized boolean isExist(int i) {
        Exception e;
        try {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_stay where id='" + i + "'", new String[0]);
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

    public synchronized ArrayList<VideoStayTimeEntry> queryItemHistory(int i) {
        ArrayList<VideoStayTimeEntry> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_stay where id='" + i + "'", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex(AdNumShowEntry.ID);
                    int columnIndex2 = cursorRawQuery.getColumnIndex("name");
                    int columnIndex3 = cursorRawQuery.getColumnIndex("duration");
                    do {
                        VideoStayTimeEntry videoStayTimeEntry = new VideoStayTimeEntry();
                        videoStayTimeEntry.setId(cursorRawQuery.getInt(columnIndex));
                        videoStayTimeEntry.setName(cursorRawQuery.getString(columnIndex2));
                        videoStayTimeEntry.setDuration(cursorRawQuery.getLong(columnIndex3));
                        arrayList.add(videoStayTimeEntry);
                    } while (cursorRawQuery.moveToNext());
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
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
        return arrayList;
    }

    public synchronized ArrayList<VideoStayTimeEntry> queryStayTime() {
        ArrayList<VideoStayTimeEntry> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_stay order by id desc", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex(AdNumShowEntry.ID);
                    int columnIndex2 = cursorRawQuery.getColumnIndex("name");
                    int columnIndex3 = cursorRawQuery.getColumnIndex("duration");
                    do {
                        VideoStayTimeEntry videoStayTimeEntry = new VideoStayTimeEntry();
                        videoStayTimeEntry.setId(cursorRawQuery.getInt(columnIndex));
                        videoStayTimeEntry.setName(cursorRawQuery.getString(columnIndex2));
                        videoStayTimeEntry.setDuration(cursorRawQuery.getLong(columnIndex3));
                        arrayList.add(videoStayTimeEntry);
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

    public static VideoStayTimeDao getInstance() {
        if (instance == null) {
            synchronized (VideoStayTimeDao.class) {
                if (instance == null) {
                    instance = new VideoStayTimeDao();
                }
            }
        }
        return instance;
    }

    private VideoStayTimeDao() {
    }

    public void clearHistory() {
        DBHelper.getInstance().getWritableDatabase().delete("video_stay", "", new String[0]);
    }
}
