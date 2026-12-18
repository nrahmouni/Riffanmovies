package com.mgs.carparking.db;

import ak.g;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class VideoDownloadDao {
    private static volatile VideoDownloadDao instance;

    public synchronized void deleteHistory(VideoDownloadEntity videoDownloadEntity) {
        DBHelper.getInstance().getWritableDatabase().delete(VideoDownloadEntity.TABLE_NAME, "streamid='" + videoDownloadEntity.getStreamid() + "'", new String[0]);
    }

    public synchronized long insertHistory(VideoDownloadEntity videoDownloadEntity) {
        Exception e;
        if (videoDownloadEntity == null) {
            return 0L;
        }
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = writableDatabase.rawQuery("select * from video_download where streamid='" + videoDownloadEntity.getStreamid() + "'", new String[0]);
            if (cursorRawQuery.getCount() > 0) {
                g.b("数据已存在");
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
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(videoDownloadEntity.getId()));
        contentValues.put("name", videoDownloadEntity.getName());
        contentValues.put(VideoDownloadEntity.LAST_NAME, videoDownloadEntity.getLastName());
        contentValues.put(VideoDownloadEntity.COVER_URL, videoDownloadEntity.getCoverUrl());
        contentValues.put(VideoDownloadEntity.VIDEO_TYPE, Integer.valueOf(videoDownloadEntity.getVideoType()));
        contentValues.put(VideoDownloadEntity.UPDATE_TIME, Long.valueOf(videoDownloadEntity.getUpdateTime()));
        contentValues.put("url", videoDownloadEntity.getUrl());
        contentValues.put("complete", Integer.valueOf(videoDownloadEntity.getComplete()));
        contentValues.put(VideoDownloadEntity.SIZE, Long.valueOf(videoDownloadEntity.getSize()));
        contentValues.put(VideoDownloadEntity.COMPLETE_NAME, videoDownloadEntity.getComplete_name());
        contentValues.put(VideoDownloadEntity.STREAMID, videoDownloadEntity.getStreamid());
        contentValues.put(VideoDownloadEntity.STATUS, Integer.valueOf(videoDownloadEntity.getStatus()));
        contentValues.put(VideoDownloadEntity.ORGINAL_URL, videoDownloadEntity.getOrginal_url());
        contentValues.put(VideoDownloadEntity.COLLECTION, Integer.valueOf(videoDownloadEntity.getCollection()));
        contentValues.put(VideoDownloadEntity.DOWN_URL, videoDownloadEntity.getDown_url());
        contentValues.put(VideoDownloadEntity.VIDEO_POSITION, Integer.valueOf(videoDownloadEntity.getVideo_position()));
        contentValues.put(VideoDownloadEntity.AUDIO_TYPE, Integer.valueOf(videoDownloadEntity.getAudio_type()));
        return writableDatabase.insertWithOnConflict(VideoDownloadEntity.TABLE_NAME, "name", contentValues, 5);
    }

    public synchronized ArrayList<VideoDownloadEntity> queryHistory() {
        Exception e;
        ArrayList<VideoDownloadEntity> arrayList;
        Exception exc;
        ArrayList<VideoDownloadEntity> arrayList2 = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_download order by updateTime desc", new String[0]);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        int columnIndex = cursorRawQuery.getColumnIndex("id");
                        int columnIndex2 = cursorRawQuery.getColumnIndex("name");
                        int columnIndex3 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.LAST_NAME);
                        int columnIndex4 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.COVER_URL);
                        int columnIndex5 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.VIDEO_TYPE);
                        int columnIndex6 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.UPDATE_TIME);
                        int columnIndex7 = cursorRawQuery.getColumnIndex("url");
                        int columnIndex8 = cursorRawQuery.getColumnIndex("complete");
                        int columnIndex9 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.SIZE);
                        int columnIndex10 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.COMPLETE_NAME);
                        int columnIndex11 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.STREAMID);
                        int columnIndex12 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.STATUS);
                        int columnIndex13 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.ORGINAL_URL);
                        int columnIndex14 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.COLLECTION);
                        ArrayList<VideoDownloadEntity> arrayList3 = arrayList2;
                        try {
                            int columnIndex15 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.DOWN_URL);
                            int columnIndex16 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.VIDEO_POSITION);
                            int columnIndex17 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.AUDIO_TYPE);
                            while (true) {
                                VideoDownloadEntity videoDownloadEntity = new VideoDownloadEntity();
                                int i = columnIndex14;
                                videoDownloadEntity.setId(cursorRawQuery.getInt(columnIndex));
                                videoDownloadEntity.setName(cursorRawQuery.getString(columnIndex2));
                                videoDownloadEntity.setLastName(cursorRawQuery.getString(columnIndex3));
                                videoDownloadEntity.setCoverUrl(cursorRawQuery.getString(columnIndex4));
                                videoDownloadEntity.setVideoType(cursorRawQuery.getInt(columnIndex5));
                                int i2 = columnIndex2;
                                int i3 = columnIndex3;
                                videoDownloadEntity.setUpdateTime(cursorRawQuery.getLong(columnIndex6));
                                videoDownloadEntity.setUrl(cursorRawQuery.getString(columnIndex7));
                                videoDownloadEntity.setComplete(cursorRawQuery.getInt(columnIndex8));
                                videoDownloadEntity.setSize(cursorRawQuery.getLong(columnIndex9));
                                videoDownloadEntity.setComplete_name(cursorRawQuery.getString(columnIndex10));
                                videoDownloadEntity.setStreamid(cursorRawQuery.getString(columnIndex11));
                                videoDownloadEntity.setStatus(cursorRawQuery.getInt(columnIndex12));
                                videoDownloadEntity.setOrginal_url(cursorRawQuery.getString(columnIndex13));
                                videoDownloadEntity.setCollection(cursorRawQuery.getInt(i));
                                int i4 = columnIndex15;
                                int i5 = columnIndex;
                                videoDownloadEntity.setDown_url(cursorRawQuery.getString(i4));
                                int i6 = columnIndex16;
                                videoDownloadEntity.setVideo_position(cursorRawQuery.getInt(i6));
                                columnIndex16 = i6;
                                int i7 = columnIndex17;
                                videoDownloadEntity.setAudio_type(cursorRawQuery.getInt(i7));
                                columnIndex17 = i7;
                                arrayList = arrayList3;
                                try {
                                    arrayList.add(videoDownloadEntity);
                                    if (!cursorRawQuery.moveToNext()) {
                                        break;
                                    }
                                    arrayList3 = arrayList;
                                    columnIndex2 = i2;
                                    columnIndex = i5;
                                    columnIndex14 = i;
                                    columnIndex15 = i4;
                                    columnIndex3 = i3;
                                } catch (Exception e2) {
                                    e = e2;
                                    g.b("获取搜索历史数据库失败 >>> " + Log.getStackTraceString(e));
                                    if (cursorRawQuery != null) {
                                        try {
                                            cursorRawQuery.close();
                                        } catch (Exception e3) {
                                            exc = e3;
                                            exc.printStackTrace();
                                        }
                                    }
                                }
                            }
                            cursorRawQuery.close();
                        } catch (Exception e4) {
                            e = e4;
                            arrayList = arrayList3;
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    cursorRawQuery.close();
                } catch (Exception e5) {
                    exc = e5;
                    exc.printStackTrace();
                }
            } catch (Exception e6) {
                e = e6;
                arrayList = arrayList2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                cursorRawQuery.close();
                throw th;
            } catch (Exception e7) {
                e7.printStackTrace();
                throw th;
            }
        }
        return arrayList;
    }

    public synchronized ArrayList<VideoDownloadEntity> queryItemHistory(int i) {
        Exception e;
        ArrayList<VideoDownloadEntity> arrayList;
        Exception exc;
        ArrayList<VideoDownloadEntity> arrayList2 = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from video_download where id='" + i + "'", new String[0]);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        int columnIndex = cursorRawQuery.getColumnIndex("id");
                        int columnIndex2 = cursorRawQuery.getColumnIndex("name");
                        int columnIndex3 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.LAST_NAME);
                        int columnIndex4 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.COVER_URL);
                        int columnIndex5 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.VIDEO_TYPE);
                        int columnIndex6 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.UPDATE_TIME);
                        int columnIndex7 = cursorRawQuery.getColumnIndex("url");
                        int columnIndex8 = cursorRawQuery.getColumnIndex("complete");
                        int columnIndex9 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.SIZE);
                        int columnIndex10 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.COMPLETE_NAME);
                        int columnIndex11 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.STREAMID);
                        int columnIndex12 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.STATUS);
                        int columnIndex13 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.ORGINAL_URL);
                        int columnIndex14 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.COLLECTION);
                        ArrayList<VideoDownloadEntity> arrayList3 = arrayList2;
                        try {
                            int columnIndex15 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.DOWN_URL);
                            int columnIndex16 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.VIDEO_POSITION);
                            int columnIndex17 = cursorRawQuery.getColumnIndex(VideoDownloadEntity.AUDIO_TYPE);
                            while (true) {
                                VideoDownloadEntity videoDownloadEntity = new VideoDownloadEntity();
                                int i2 = columnIndex14;
                                videoDownloadEntity.setId(cursorRawQuery.getInt(columnIndex));
                                videoDownloadEntity.setName(cursorRawQuery.getString(columnIndex2));
                                videoDownloadEntity.setLastName(cursorRawQuery.getString(columnIndex3));
                                videoDownloadEntity.setCoverUrl(cursorRawQuery.getString(columnIndex4));
                                videoDownloadEntity.setVideoType(cursorRawQuery.getInt(columnIndex5));
                                int i3 = columnIndex2;
                                int i4 = columnIndex3;
                                videoDownloadEntity.setUpdateTime(cursorRawQuery.getLong(columnIndex6));
                                videoDownloadEntity.setUrl(cursorRawQuery.getString(columnIndex7));
                                videoDownloadEntity.setComplete(cursorRawQuery.getInt(columnIndex8));
                                videoDownloadEntity.setSize(cursorRawQuery.getLong(columnIndex9));
                                videoDownloadEntity.setComplete_name(cursorRawQuery.getString(columnIndex10));
                                videoDownloadEntity.setStreamid(cursorRawQuery.getString(columnIndex11));
                                videoDownloadEntity.setStatus(cursorRawQuery.getInt(columnIndex12));
                                videoDownloadEntity.setOrginal_url(cursorRawQuery.getString(columnIndex13));
                                videoDownloadEntity.setCollection(cursorRawQuery.getInt(i2));
                                int i5 = columnIndex15;
                                int i6 = columnIndex;
                                videoDownloadEntity.setDown_url(cursorRawQuery.getString(i5));
                                int i7 = columnIndex16;
                                videoDownloadEntity.setVideo_position(cursorRawQuery.getInt(i7));
                                columnIndex16 = i7;
                                int i8 = columnIndex17;
                                videoDownloadEntity.setAudio_type(cursorRawQuery.getInt(i8));
                                columnIndex17 = i8;
                                arrayList = arrayList3;
                                try {
                                    arrayList.add(videoDownloadEntity);
                                    if (!cursorRawQuery.moveToNext()) {
                                        break;
                                    }
                                    columnIndex = i6;
                                    arrayList3 = arrayList;
                                    columnIndex15 = i5;
                                    columnIndex2 = i3;
                                    columnIndex14 = i2;
                                    columnIndex3 = i4;
                                } catch (Exception e2) {
                                    e = e2;
                                    g.b("获取下载数据库失败 >>> " + Log.getStackTraceString(e));
                                    if (cursorRawQuery != null) {
                                        try {
                                            cursorRawQuery.close();
                                        } catch (Exception e3) {
                                            exc = e3;
                                            exc.printStackTrace();
                                        }
                                    }
                                }
                            }
                            cursorRawQuery.close();
                        } catch (Exception e4) {
                            e = e4;
                            arrayList = arrayList3;
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    cursorRawQuery.close();
                } catch (Exception e5) {
                    exc = e5;
                    exc.printStackTrace();
                }
            } catch (Exception e6) {
                e = e6;
                arrayList = arrayList2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery == null) {
                throw th;
            }
            try {
                cursorRawQuery.close();
                throw th;
            } catch (Exception e7) {
                e7.printStackTrace();
                throw th;
            }
        }
        return arrayList;
    }

    public synchronized void updateHistory(int i, String str, long j) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("complete", Integer.valueOf(i));
        contentValues.put(VideoDownloadEntity.SIZE, Long.valueOf(j));
        writableDatabase.update(VideoDownloadEntity.TABLE_NAME, contentValues, "streamid='" + str + "'", null);
    }

    public static VideoDownloadDao getInstance() {
        if (instance == null) {
            synchronized (VideoDownloadDao.class) {
                if (instance == null) {
                    instance = new VideoDownloadDao();
                }
            }
        }
        return instance;
    }

    private VideoDownloadDao() {
    }

    public void clearHistory() {
        DBHelper.getInstance().getWritableDatabase().delete(VideoDownloadEntity.TABLE_NAME, "", new String[0]);
    }

    public synchronized void deleteHistory(String str) {
        DBHelper.getInstance().getWritableDatabase().delete(VideoDownloadEntity.TABLE_NAME, "streamid='" + str + "'", new String[0]);
    }
}
