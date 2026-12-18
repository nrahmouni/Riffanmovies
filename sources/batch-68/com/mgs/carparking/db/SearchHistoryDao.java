package com.mgs.carparking.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.SearchHistoryEntity;
import f9.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class SearchHistoryDao {
    private static volatile SearchHistoryDao instance;

    public synchronized void deleteHistory(SearchHistoryEntity searchHistoryEntity) {
        DBHelper.getInstance().getWritableDatabase().delete("VIDEO_SEARCH_HISTORY", "CONTENT='" + searchHistoryEntity.getContent() + "'", new String[0]);
    }

    public synchronized long insertHistory(SearchHistoryEntity searchHistoryEntity) {
        Exception e;
        if (searchHistoryEntity == null) {
            return 0L;
        }
        try {
            SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorRawQuery = writableDatabase.rawQuery("select * from VIDEO_SEARCH_HISTORY where CONTENT='" + searchHistoryEntity.getContent() + "'", new String[0]);
                    if (cursorRawQuery.getCount() > 0) {
                        b.c("数据已存在");
                        try {
                            cursorRawQuery.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        return 0L;
                    }
                    ArrayList<SearchHistoryEntity> arrayListQueryHistory = queryHistory();
                    if (arrayListQueryHistory != null && arrayListQueryHistory.size() == 10) {
                        deleteHistory(arrayListQueryHistory.get(0));
                    }
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("CONTENT", searchHistoryEntity.getContent());
                    contentValues.put("create_time", Long.valueOf(searchHistoryEntity.getCreateTime()));
                    return writableDatabase.insertWithOnConflict("VIDEO_SEARCH_HISTORY", "CONTENT", contentValues, 5);
                } catch (Exception e4) {
                    b.c("获取搜索历史数据库失败 >>> " + Log.getStackTraceString(e4));
                    if (0 != 0) {
                        try {
                            cursor.close();
                        } catch (Exception e5) {
                            e = e5;
                            e.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        cursor.close();
                    } catch (Exception e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized ArrayList<SearchHistoryEntity> queryHistory() {
        ArrayList<SearchHistoryEntity> arrayList;
        Exception e;
        arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from VIDEO_SEARCH_HISTORY order by create_time asc", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    int columnIndex = cursorRawQuery.getColumnIndex("CONTENT");
                    int columnIndex2 = cursorRawQuery.getColumnIndex("create_time");
                    do {
                        SearchHistoryEntity searchHistoryEntity = new SearchHistoryEntity();
                        searchHistoryEntity.setContent(cursorRawQuery.getString(columnIndex));
                        searchHistoryEntity.setCreateTime(columnIndex2);
                        arrayList.add(searchHistoryEntity);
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

    public static SearchHistoryDao getInstance() {
        if (instance == null) {
            synchronized (SearchHistoryDao.class) {
                if (instance == null) {
                    instance = new SearchHistoryDao();
                }
            }
        }
        return instance;
    }

    private SearchHistoryDao() {
    }

    public void clearHistory() {
        DBHelper.getInstance().getWritableDatabase().delete("VIDEO_SEARCH_HISTORY", "", new String[0]);
    }
}
