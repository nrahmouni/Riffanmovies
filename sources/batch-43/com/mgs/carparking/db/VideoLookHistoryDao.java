package com.mgs.carparking.db;

import ak.g;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.dbtable.VideoStayTimeEntry;
import com.safedk.android.analytics.brandsafety.ImpressionLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class VideoLookHistoryDao {
    private static volatile VideoLookHistoryDao instance;

    public synchronized void deleteHistory(VideoLookHistoryEntry videoLookHistoryEntry) {
        DBHelper.getInstance().getWritableDatabase().delete("video_history", "id='" + videoLookHistoryEntry.getId() + "'", new String[0]);
    }

    public synchronized long insertHistory(VideoLookHistoryEntry videoLookHistoryEntry) {
        Exception e2;
        if (videoLookHistoryEntry == null) {
            return 0L;
        }
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        Cursor cursor = null;
        try {
            Cursor cursorRawQuery = writableDatabase.rawQuery("select * from video_history where id='" + videoLookHistoryEntry.getId() + "'", new String[0]);
            if (cursorRawQuery.getCount() > 0) {
                deleteHistory(videoLookHistoryEntry);
            } else {
                ArrayList<VideoLookHistoryEntry> arrayListQueryHistory = queryHistory();
                if (arrayListQueryHistory != null && arrayListQueryHistory.size() == 50) {
                    deleteHistory(arrayListQueryHistory.get(49));
                }
            }
            try {
                cursorRawQuery.close();
            } catch (Exception e4) {
                e2 = e4;
                e2.printStackTrace();
            }
        } catch (Exception unused) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception e6) {
                    e2 = e6;
                    e2.printStackTrace();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(videoLookHistoryEntry.getId()));
        contentValues.put(VideoStayTimeEntry.NAME, videoLookHistoryEntry.getName());
        contentValues.put("coverUrl", videoLookHistoryEntry.getCoverUrl());
        contentValues.put("videoType", Integer.valueOf(videoLookHistoryEntry.getVideoType()));
        contentValues.put("videoDesc", videoLookHistoryEntry.getVideoDesc());
        contentValues.put("updateTime", Long.valueOf(videoLookHistoryEntry.getUpdateTime()));
        contentValues.put(ImpressionLog.D, videoLookHistoryEntry.getUrl());
        contentValues.put("current", Integer.valueOf(videoLookHistoryEntry.getCurrent()));
        contentValues.put("contentPosition", Long.valueOf(videoLookHistoryEntry.getContentPosition()));
        contentValues.put(VideoStayTimeEntry.DURATION, Long.valueOf(videoLookHistoryEntry.getDuration()));
        contentValues.put("is_not_share", Integer.valueOf(videoLookHistoryEntry.is_not_share()));
        contentValues.put("collection", Integer.valueOf(videoLookHistoryEntry.getCollection()));
        contentValues.put("audiotype", videoLookHistoryEntry.getAudiotype());
        contentValues.put("subtitletype", videoLookHistoryEntry.getSubtitletype());
        return writableDatabase.insertWithOnConflict("video_history", VideoStayTimeEntry.NAME, contentValues, 5);
    }

    public synchronized ArrayList<VideoLookHistoryEntry> queryHistory() {
        Exception e2;
        ArrayList<VideoLookHistoryEntry> arrayList;
        Exception exc;
        ArrayList<VideoLookHistoryEntry> arrayList2 = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_history order by updateTime desc", new String[0]);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        int columnIndex = cursorRawQuery.getColumnIndex("id");
                        int columnIndex2 = cursorRawQuery.getColumnIndex(VideoStayTimeEntry.NAME);
                        int columnIndex3 = cursorRawQuery.getColumnIndex("coverUrl");
                        int columnIndex4 = cursorRawQuery.getColumnIndex("videoType");
                        int columnIndex5 = cursorRawQuery.getColumnIndex("videoDesc");
                        int columnIndex6 = cursorRawQuery.getColumnIndex("updateTime");
                        int columnIndex7 = cursorRawQuery.getColumnIndex(ImpressionLog.D);
                        int columnIndex8 = cursorRawQuery.getColumnIndex("current");
                        int columnIndex9 = cursorRawQuery.getColumnIndex("contentPosition");
                        int columnIndex10 = cursorRawQuery.getColumnIndex(VideoStayTimeEntry.DURATION);
                        int columnIndex11 = cursorRawQuery.getColumnIndex("is_not_share");
                        int columnIndex12 = cursorRawQuery.getColumnIndex("collection");
                        int columnIndex13 = cursorRawQuery.getColumnIndex("audiotype");
                        int columnIndex14 = cursorRawQuery.getColumnIndex("subtitletype");
                        ArrayList<VideoLookHistoryEntry> arrayList3 = arrayList2;
                        while (true) {
                            try {
                                VideoLookHistoryEntry videoLookHistoryEntry = new VideoLookHistoryEntry();
                                int i = columnIndex14;
                                videoLookHistoryEntry.setId(cursorRawQuery.getInt(columnIndex));
                                videoLookHistoryEntry.setName(cursorRawQuery.getString(columnIndex2));
                                videoLookHistoryEntry.setCoverUrl(cursorRawQuery.getString(columnIndex3));
                                videoLookHistoryEntry.setVideoType(cursorRawQuery.getInt(columnIndex4));
                                videoLookHistoryEntry.setVideoDesc(cursorRawQuery.getString(columnIndex5));
                                int i2 = columnIndex2;
                                int i3 = columnIndex3;
                                videoLookHistoryEntry.setUpdateTime(cursorRawQuery.getLong(columnIndex6));
                                videoLookHistoryEntry.setUrl(cursorRawQuery.getString(columnIndex7));
                                videoLookHistoryEntry.setCurrent(cursorRawQuery.getInt(columnIndex8));
                                videoLookHistoryEntry.setContentPosition(cursorRawQuery.getLong(columnIndex9));
                                videoLookHistoryEntry.setDuration(cursorRawQuery.getLong(columnIndex10));
                                videoLookHistoryEntry.set_not_share(cursorRawQuery.getInt(columnIndex11));
                                videoLookHistoryEntry.setCollection(cursorRawQuery.getInt(columnIndex12));
                                videoLookHistoryEntry.setAudiotype(cursorRawQuery.getString(columnIndex13));
                                videoLookHistoryEntry.setSubtitletype(cursorRawQuery.getString(i));
                                arrayList = arrayList3;
                                try {
                                    arrayList.add(videoLookHistoryEntry);
                                    if (!cursorRawQuery.moveToNext()) {
                                        break;
                                    }
                                    arrayList3 = arrayList;
                                    columnIndex3 = i3;
                                    columnIndex14 = i;
                                    columnIndex2 = i2;
                                } catch (Exception e4) {
                                    e2 = e4;
                                    g.b("获取搜索历史数据库失败 >>> " + Log.getStackTraceString(e2));
                                    if (cursorRawQuery != null) {
                                        try {
                                            cursorRawQuery.close();
                                        } catch (Exception e6) {
                                            exc = e6;
                                            exc.printStackTrace();
                                        }
                                    }
                                }
                            } catch (Exception e7) {
                                e2 = e7;
                                arrayList = arrayList3;
                            }
                        }
                        cursorRawQuery.close();
                    } else {
                        arrayList = arrayList2;
                    }
                    cursorRawQuery.close();
                } catch (Exception e8) {
                    exc = e8;
                    exc.printStackTrace();
                }
            } catch (Exception e10) {
                e2 = e10;
                arrayList = arrayList2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery == null) {
                throw th;
            }
            try {
                cursorRawQuery.close();
                throw th;
            } catch (Exception e11) {
                e11.printStackTrace();
                throw th;
            }
        }
        return arrayList;
    }

    public synchronized ArrayList<VideoLookHistoryEntry> queryItemHistory(int i) {
        Exception e2;
        ArrayList<VideoLookHistoryEntry> arrayList;
        Exception exc;
        try {
            ArrayList<VideoLookHistoryEntry> arrayList2 = new ArrayList<>();
            Cursor cursorRawQuery = null;
            try {
                try {
                    cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_history where id='" + i + "'", new String[0]);
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            int columnIndex = cursorRawQuery.getColumnIndex("id");
                            int columnIndex2 = cursorRawQuery.getColumnIndex(VideoStayTimeEntry.NAME);
                            int columnIndex3 = cursorRawQuery.getColumnIndex("coverUrl");
                            int columnIndex4 = cursorRawQuery.getColumnIndex("videoType");
                            int columnIndex5 = cursorRawQuery.getColumnIndex("videoDesc");
                            int columnIndex6 = cursorRawQuery.getColumnIndex("updateTime");
                            int columnIndex7 = cursorRawQuery.getColumnIndex(ImpressionLog.D);
                            int columnIndex8 = cursorRawQuery.getColumnIndex("current");
                            int columnIndex9 = cursorRawQuery.getColumnIndex("contentPosition");
                            int columnIndex10 = cursorRawQuery.getColumnIndex(VideoStayTimeEntry.DURATION);
                            int columnIndex11 = cursorRawQuery.getColumnIndex("is_not_share");
                            int columnIndex12 = cursorRawQuery.getColumnIndex("collection");
                            int columnIndex13 = cursorRawQuery.getColumnIndex("audiotype");
                            int columnIndex14 = cursorRawQuery.getColumnIndex("subtitletype");
                            ArrayList<VideoLookHistoryEntry> arrayList3 = arrayList2;
                            while (true) {
                                try {
                                    VideoLookHistoryEntry videoLookHistoryEntry = new VideoLookHistoryEntry();
                                    int i2 = columnIndex14;
                                    videoLookHistoryEntry.setId(cursorRawQuery.getInt(columnIndex));
                                    videoLookHistoryEntry.setName(cursorRawQuery.getString(columnIndex2));
                                    videoLookHistoryEntry.setCoverUrl(cursorRawQuery.getString(columnIndex3));
                                    videoLookHistoryEntry.setVideoType(cursorRawQuery.getInt(columnIndex4));
                                    videoLookHistoryEntry.setVideoDesc(cursorRawQuery.getString(columnIndex5));
                                    int i3 = columnIndex2;
                                    int i5 = columnIndex3;
                                    videoLookHistoryEntry.setUpdateTime(cursorRawQuery.getLong(columnIndex6));
                                    videoLookHistoryEntry.setUrl(cursorRawQuery.getString(columnIndex7));
                                    videoLookHistoryEntry.setCurrent(cursorRawQuery.getInt(columnIndex8));
                                    videoLookHistoryEntry.setContentPosition(cursorRawQuery.getLong(columnIndex9));
                                    videoLookHistoryEntry.setDuration(cursorRawQuery.getLong(columnIndex10));
                                    videoLookHistoryEntry.set_not_share(cursorRawQuery.getInt(columnIndex11));
                                    videoLookHistoryEntry.setCollection(cursorRawQuery.getInt(columnIndex12));
                                    videoLookHistoryEntry.setAudiotype(cursorRawQuery.getString(columnIndex13));
                                    videoLookHistoryEntry.setSubtitletype(cursorRawQuery.getString(i2));
                                    arrayList = arrayList3;
                                    try {
                                        arrayList.add(videoLookHistoryEntry);
                                        if (!cursorRawQuery.moveToNext()) {
                                            break;
                                        }
                                        arrayList3 = arrayList;
                                        columnIndex3 = i5;
                                        columnIndex14 = i2;
                                        columnIndex2 = i3;
                                    } catch (Exception e4) {
                                        e2 = e4;
                                        g.b("获取搜索历史数据库失败 >>> " + Log.getStackTraceString(e2));
                                        if (cursorRawQuery != null) {
                                            try {
                                                cursorRawQuery.close();
                                            } catch (Exception e6) {
                                                exc = e6;
                                                exc.printStackTrace();
                                            }
                                        }
                                    }
                                } catch (Exception e7) {
                                    e2 = e7;
                                    arrayList = arrayList3;
                                }
                            }
                            cursorRawQuery.close();
                        } else {
                            arrayList = arrayList2;
                        }
                        cursorRawQuery.close();
                    } catch (Exception e8) {
                        exc = e8;
                        exc.printStackTrace();
                    }
                } catch (Throwable th) {
                    if (0 == 0) {
                        throw th;
                    }
                    try {
                        cursorRawQuery.close();
                        throw th;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        throw th;
                    }
                }
            } catch (Exception e11) {
                e2 = e11;
                arrayList = arrayList2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public synchronized void updateHistory(int i, int i2) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_not_share", Integer.valueOf(i));
        writableDatabase.update("video_history", contentValues, "id='" + i2 + "'", null);
    }

    public static VideoLookHistoryDao getInstance() {
        if (instance == null) {
            synchronized (VideoLookHistoryDao.class) {
                if (instance == null) {
                    instance = new VideoLookHistoryDao();
                }
            }
        }
        return instance;
    }

    private VideoLookHistoryDao() {
    }

    public void clearHistory() {
        DBHelper.getInstance().getWritableDatabase().delete("video_history", "", new String[0]);
    }
}
