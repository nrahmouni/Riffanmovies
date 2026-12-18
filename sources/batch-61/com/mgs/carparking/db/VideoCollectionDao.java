package com.mgs.carparking.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.AdNumShowEntry;
import com.mgs.carparking.dbtable.VideoCollectionEntry;
import f9.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class VideoCollectionDao {
    private static volatile VideoCollectionDao instance;

    public synchronized void delete(VideoCollectionEntry videoCollectionEntry) {
        DBHelper.getInstance().getWritableDatabase().delete("video_collection", "id='" + videoCollectionEntry.getId() + "'", new String[0]);
    }

    public synchronized long insert(VideoCollectionEntry videoCollectionEntry) {
        if (videoCollectionEntry == null) {
            return 0L;
        }
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(AdNumShowEntry.ID, Integer.valueOf(videoCollectionEntry.getId()));
        contentValues.put("vod_name", videoCollectionEntry.getVod_name());
        contentValues.put("vod_pic", videoCollectionEntry.getVod_pic());
        contentValues.put("type_pid", Integer.valueOf(videoCollectionEntry.getType_pid()));
        contentValues.put("vod_year", videoCollectionEntry.getVod_year());
        contentValues.put("vod_area", videoCollectionEntry.getVod_area());
        contentValues.put("vod_director", videoCollectionEntry.getVod_director());
        contentValues.put("vod_douban_score", videoCollectionEntry.getVod_douban_score());
        contentValues.put("vod_actor", videoCollectionEntry.getVod_actor());
        return writableDatabase.insertWithOnConflict("video_collection", AdNumShowEntry.ID, contentValues, 5);
    }

    public synchronized boolean isExist(int i) {
        Exception e;
        try {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_collection where id='" + i + "'", new String[0]);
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

    public synchronized ArrayList<VideoCollectionEntry> query() {
        ArrayList<VideoCollectionEntry> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_collection order by id desc", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex(AdNumShowEntry.ID);
                    int columnIndex2 = cursorRawQuery.getColumnIndex("vod_name");
                    int columnIndex3 = cursorRawQuery.getColumnIndex("vod_pic");
                    int columnIndex4 = cursorRawQuery.getColumnIndex("type_pid");
                    int columnIndex5 = cursorRawQuery.getColumnIndex("vod_year");
                    int columnIndex6 = cursorRawQuery.getColumnIndex("vod_area");
                    int columnIndex7 = cursorRawQuery.getColumnIndex("vod_director");
                    int columnIndex8 = cursorRawQuery.getColumnIndex("vod_douban_score");
                    int columnIndex9 = cursorRawQuery.getColumnIndex("vod_actor");
                    do {
                        VideoCollectionEntry videoCollectionEntry = new VideoCollectionEntry();
                        videoCollectionEntry.setId(cursorRawQuery.getInt(columnIndex));
                        videoCollectionEntry.setVod_name(cursorRawQuery.getString(columnIndex2));
                        videoCollectionEntry.setVod_pic(cursorRawQuery.getString(columnIndex3));
                        videoCollectionEntry.setVod_year(cursorRawQuery.getString(columnIndex5));
                        videoCollectionEntry.setType_pid(cursorRawQuery.getInt(columnIndex4));
                        videoCollectionEntry.setVod_area(cursorRawQuery.getString(columnIndex6));
                        videoCollectionEntry.setVod_director(cursorRawQuery.getString(columnIndex7));
                        videoCollectionEntry.setVod_douban_score(cursorRawQuery.getString(columnIndex8));
                        videoCollectionEntry.setVod_actor(cursorRawQuery.getString(columnIndex9));
                        arrayList.add(videoCollectionEntry);
                    } while (cursorRawQuery.moveToNext());
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Exception e3) {
                b.c("获取收藏影片数据库失败 >>> " + Log.getStackTraceString(e3));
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

    public synchronized ArrayList<VideoCollectionEntry> queryItemHistory(int i) {
        ArrayList<VideoCollectionEntry> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_collection where id='" + i + "'", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex(AdNumShowEntry.ID);
                    int columnIndex2 = cursorRawQuery.getColumnIndex("vod_name");
                    int columnIndex3 = cursorRawQuery.getColumnIndex("vod_pic");
                    int columnIndex4 = cursorRawQuery.getColumnIndex("type_pid");
                    int columnIndex5 = cursorRawQuery.getColumnIndex("vod_year");
                    int columnIndex6 = cursorRawQuery.getColumnIndex("vod_area");
                    int columnIndex7 = cursorRawQuery.getColumnIndex("vod_director");
                    int columnIndex8 = cursorRawQuery.getColumnIndex("vod_douban_score");
                    int columnIndex9 = cursorRawQuery.getColumnIndex("vod_actor");
                    do {
                        VideoCollectionEntry videoCollectionEntry = new VideoCollectionEntry();
                        videoCollectionEntry.setId(cursorRawQuery.getInt(columnIndex));
                        videoCollectionEntry.setVod_name(cursorRawQuery.getString(columnIndex2));
                        videoCollectionEntry.setVod_pic(cursorRawQuery.getString(columnIndex3));
                        videoCollectionEntry.setVod_year(cursorRawQuery.getString(columnIndex5));
                        videoCollectionEntry.setType_pid(cursorRawQuery.getInt(columnIndex4));
                        videoCollectionEntry.setVod_area(cursorRawQuery.getString(columnIndex6));
                        videoCollectionEntry.setVod_director(cursorRawQuery.getString(columnIndex7));
                        videoCollectionEntry.setVod_douban_score(cursorRawQuery.getString(columnIndex8));
                        videoCollectionEntry.setVod_actor(cursorRawQuery.getString(columnIndex9));
                        arrayList.add(videoCollectionEntry);
                    } while (cursorRawQuery.moveToNext());
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Exception e3) {
                b.c("获取收藏数据库失败 >>> " + Log.getStackTraceString(e3));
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

    public static VideoCollectionDao getInstance() {
        if (instance == null) {
            synchronized (VideoCollectionDao.class) {
                if (instance == null) {
                    instance = new VideoCollectionDao();
                }
            }
        }
        return instance;
    }

    private VideoCollectionDao() {
    }

    public void clearHistory() {
        DBHelper.getInstance().getWritableDatabase().delete("video_collection", "", new String[0]);
    }

    public synchronized void delete(int i) {
        DBHelper.getInstance().getWritableDatabase().delete("video_collection", "id='" + i + "'", new String[0]);
    }
}
