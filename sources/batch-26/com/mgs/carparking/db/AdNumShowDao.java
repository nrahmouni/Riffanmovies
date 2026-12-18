package com.mgs.carparking.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.mgs.carparking.dbtable.AdNumShowEntry;
import f9.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class AdNumShowDao {
    private static volatile AdNumShowDao mInstance;

    public synchronized boolean getAdStatus(int i) {
        boolean z;
        Cursor cursorQuery = null;
        boolean z2 = false;
        try {
            try {
                cursorQuery = DBHelper.getInstance().getWritableDatabase().query("ad_shownum", null, "id=?", new String[]{"1"}, null, null, null);
                loop0: while (true) {
                    z = false;
                    while (true) {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                try {
                                    break loop0;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            } else if (i == 1) {
                                if (cursorQuery.getInt(cursorQuery.getColumnIndex("csjRewardAd")) <= 0) {
                                    break;
                                }
                                z = true;
                            } else if (i == 2) {
                                if (cursorQuery.getInt(cursorQuery.getColumnIndex("gdtRewardAd")) <= 0) {
                                    break;
                                }
                                z = true;
                            } else if (i != 4) {
                                continue;
                            } else {
                                if (cursorQuery.getInt(cursorQuery.getColumnIndex("tdRewardAd")) <= 0) {
                                    break;
                                }
                                z = true;
                            }
                        } catch (Exception unused) {
                            z2 = z;
                            if (cursorQuery != null) {
                                try {
                                    cursorQuery.close();
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                            return z2;
                        }
                    }
                }
                cursorQuery.close();
                return z;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        cursorQuery.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
    }

    public synchronized int getNum(int i) {
        int i2;
        try {
            Cursor cursorQuery = null;
            try {
                cursorQuery = DBHelper.getInstance().getWritableDatabase().query("ad_shownum", null, "id=?", new String[]{"1"}, null, null, null);
                i2 = 0;
                while (cursorQuery.moveToNext()) {
                    if (i == 1) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("splashWxNum"));
                    } else if (i == 2) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("splashTdNum"));
                    } else if (i == 28) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("splashThirdNum"));
                    } else if (i == 83) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("splashMobNum"));
                    } else if (i == 3) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("rotationWxNum"));
                    } else if (i == 4) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("rotationTdNum"));
                    } else if (i == 14) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("rotationThirdNum"));
                    } else if (i == 84) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("rotationMobNum"));
                    } else if (i == 5) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("bannerWxNum"));
                    } else if (i == 6) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("bannerTdNum"));
                    } else if (i == 7) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playWxNum"));
                    } else if (i == 8) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playTdNum"));
                    } else if (i == 29) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playThirdNum"));
                    } else if (i == 80) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playMobNum"));
                    } else if (i == 9) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("downloadWxNum"));
                    } else if (i == 10) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("downloadTdNum"));
                    } else if (i == 30) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("downloadThirdNum"));
                    } else if (i == 82) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("downloadMobNum"));
                    } else if (i == 11) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("plaWxInfo"));
                    } else if (i == 12) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("plaTdInfo"));
                    } else if (i == 13) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playThirdInfo"));
                    } else if (i == 81) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playMobInfo"));
                    } else if (i == 15) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("updateWxNum"));
                    } else if (i == 16) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("updateTdNum"));
                    } else if (i == 85) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("updateAdSetNum"));
                    } else if (i == 17) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("searchWxInfo"));
                    } else if (i == 18) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("searchTdInfo"));
                    } else if (i == 19) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("searchThirdInfo"));
                    } else if (i == 51) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("plaWxCenter"));
                    } else if (i == 52) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("plaTdCenter"));
                    } else if (i == 53) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playThirdCenter"));
                    } else if (i == 71) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("csjInterstitialHome"));
                    } else if (i == 72) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("gdtInterstitialHome"));
                    } else if (i == 21) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("splashIndex"));
                    } else if (i == 22) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("rotationIndex"));
                    } else if (i == 23) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playIndex"));
                    } else if (i == 24) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("downloadIndex"));
                    } else if (i == 25) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playInfoIndex"));
                    } else if (i == 26) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("updateIndex"));
                    } else if (i == 27) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("searchIndex"));
                    } else if (i == 50) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("playCenterIndex"));
                    } else if (i == 70) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("interstitialHomeIndex"));
                    } else if (i == 90) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("interstitialHomeIndex3"));
                    } else if (i == 91) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("wxInterstitialHome3"));
                    } else if (i == 92) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("openSetInterstitialHome3"));
                    } else if (i == 95) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("bannerVideoPauseIndex"));
                    } else if (i == 96) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("wxBannerVideoPause"));
                    } else if (i == 97) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("osetVideoPause"));
                    } else if (i == 100) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("bannerMoreIndex"));
                    } else if (i == 101) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("wxBannerMore"));
                    } else if (i == 102) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("floatViewAdIndex"));
                    } else if (i == 103) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("wxFloatViewAd"));
                    } else if (i == 104) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("rankBannerAdIndex"));
                    } else if (i == 105) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("wxRankBannerAd"));
                    } else if (i == 106) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("searchBannerAdIndex"));
                    } else if (i == 107) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("wxSearchBannerAd"));
                    } else if (i == 108) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("clingRewardAdIndex"));
                    } else if (i == 109) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("wxClingRewardAd"));
                    } else if (i == 110) {
                        i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("osetClingRewardAd"));
                    }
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
                return 0;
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
        } catch (Throwable th2) {
            throw th2;
        }
        return i2;
    }

    public synchronized long insertHistory() {
        Exception e;
        try {
            SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = writableDatabase.rawQuery("select * from ad_shownum where id='1'", new String[0]);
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
            contentValues.put("id", (Integer) 1);
            return writableDatabase.insertWithOnConflict("ad_shownum", "id", contentValues, 5);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized ArrayList<AdNumShowEntry> queryHistory() {
        Exception e;
        ArrayList<AdNumShowEntry> arrayList;
        Exception exc;
        try {
            ArrayList<AdNumShowEntry> arrayList2 = new ArrayList<>();
            Cursor cursorRawQuery = null;
            try {
                try {
                    cursorRawQuery = DBHelper.getInstance().getWritableDatabase().rawQuery("select * from ad_shownum order by id desc", new String[0]);
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            int columnIndex = cursorRawQuery.getColumnIndex("id");
                            int columnIndex2 = cursorRawQuery.getColumnIndex("splashWxNum");
                            int columnIndex3 = cursorRawQuery.getColumnIndex("splashTdNum");
                            int columnIndex4 = cursorRawQuery.getColumnIndex("splashThirdNum");
                            int columnIndex5 = cursorRawQuery.getColumnIndex("splashMobNum");
                            int columnIndex6 = cursorRawQuery.getColumnIndex("rotationWxNum");
                            int columnIndex7 = cursorRawQuery.getColumnIndex("rotationTdNum");
                            int columnIndex8 = cursorRawQuery.getColumnIndex("rotationThirdNum");
                            int columnIndex9 = cursorRawQuery.getColumnIndex("rotationMobNum");
                            int columnIndex10 = cursorRawQuery.getColumnIndex("bannerWxNum");
                            int columnIndex11 = cursorRawQuery.getColumnIndex("bannerTdNum");
                            int columnIndex12 = cursorRawQuery.getColumnIndex("playWxNum");
                            int columnIndex13 = cursorRawQuery.getColumnIndex("playTdNum");
                            int columnIndex14 = cursorRawQuery.getColumnIndex("playThirdNum");
                            ArrayList<AdNumShowEntry> arrayList3 = arrayList2;
                            try {
                                int columnIndex15 = cursorRawQuery.getColumnIndex("playMobNum");
                                int columnIndex16 = cursorRawQuery.getColumnIndex("downloadWxNum");
                                int columnIndex17 = cursorRawQuery.getColumnIndex("downloadWxNum");
                                int columnIndex18 = cursorRawQuery.getColumnIndex("downloadThirdNum");
                                int columnIndex19 = cursorRawQuery.getColumnIndex("downloadMobNum");
                                int columnIndex20 = cursorRawQuery.getColumnIndex("plaWxInfo");
                                int columnIndex21 = cursorRawQuery.getColumnIndex("plaTdInfo");
                                int columnIndex22 = cursorRawQuery.getColumnIndex("playThirdInfo");
                                int columnIndex23 = cursorRawQuery.getColumnIndex("playMobInfo");
                                int columnIndex24 = cursorRawQuery.getColumnIndex("updateWxNum");
                                int columnIndex25 = cursorRawQuery.getColumnIndex("updateTdNum");
                                int columnIndex26 = cursorRawQuery.getColumnIndex("updateAdSetNum");
                                int columnIndex27 = cursorRawQuery.getColumnIndex("splashIndex");
                                int columnIndex28 = cursorRawQuery.getColumnIndex("rotationIndex");
                                int columnIndex29 = cursorRawQuery.getColumnIndex("playIndex");
                                int columnIndex30 = cursorRawQuery.getColumnIndex("downloadIndex");
                                int columnIndex31 = cursorRawQuery.getColumnIndex("playInfoIndex");
                                int columnIndex32 = cursorRawQuery.getColumnIndex("updateIndex");
                                int columnIndex33 = cursorRawQuery.getColumnIndex("interstitialHomeIndex3");
                                int columnIndex34 = cursorRawQuery.getColumnIndex("wxInterstitialHome3");
                                int columnIndex35 = cursorRawQuery.getColumnIndex("openSetInterstitialHome3");
                                int columnIndex36 = cursorRawQuery.getColumnIndex("bannerVideoPauseIndex");
                                int columnIndex37 = cursorRawQuery.getColumnIndex("wxBannerVideoPause");
                                int columnIndex38 = cursorRawQuery.getColumnIndex("osetVideoPause");
                                int columnIndex39 = cursorRawQuery.getColumnIndex("bannerMoreIndex");
                                int columnIndex40 = cursorRawQuery.getColumnIndex("wxBannerMore");
                                int columnIndex41 = cursorRawQuery.getColumnIndex("floatViewAdIndex");
                                int columnIndex42 = cursorRawQuery.getColumnIndex("wxFloatViewAd");
                                int columnIndex43 = cursorRawQuery.getColumnIndex("rankBannerAdIndex");
                                int columnIndex44 = cursorRawQuery.getColumnIndex("wxRankBannerAd");
                                int columnIndex45 = cursorRawQuery.getColumnIndex("searchBannerAdIndex");
                                int columnIndex46 = cursorRawQuery.getColumnIndex("wxSearchBannerAd");
                                int columnIndex47 = cursorRawQuery.getColumnIndex("clingRewardAdIndex");
                                int columnIndex48 = cursorRawQuery.getColumnIndex("wxClingRewardAd");
                                int columnIndex49 = cursorRawQuery.getColumnIndex("osetClingRewardAd");
                                while (true) {
                                    AdNumShowEntry adNumShowEntry = new AdNumShowEntry();
                                    adNumShowEntry.setId(cursorRawQuery.getInt(columnIndex));
                                    adNumShowEntry.setSplashWxNum(cursorRawQuery.getInt(columnIndex2));
                                    adNumShowEntry.setSplashTdNum(cursorRawQuery.getInt(columnIndex3));
                                    adNumShowEntry.setSplashThirdNum(cursorRawQuery.getInt(columnIndex4));
                                    adNumShowEntry.setSplashMobNum(cursorRawQuery.getInt(columnIndex5));
                                    adNumShowEntry.setRotationWxNum(cursorRawQuery.getInt(columnIndex6));
                                    adNumShowEntry.setRotationTdNum(cursorRawQuery.getInt(columnIndex7));
                                    adNumShowEntry.setRotationThirdNum(cursorRawQuery.getInt(columnIndex8));
                                    adNumShowEntry.setRotationMobNum(cursorRawQuery.getInt(columnIndex9));
                                    adNumShowEntry.setBannerWxNum(cursorRawQuery.getInt(columnIndex10));
                                    adNumShowEntry.setBannerTdNum(cursorRawQuery.getInt(columnIndex11));
                                    adNumShowEntry.setPlayWxNum(cursorRawQuery.getInt(columnIndex12));
                                    adNumShowEntry.setPlayTdNum(cursorRawQuery.getInt(columnIndex13));
                                    columnIndex14 = columnIndex14;
                                    int i = columnIndex;
                                    adNumShowEntry.setPlayThirdNum(cursorRawQuery.getInt(columnIndex14));
                                    int i2 = columnIndex15;
                                    int i3 = columnIndex2;
                                    adNumShowEntry.setPlayMobNum(cursorRawQuery.getInt(i2));
                                    int i4 = columnIndex16;
                                    adNumShowEntry.setDownloadWxNum(cursorRawQuery.getInt(i4));
                                    int i5 = columnIndex17;
                                    adNumShowEntry.setDownloadTdNum(cursorRawQuery.getInt(i5));
                                    int i6 = columnIndex18;
                                    adNumShowEntry.setDownloadThirdNum(cursorRawQuery.getInt(i6));
                                    int i7 = columnIndex19;
                                    adNumShowEntry.setDownloadMobNum(cursorRawQuery.getInt(i7));
                                    int i8 = columnIndex20;
                                    adNumShowEntry.setPlaWxInfo(cursorRawQuery.getInt(i8));
                                    int i9 = columnIndex21;
                                    adNumShowEntry.setPlaTdInfo(cursorRawQuery.getInt(i9));
                                    int i10 = columnIndex22;
                                    adNumShowEntry.setPlayThirdInfo(cursorRawQuery.getInt(i10));
                                    int i11 = columnIndex23;
                                    adNumShowEntry.setPlayMobInfo(cursorRawQuery.getInt(i11));
                                    int i12 = columnIndex24;
                                    adNumShowEntry.setUpdateWxNum(cursorRawQuery.getInt(i12));
                                    int i13 = columnIndex25;
                                    adNumShowEntry.setUpdateTdNum(cursorRawQuery.getInt(i13));
                                    int i14 = columnIndex26;
                                    adNumShowEntry.setUpdateAdSetNum(cursorRawQuery.getInt(i14));
                                    int i15 = columnIndex27;
                                    adNumShowEntry.setSplashIndex(i15);
                                    columnIndex27 = i15;
                                    int i16 = columnIndex28;
                                    adNumShowEntry.setRotationIndex(i16);
                                    columnIndex28 = i16;
                                    int i17 = columnIndex29;
                                    adNumShowEntry.setPlayIndex(i17);
                                    columnIndex29 = i17;
                                    int i18 = columnIndex30;
                                    adNumShowEntry.setDownloadIndex(i18);
                                    columnIndex30 = i18;
                                    int i19 = columnIndex31;
                                    adNumShowEntry.setPlayInfoIndex(i19);
                                    columnIndex31 = i19;
                                    int i20 = columnIndex32;
                                    adNumShowEntry.setUpdateIndex(i20);
                                    columnIndex32 = i20;
                                    int i21 = columnIndex33;
                                    adNumShowEntry.setInterstitialhomeindex3(i21);
                                    columnIndex33 = i21;
                                    int i22 = columnIndex34;
                                    adNumShowEntry.setWxInterstitialHome3(i22);
                                    columnIndex34 = i22;
                                    int i23 = columnIndex35;
                                    adNumShowEntry.setOpensetinterstitialhome3(i23);
                                    columnIndex35 = i23;
                                    int i24 = columnIndex36;
                                    adNumShowEntry.setBannerVideoPauseIndex(cursorRawQuery.getInt(i24));
                                    int i25 = columnIndex37;
                                    adNumShowEntry.setWxBannerVideoPause(cursorRawQuery.getInt(i25));
                                    int i26 = columnIndex38;
                                    adNumShowEntry.setOsetVideoPause(cursorRawQuery.getInt(i26));
                                    int i27 = columnIndex39;
                                    adNumShowEntry.setBannerMoreIndex(cursorRawQuery.getInt(i27));
                                    int i28 = columnIndex40;
                                    adNumShowEntry.setWxBannerMore(cursorRawQuery.getInt(i28));
                                    int i29 = columnIndex41;
                                    adNumShowEntry.setFloatViewAdIndex(cursorRawQuery.getInt(i29));
                                    int i30 = columnIndex42;
                                    adNumShowEntry.setWxFloatViewAd(cursorRawQuery.getInt(i30));
                                    int i31 = columnIndex43;
                                    adNumShowEntry.setRankBannerAdIndex(cursorRawQuery.getInt(i31));
                                    int i32 = columnIndex44;
                                    adNumShowEntry.setWxRankBannerAd(cursorRawQuery.getInt(i32));
                                    int i33 = columnIndex45;
                                    adNumShowEntry.setSearchBannerAdIndex(cursorRawQuery.getInt(i33));
                                    int i34 = columnIndex46;
                                    adNumShowEntry.setWxSearchBannerAd(cursorRawQuery.getInt(i34));
                                    int i35 = columnIndex47;
                                    adNumShowEntry.setClingRewardAdIndex(cursorRawQuery.getInt(i35));
                                    int i36 = columnIndex48;
                                    adNumShowEntry.setWxClingRewardAd(cursorRawQuery.getInt(i36));
                                    int i37 = columnIndex49;
                                    adNumShowEntry.setOsetClingRewardAd(cursorRawQuery.getInt(i37));
                                    arrayList = arrayList3;
                                    try {
                                        arrayList.add(adNumShowEntry);
                                        if (!cursorRawQuery.moveToNext()) {
                                            break;
                                        }
                                        arrayList3 = arrayList;
                                        columnIndex2 = i3;
                                        columnIndex15 = i2;
                                        columnIndex16 = i4;
                                        columnIndex17 = i5;
                                        columnIndex18 = i6;
                                        columnIndex19 = i7;
                                        columnIndex20 = i8;
                                        columnIndex21 = i9;
                                        columnIndex22 = i10;
                                        columnIndex23 = i11;
                                        columnIndex24 = i12;
                                        columnIndex25 = i13;
                                        columnIndex26 = i14;
                                        columnIndex36 = i24;
                                        columnIndex37 = i25;
                                        columnIndex38 = i26;
                                        columnIndex39 = i27;
                                        columnIndex40 = i28;
                                        columnIndex41 = i29;
                                        columnIndex42 = i30;
                                        columnIndex43 = i31;
                                        columnIndex44 = i32;
                                        columnIndex45 = i33;
                                        columnIndex46 = i34;
                                        columnIndex47 = i35;
                                        columnIndex48 = i36;
                                        columnIndex49 = i37;
                                        columnIndex = i;
                                    } catch (Exception e2) {
                                        e = e2;
                                        b.c("获取搜索历史数据库失败 >>> " + Log.getStackTraceString(e));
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
                } catch (Throwable th) {
                    if (0 == 0) {
                        throw th;
                    }
                    try {
                        cursorRawQuery.close();
                        throw th;
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        throw th;
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList = arrayList2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public synchronized void update() {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("splashWxNum", (Integer) 0);
        contentValues.put("splashTdNum", (Integer) 0);
        contentValues.put("splashThirdNum", (Integer) 0);
        contentValues.put("splashMobNum", (Integer) 0);
        contentValues.put("rotationWxNum", (Integer) 0);
        contentValues.put("rotationTdNum", (Integer) 0);
        contentValues.put("rotationThirdNum", (Integer) 0);
        contentValues.put("rotationMobNum", (Integer) 0);
        contentValues.put("bannerWxNum", (Integer) 0);
        contentValues.put("bannerTdNum", (Integer) 0);
        contentValues.put("playWxNum", (Integer) 0);
        contentValues.put("playTdNum", (Integer) 0);
        contentValues.put("playThirdNum", (Integer) 0);
        contentValues.put("playMobNum", (Integer) 0);
        contentValues.put("downloadWxNum", (Integer) 0);
        contentValues.put("downloadTdNum", (Integer) 0);
        contentValues.put("downloadThirdNum", (Integer) 0);
        contentValues.put("downloadMobNum", (Integer) 0);
        contentValues.put("plaWxInfo", (Integer) 0);
        contentValues.put("plaTdInfo", (Integer) 0);
        contentValues.put("playThirdInfo", (Integer) 0);
        contentValues.put("playMobInfo", (Integer) 0);
        contentValues.put("updateWxNum", (Integer) 0);
        contentValues.put("updateTdNum", (Integer) 0);
        contentValues.put("updateAdSetNum", (Integer) 0);
        contentValues.put("searchWxInfo", (Integer) 0);
        contentValues.put("searchTdInfo", (Integer) 0);
        contentValues.put("searchThirdInfo", (Integer) 0);
        contentValues.put("plaWxCenter", (Integer) 0);
        contentValues.put("plaTdCenter", (Integer) 0);
        contentValues.put("playThirdCenter", (Integer) 0);
        contentValues.put("csjInterstitialHome", (Integer) 0);
        contentValues.put("gdtInterstitialHome", (Integer) 0);
        contentValues.put("wxBannerVideoPause", (Integer) 0);
        contentValues.put("osetVideoPause", (Integer) 0);
        contentValues.put("wxBannerMore", (Integer) 0);
        contentValues.put("wxFloatViewAd", (Integer) 0);
        contentValues.put("wxRankBannerAd", (Integer) 0);
        contentValues.put("wxSearchBannerAd", (Integer) 0);
        contentValues.put("wxClingRewardAd", (Integer) 0);
        contentValues.put("osetClingRewardAd", (Integer) 0);
        contentValues.put("splashIndex", (Integer) (-1));
        contentValues.put("rotationIndex", (Integer) (-1));
        contentValues.put("bannerMoreIndex", (Integer) (-1));
        contentValues.put("playIndex", (Integer) (-1));
        contentValues.put("downloadIndex", (Integer) (-1));
        contentValues.put("playInfoIndex", (Integer) (-1));
        contentValues.put("updateIndex", (Integer) (-1));
        contentValues.put("searchIndex", (Integer) (-1));
        contentValues.put("playCenterIndex", (Integer) (-1));
        contentValues.put("interstitialHomeIndex", (Integer) (-1));
        contentValues.put("csjRewardAd", (Integer) 0);
        contentValues.put("gdtRewardAd", (Integer) 0);
        contentValues.put("tdRewardAd", (Integer) 0);
        contentValues.put("wxInterstitialHome3", (Integer) 0);
        contentValues.put("openSetInterstitialHome3", (Integer) 0);
        contentValues.put("interstitialHomeIndex3", (Integer) (-1));
        contentValues.put("bannerVideoPauseIndex", (Integer) (-1));
        contentValues.put("floatViewAdIndex", (Integer) (-1));
        contentValues.put("rankBannerAdIndex", (Integer) (-1));
        contentValues.put("searchBannerAdIndex", (Integer) (-1));
        contentValues.put("clingRewardAdIndex", (Integer) (-1));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateAdsetNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("updateAdSetNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateBannerModeIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("bannerMoreIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateBannerMoreNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("wxBannerMore", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateBannerVideoPauseIndexNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("bannerVideoPauseIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateBannerWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("bannerWxNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateCSJRewardAd(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("csjRewardAd", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateClingRewardIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("clingRewardAdIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateClingRewardOsetNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("osetClingRewardAd", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateClingRewardWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("wxClingRewardAd", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateDownloadIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateDownloadMobNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadMobNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateDownloadTdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadTdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateDownloadThirdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadThirdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateDownloadWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadWxNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateFloatAdIndexNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("floatViewAdIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateGDTRewardAd(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("gdtRewardAd", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateHome3Index(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("interstitialHomeIndex3", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateHome3Num(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("wxInterstitialHome3", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateInterstitialHomeCSJ(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("csjInterstitialHome", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateInterstitialHomeGDT(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("gdtInterstitialHome", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateInterstitialHomeIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("interstitialHomeIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateOpenSetHome3Num(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("openSetInterstitialHome3", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateOsetVideoPauseNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("osetVideoPause", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayCenterIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playCenterIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayCenterTdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("plaTdCenter", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayCenterThirdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playThirdCenter", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayCenterWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("plaWxCenter", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayInfoIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playInfoIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayInfoMobNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playMobInfo", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayInfoTd1Num(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playThirdInfo", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayInfoTdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("plaTdInfo", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayInfoWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("plaWxInfo", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayMobNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playMobNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayTdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playTdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayThirdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playThirdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updatePlayWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("playWxNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateRankBannerAdIndexNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("rankBannerAdIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateRotationIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("rotationIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateRotationMobNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("rotationMobNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateRotationTd1Num(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("rotationThirdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateRotationTdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("rotationTdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateRotationWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("rotationWxNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSearchBannerAdIndexNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("searchBannerAdIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSearchIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("searchIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSearchInfoTd1Num(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("searchThirdInfo", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSearchInfoTdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("searchTdInfo", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSearchInfoWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("searchWxInfo", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSplashIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("splashIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSplashMobNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("splashMobNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSplashTdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("splashTdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSplashThirdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("splashThirdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateSplashWxNum() {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("splashWxNum", Integer.valueOf(getNum(1) + 1));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateTDRewardAd(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("tdRewardAd", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateUpdateIndex(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("updateIndex", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateUpdateTdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("updateTdNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateUpdateWxNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("updateWxNum", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateWxBannerVideoPauseNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("wxBannerVideoPause", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateWxFloatAdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("wxFloatViewAd", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateWxRankBannerAdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("wxRankBannerAd", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public synchronized void updateWxSearchBannerAdNum(int i) {
        SQLiteDatabase writableDatabase = DBHelper.getInstance().getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("wxSearchBannerAd", Integer.valueOf(i));
        writableDatabase.update("ad_shownum", contentValues, "id='1'", null);
    }

    public static AdNumShowDao getInstance() {
        if (mInstance == null) {
            synchronized (AdNumShowDao.class) {
                if (mInstance == null) {
                    mInstance = new AdNumShowDao();
                }
            }
        }
        return mInstance;
    }

    private AdNumShowDao() {
    }

    public void deleteAll() {
        DBHelper.getInstance().getWritableDatabase().delete("ad_shownum", null, null);
    }
}
