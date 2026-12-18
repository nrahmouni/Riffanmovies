package com.mgs.carparking.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mgs.carparking.dbtable.VideoSkipEntry;
import f9.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class VideoSkipDao {
    private static volatile VideoSkipDao instance;

    public synchronized void deleteSkipVideo(VideoSkipEntry videoSkipEntry) {
        DBHelper.getInstance().getWritableDatabase().delete("video_skip", "id='" + videoSkipEntry.getId() + "'", new String[0]);
    }

    public synchronized void deleteSkipVideoById(int i) {
        DBHelper.getInstance().getWritableDatabase().delete("video_skip", "id='" + i + "'", new String[0]);
    }

    public synchronized long insertSkipVideo(VideoSkipEntry videoSkipEntry) {
        Exception e;
        if (videoSkipEntry == null) {
            return 0L;
        }
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = writableDatabase.rawQuery("select * from video_skip where id='" + videoSkipEntry.getId() + "'", new String[0]);
            if (cursorRawQuery.getCount() > 0) {
                deleteSkipVideo(videoSkipEntry);
            }
            try {
                cursorRawQuery.close();
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (Exception unused) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(videoSkipEntry.getId()));
        contentValues.put("progress_head", Integer.valueOf(videoSkipEntry.getProgress_head()));
        contentValues.put("progress_end", Integer.valueOf(videoSkipEntry.getProgress_end()));
        return writableDatabase.insertWithOnConflict("video_skip", "id", contentValues, 5);
    }

    public synchronized boolean isExist(int i) {
        Exception e;
        try {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_skip where id='" + i + "'", new String[0]);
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

    public synchronized ArrayList<VideoSkipEntry> queryItemSkipVideo(int i) {
        ArrayList<VideoSkipEntry> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_skip where id='" + i + "'", new String[0]);
            if (cursorRawQuery.moveToFirst()) {
                int columnIndex = cursorRawQuery.getColumnIndex("id");
                int columnIndex2 = cursorRawQuery.getColumnIndex("progress_head");
                int columnIndex3 = cursorRawQuery.getColumnIndex("progress_end");
                do {
                    VideoSkipEntry videoSkipEntry = new VideoSkipEntry();
                    videoSkipEntry.setId(cursorRawQuery.getInt(columnIndex));
                    videoSkipEntry.setProgress_head(cursorRawQuery.getInt(columnIndex2));
                    videoSkipEntry.setProgress_end(cursorRawQuery.getInt(columnIndex3));
                    arrayList.add(videoSkipEntry);
                } while (cursorRawQuery.moveToNext());
            }
            try {
                cursorRawQuery.close();
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (Exception unused) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
        return arrayList;
    }

    public static VideoSkipDao getInstance() {
        if (instance == null) {
            synchronized (VideoSkipDao.class) {
                if (instance == null) {
                    instance = new VideoSkipDao();
                }
            }
        }
        return instance;
    }

    private VideoSkipDao() {
    }

    public void clearAll() {
        DBHelper.getInstance().getWritableDatabase().delete("video_skip", "", new String[0]);
    }
}
