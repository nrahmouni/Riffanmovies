package com.mgs.carparking.db;

import ak.r;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mgs.carparking.dbtable.AdNumShowEntry;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class DBHelper extends SQLiteOpenHelper {
    private static volatile DBHelper instance;

    private DBHelper(Context context) {
        this(context, "social_video_FREE.db", null, 35);
    }

    private DBHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }

    public static DBHelper getInstance() {
        if (instance == null) {
            synchronized (DBHelper.class) {
                if (instance == null) {
                    instance = new DBHelper(r.a());
                }
            }
        }
        return instance;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        TableHelper.createTablesByClasses(sQLiteDatabase, DBConstant.DB_CLASSES);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        switch (i) {
            case 25:
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "playMobNum", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "playMobInfo", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "downloadMobNum", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "rotationMobNum", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "splashMobNum", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.AUDIOTYPE, 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoDownloadEntity.class, "audio_type", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "interstitialHomeIndex3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "bannerVideoPauseIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxBannerVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "bannerMoreIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxBannerMore", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "floatViewAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxFloatViewAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "rankBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxRankBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "searchBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxSearchBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "openSetInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "clingRewardAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.SUBTITLETYPE, 0);
                break;
            case 26:
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.AUDIOTYPE, 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoDownloadEntity.class, "audio_type", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "interstitialHomeIndex3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "bannerVideoPauseIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxBannerVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "bannerMoreIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxBannerMore", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "floatViewAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxFloatViewAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "rankBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxRankBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "searchBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxSearchBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "openSetInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "clingRewardAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.SUBTITLETYPE, 0);
                break;
            case 28:
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "interstitialHomeIndex3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "bannerVideoPauseIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxBannerVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "bannerMoreIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxBannerMore", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "floatViewAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxFloatViewAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "rankBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxRankBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "searchBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxSearchBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "openSetInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "clingRewardAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.SUBTITLETYPE, 0);
                break;
            case 30:
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "rankBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxRankBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "searchBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxSearchBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "openSetInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "clingRewardAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.SUBTITLETYPE, 0);
                break;
            case 31:
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "searchBannerAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxSearchBannerAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "openSetInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "clingRewardAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.SUBTITLETYPE, 0);
                break;
            case 32:
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "openSetInterstitialHome3", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetVideoPause", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "clingRewardAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.SUBTITLETYPE, 0);
                break;
            case 33:
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "wxClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "clingRewardAdIndex", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, AdNumShowEntry.class, "osetClingRewardAd", 0);
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.SUBTITLETYPE, 0);
                break;
            case 34:
                TableHelper.addColumnInteger(sQLiteDatabase, VideoLookHistoryEntry.class, VideoLookHistoryEntry.SUBTITLETYPE, 0);
                break;
        }
    }
}
