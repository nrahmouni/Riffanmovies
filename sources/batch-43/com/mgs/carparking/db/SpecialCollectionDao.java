package com.mgs.carparking.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.SpecialCollectionEntry;
import com.mgs.carparking.dbtable.VideoStayTimeEntry;
import f9.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class SpecialCollectionDao {
    private static volatile SpecialCollectionDao instance;

    public synchronized void delete(SpecialCollectionEntry specialCollectionEntry) {
        DBHelper.getInstance().getWritableDatabase().delete("special_collection", "id='" + specialCollectionEntry.getId() + "'", new String[0]);
    }

    public synchronized void deleteById(int i) {
        DBHelper.getInstance().getWritableDatabase().delete("special_collection", "id='" + i + "'", new String[0]);
    }

    public synchronized long insert(SpecialCollectionEntry specialCollectionEntry) {
        if (specialCollectionEntry == null) {
            return 0L;
        }
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(specialCollectionEntry.getId()));
        contentValues.put(VideoStayTimeEntry.NAME, specialCollectionEntry.getName());
        contentValues.put("icon", specialCollectionEntry.getIcon());
        contentValues.put("content", specialCollectionEntry.getContent());
        return writableDatabase.insertWithOnConflict("special_collection", "id", contentValues, 5);
    }

    public synchronized boolean isExist(int i) {
        Exception e2;
        try {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from special_collection where id='" + i + "'", new String[0]);
                if (cursorRawQuery.getCount() > 0) {
                    b.c("数据已存在");
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    return true;
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e6) {
                    e2 = e6;
                    e2.printStackTrace();
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e7) {
                        e2 = e7;
                        e2.printStackTrace();
                    }
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e8) {
                        e8.printStackTrace();
                    }
                }
                throw th;
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized ArrayList<SpecialCollectionEntry> query() {
        ArrayList<SpecialCollectionEntry> arrayList;
        Exception e2;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from special_collection order by id desc", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex("id");
                    int columnIndex2 = cursorRawQuery.getColumnIndex(VideoStayTimeEntry.NAME);
                    int columnIndex3 = cursorRawQuery.getColumnIndex("content");
                    int columnIndex4 = cursorRawQuery.getColumnIndex("icon");
                    do {
                        SpecialCollectionEntry specialCollectionEntry = new SpecialCollectionEntry();
                        specialCollectionEntry.setId(cursorRawQuery.getInt(columnIndex));
                        specialCollectionEntry.setName(cursorRawQuery.getString(columnIndex2));
                        specialCollectionEntry.setContent(cursorRawQuery.getString(columnIndex3));
                        specialCollectionEntry.setIcon(cursorRawQuery.getString(columnIndex4));
                        arrayList.add(specialCollectionEntry);
                    } while (cursorRawQuery.moveToNext());
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e4) {
                    e2 = e4;
                    e2.printStackTrace();
                }
            } catch (Exception e6) {
                b.c("获取收藏影片数据库失败 >>> " + Log.getStackTraceString(e6));
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e7) {
                        e2 = e7;
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
            }
            throw th;
        }
        return arrayList;
    }

    public synchronized ArrayList<SpecialCollectionEntry> queryItemHistory(int i) {
        ArrayList<SpecialCollectionEntry> arrayList;
        Exception e2;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from special_collection where id='" + i + "'", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex("id");
                    int columnIndex2 = cursorRawQuery.getColumnIndex(VideoStayTimeEntry.NAME);
                    int columnIndex3 = cursorRawQuery.getColumnIndex("content");
                    int columnIndex4 = cursorRawQuery.getColumnIndex("icon");
                    do {
                        SpecialCollectionEntry specialCollectionEntry = new SpecialCollectionEntry();
                        specialCollectionEntry.setId(cursorRawQuery.getInt(columnIndex));
                        specialCollectionEntry.setName(cursorRawQuery.getString(columnIndex2));
                        specialCollectionEntry.setContent(cursorRawQuery.getString(columnIndex3));
                        specialCollectionEntry.setIcon(cursorRawQuery.getString(columnIndex4));
                        arrayList.add(specialCollectionEntry);
                    } while (cursorRawQuery.moveToNext());
                }
                try {
                    cursorRawQuery.close();
                } catch (Exception e4) {
                    e2 = e4;
                    e2.printStackTrace();
                }
            } catch (Exception e6) {
                b.c("获取收藏数据库失败 >>> " + Log.getStackTraceString(e6));
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e7) {
                        e2 = e7;
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
            }
            throw th;
        }
        return arrayList;
    }

    public static SpecialCollectionDao getInstance() {
        if (instance == null) {
            synchronized (SpecialCollectionDao.class) {
                if (instance == null) {
                    instance = new SpecialCollectionDao();
                }
            }
        }
        return instance;
    }

    private SpecialCollectionDao() {
    }

    public void clearHistory() {
        DBHelper.getInstance().getWritableDatabase().delete("special_collection", "", new String[0]);
    }
}
