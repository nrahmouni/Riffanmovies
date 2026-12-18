package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.ironsource.je;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.og;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.AabEntity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: CampaignDao.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e extends com.mbridge.msdk.foundation.db.a<Campaign> {
    private static e r;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final String q;

    /* JADX INFO: compiled from: CampaignDao.java */
    public class a implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ String b;

        public a(List list, String str) {
            this.a = list;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                e.this.a((CampaignEx) it.next(), this.b, 0);
            }
        }
    }

    public static synchronized e a(f fVar) {
        if (r == null) {
            r = new e(fVar);
        }
        return r;
    }

    public synchronized void b(String str, List<CampaignEx> list) {
        if (list != null) {
            if (list.size() > 0) {
                for (CampaignEx campaignEx : list) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("readyState", (Integer) 0);
                        SQLiteDatabase writableDatabase = getWritableDatabase();
                        if (writableDatabase != null) {
                            writableDatabase.update("campaign", contentValues, "unitid = ? AND id = ? AND request_id = ? ", new String[]{str, campaignEx.getId(), campaignEx.getRequestId()});
                        }
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("CampaignDao", e.getLocalizedMessage());
                        }
                    }
                }
            }
        }
    }

    public synchronized List<CampaignEx> c(String str) {
        try {
            try {
                Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM campaign WHERE unitid = ? AND readyState = 2", new String[]{str});
                if (cursorRawQuery == null || cursorRawQuery.getCount() <= 0) {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(a(cursorRawQuery));
                }
                cursorRawQuery.close();
                return arrayList;
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CampaignDao", th.getLocalizedMessage());
                }
                return null;
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
            return null;
        }
    }

    public synchronized void d(String str, String str2) {
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            String[] strArr = {str, str2};
            ContentValues contentValues = new ContentValues();
            contentValues.put("readyState", (Integer) 2);
            getWritableDatabase().update("campaign", contentValues, "id = ? AND request_id = ? ", strArr);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void e(String str, String str2) {
        try {
            String[] strArr = {str, str2};
            if (getWritableDatabase() == null) {
            } else {
                getWritableDatabase().delete("campaign", "id = ? AND unitid = ? ", strArr);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public int f(String str, String str2) {
        String[] strArr;
        String str3;
        if (TextUtils.isEmpty(str)) {
            strArr = new String[]{str2};
            str3 = "unitid = ?  AND is_bid_campaign = 1";
        } else {
            strArr = new String[]{str2, str};
            str3 = "unitid = ?  AND request_id = ?  AND is_bid_campaign = 1";
        }
        String str4 = str3 + " AND readyState = '0'";
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("readyState", (Integer) 2);
            return getWritableDatabase().update("campaign", contentValues, str4, strArr);
        } catch (Exception e) {
            if (!MBridgeConstans.DEBUG) {
                return 0;
            }
            o0.b("CampaignDao", e.getLocalizedMessage());
            return 0;
        }
    }

    public e(f fVar) {
        super(fVar);
        this.a = "rid";
        this.b = "lrid";
        this.c = "cid";
        this.d = "plct";
        this.e = "plctb";
        this.f = "timestamp";
        this.g = "ridCount";
        this.h = " WHERE ";
        this.i = " AND ";
        this.j = "SELECT ";
        this.k = "*";
        this.l = " FROM ";
        this.m = " AND readyState = '0'";
        this.n = " AND is_bid_campaign = 1";
        this.o = " order by ts ASC";
        this.p = " group by request_id";
        this.q = " group by bid_token";
    }

    public synchronized void a(String str, int i, int i2) {
        try {
            String[] strArr = {str, String.valueOf(i), String.valueOf(i2)};
            if (getWritableDatabase() == null) {
            } else {
                getWritableDatabase().delete("campaign", "unitid = ? AND level = ? AND adSource = ? ", strArr);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a0 */
    public List<String> e(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                synchronized (new Object()) {
                    cursorRawQuery = getReadableDatabase().rawQuery("SELECT local_request_id as lrid FROM campaign WHERE unitid = ? AND readyState = ?", new String[]{str, String.valueOf(2)});
                }
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("lrid"));
                        if (!TextUtils.isEmpty(string)) {
                            arrayList.add(string);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e) {
                o0.b("CampaignDao", e.getLocalizedMessage());
                if (0 != 0) {
                    cursorRawQuery.close();
                }
            }
            return arrayList;
        } catch (Throwable th) {
            if (0 != 0) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0110 */
    public List<com.mbridge.msdk.foundation.entity.c> d(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        String str2 = "SELECT request_id as rid ,count(*) as ridCount ,vcn,token_r,bid_token,local_request_id,ts as timestamp FROM campaign" + ((((" WHERE unitid = ? AND level = 0 AND adSource = 1 AND is_bid_campaign = 1") + " AND readyState = '0'") + " group by request_id") + " order by ts ASC");
        String[] strArr = {str};
        Cursor cursorRawQuery = null;
        try {
            try {
                synchronized (new Object()) {
                    cursorRawQuery = getReadableDatabase().rawQuery(str2, strArr);
                }
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    while (cursorRawQuery.moveToNext()) {
                        com.mbridge.msdk.foundation.entity.c cVar = new com.mbridge.msdk.foundation.entity.c();
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("rid"));
                        if (!TextUtils.isEmpty(string)) {
                            String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("local_request_id"));
                            String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("bid_token"));
                            int i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("ridCount"));
                            int i2 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("token_r"));
                            long j = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("timestamp"));
                            int i3 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("vcn"));
                            cVar.a(string);
                            cVar.a(i);
                            cVar.c(j);
                            cVar.b(i2);
                            cVar.c(i3);
                            cVar.c(string2);
                            if (!TextUtils.isEmpty(string3)) {
                                cVar.b(string3);
                            }
                            arrayList.add(cVar);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CampaignDao", e.getLocalizedMessage());
                }
                if (0 != 0) {
                    cursorRawQuery.close();
                }
            }
            return arrayList;
        } catch (Throwable th) {
            if (0 != 0) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f0 */
    public ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.c> f(String str) {
        String[] strArr = {str};
        String str2 = "SELECT request_id as rid, id as cid, plct as plct, plctb as plctb, ts as timestamp FROM campaign" + ((" WHERE unitid = ? AND level = 0 AND adSource = 1 AND is_bid_campaign = 1") + " AND readyState = '0'");
        ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.c> concurrentHashMap = new ConcurrentHashMap<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                synchronized (new Object()) {
                    cursorRawQuery = getReadableDatabase().rawQuery(str2, strArr);
                }
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("rid"));
                        String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("cid"));
                        long j = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("plct"));
                        long j2 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("plctb"));
                        long j3 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("timestamp"));
                        if (concurrentHashMap.containsKey(string)) {
                            com.mbridge.msdk.foundation.entity.c cVar = concurrentHashMap.get(string);
                            if (cVar != null) {
                                cVar.a(string);
                                cVar.a(j);
                                cVar.b(j2);
                                cVar.c(j3);
                                if (cVar.c() != null) {
                                    cVar.c().add(string2);
                                }
                            }
                        } else {
                            com.mbridge.msdk.foundation.entity.c cVar2 = new com.mbridge.msdk.foundation.entity.c();
                            cVar2.a(string);
                            cVar2.a(j);
                            cVar2.b(j2);
                            cVar2.c(j3);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(string2);
                            cVar2.a(arrayList);
                            concurrentHashMap.put(string, cVar2);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CampaignDao", e.getLocalizedMessage());
                }
                if (0 != 0) {
                    cursorRawQuery.close();
                }
            }
            return concurrentHashMap;
        } catch (Throwable th) {
            if (0 != 0) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public synchronized void a(String str, int i, int i2, boolean z) {
        try {
            String str2 = "unitid = ? AND level = ? AND adSource = ?  AND is_bid_campaign = ? ";
            String[] strArr = {str, String.valueOf(i), String.valueOf(i2), String.valueOf(z ? 1 : 0)};
            if (getWritableDatabase() == null) {
                return;
            }
            getWritableDatabase().delete("campaign", str2, strArr);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] strArr = {str};
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete("campaign", "unitid = ? AND readyState = 2", strArr);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a(String str, List<CampaignEx> list) {
        if (list != null) {
            if (list.size() > 0) {
                for (CampaignEx campaignEx : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("readyState", (Integer) 2);
                    String str2 = "id = ? AND unitid = ? AND request_id = ?  AND is_bid_campaign = ? ";
                    String[] strArr = new String[4];
                    strArr[0] = campaignEx.getId();
                    strArr[1] = str;
                    strArr[2] = campaignEx.getRequestId();
                    strArr[3] = campaignEx.isBidCampaign() ? "1" : "0";
                    try {
                        SQLiteDatabase writableDatabase = getWritableDatabase();
                        if (writableDatabase != null) {
                            writableDatabase.update("campaign", contentValues, str2, strArr);
                        }
                    } catch (SQLException e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("CampaignDao", e.getLocalizedMessage());
                        }
                    }
                }
            }
        }
    }

    public synchronized void c(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String str3 = VersionInfo.MAVEN_GROUP;
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                str3 = "unitid = ? AND ";
                arrayList.add(str);
            }
            arrayList.add(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("readyState", (Integer) 2);
            getWritableDatabase().update("campaign", contentValues, str3 + "n_local_request_id = ? AND bid_token IS NOT NULL AND n_local_request_id IS NOT NULL", (String[]) arrayList.toArray(new String[0]));
        } catch (Exception e) {
            o0.b("CampaignDao", e.getLocalizedMessage());
        }
    }

    public synchronized void b(List<CampaignEx> list, String str) {
        if (list != null) {
            if (list.size() > 0) {
                for (CampaignEx campaignEx : list) {
                    try {
                        String[] strArr = {str, campaignEx.getId(), campaignEx.getRequestId()};
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("readyState", (Integer) 2);
                        SQLiteDatabase writableDatabase = getWritableDatabase();
                        if (writableDatabase != null) {
                            writableDatabase.update("campaign", contentValues, "unitid = ? AND " + og.d + " = ? AND request_id = ? ", strArr);
                        }
                    } catch (SQLException e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("CampaignDao", e.getLocalizedMessage());
                        }
                    }
                }
            }
        }
    }

    public synchronized void a(String str, CampaignEx campaignEx, boolean z, String str2) {
        try {
            StringBuilder sb = new StringBuilder();
            if (campaignEx == null && !TextUtils.isEmpty(str2)) {
                sb.append("unitid");
                sb.append(" = ? AND ");
                sb.append("request_id");
                sb.append(" = ?");
            } else if (campaignEx != null && campaignEx.getLoadTimeoutState() == 0) {
                sb.append("unitid");
                sb.append(" = ? AND ");
                sb.append(og.d);
                sb.append(" = ? AND ");
                sb.append("request_id");
                sb.append(" = ?");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            if (campaignEx != null && campaignEx.getLoadTimeoutState() == 0) {
                arrayList.add(String.valueOf(campaignEx.getId()));
                arrayList.add(campaignEx.getRequestId());
            } else {
                arrayList.add(str2);
            }
            if (!TextUtils.isEmpty(sb)) {
                if (q0.a().a("c_n_c_s", true)) {
                    sb.append(" AND readyState");
                    sb.append(" != 0");
                }
                if (z) {
                    sb.append(" AND is_bid_campaign = 1");
                } else {
                    sb.append(" AND is_bid_campaign = 0");
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("readyState", (Integer) 2);
                SQLiteDatabase writableDatabase = getWritableDatabase();
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                if (writableDatabase != null) {
                    writableDatabase.update("campaign", contentValues, sb.toString(), strArr);
                }
            }
        } catch (SQLException e) {
            o0.b("CampaignDao", e.getLocalizedMessage());
        }
    }

    public synchronized void b(long j, String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str2 = "(plctb>0 and (plctb* 1000+ts)< " + jCurrentTimeMillis + " ) or (plctb<=0 and " + je.q1 + "< " + (jCurrentTimeMillis - j) + " ) and unitid=?";
            String[] strArr = {str};
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("campaign", str2, strArr);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized List<CampaignEx> b(String str, int i, int i2, int i3) {
        ArrayList arrayList;
        String str2;
        arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(String.valueOf(i2));
        arrayList.add(String.valueOf(i3));
        str2 = VersionInfo.MAVEN_GROUP;
        if (i > 0) {
            str2 = " LIMIT ?";
            arrayList.add(String.valueOf(i));
        }
        return a("SELECT * FROM campaign WHERE unitid = ? AND level = ? AND adSource = ?" + str2, (String[]) arrayList.toArray(new String[0]));
    }

    public synchronized void b(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String str3 = "unitid = ?";
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            if (!TextUtils.isEmpty(str2)) {
                str3 = "unitid = ? AND bid_token != ?";
                arrayList.add(str2);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("readyState", (Integer) 2);
            getWritableDatabase().update("campaign", contentValues, (str3 + " AND is_bid_campaign = 1") + " AND bid_token IS NOT NULL", (String[]) arrayList.toArray(new String[0]));
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a(String str, List<CampaignEx> list, boolean z) {
        if (list != null) {
            if (list.size() > 0) {
                for (CampaignEx campaignEx : list) {
                    a(str, campaignEx, z, campaignEx.getRequestId());
                }
            }
        }
    }

    public synchronized void a(String str, List<CampaignEx> list, String str2, int i) {
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0 && !TextUtils.isEmpty(str2)) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                return;
            }
            try {
                for (CampaignEx campaignEx : list) {
                    if (campaignEx != null) {
                        String[] strArr = {str, campaignEx.getId(), campaignEx.getRequestId()};
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(str2, Integer.valueOf(i));
                        writableDatabase.update("campaign", contentValues, "unitid = ? AND id = ? AND request_id = ? ", strArr);
                    }
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CampaignDao", e.getLocalizedMessage());
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0075 */
    /* JADX WARN: Code duplicated, block: B:33:0x007b */
    public List<CampaignEx> b(String str, int i, boolean z) throws Throwable {
        Exception e;
        Cursor cursor;
        Throwable th;
        Exception e2;
        Cursor cursor2;
        ArrayList arrayList;
        Cursor cursorRawQuery;
        String str2;
        String[] strArr;
        Cursor cursor3 = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        try {
            try {
                if (z) {
                    str2 = "placement_id = ? AND ad_type = ? ";
                    strArr = new String[]{str, String.valueOf(i)};
                } else {
                    str2 = "ad_type = ? ";
                    strArr = new String[]{String.valueOf(i)};
                }
                cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM campaign WHERE " + str2, strArr);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList();
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        arrayList.add(a(cursorRawQuery));
                                    } catch (Exception e3) {
                                        e2 = e3;
                                        cursor2 = cursorRawQuery;
                                        o0.b("CampaignDao", e2.getLocalizedMessage());
                                        if (cursor2 != null) {
                                            return arrayList;
                                        }
                                        cursorRawQuery = cursor2;
                                        arrayList2 = arrayList;
                                    }
                                }
                                arrayList2 = arrayList;
                            }
                        } catch (Exception e4) {
                            cursor = cursorRawQuery;
                            e = e4;
                            e2 = e;
                            cursor2 = cursor;
                            arrayList = null;
                            o0.b("CampaignDao", e2.getLocalizedMessage());
                            if (cursor2 != null) {
                                return arrayList;
                            }
                            cursorRawQuery = cursor2;
                            arrayList2 = arrayList;
                            cursorRawQuery.close();
                            return arrayList2;
                        }
                    } catch (Throwable th2) {
                        cursor3 = cursorRawQuery;
                        th = th2;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery == null) {
                    return arrayList2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e5) {
            e = e5;
            cursor = null;
        }
        cursorRawQuery.close();
        return arrayList2;
    }

    public synchronized void a(String str, List<CampaignEx> list, List<CampaignEx> list2, boolean z) {
        if (getWritableDatabase() == null) {
            return;
        }
        try {
            try {
                if (list != null && list.size() > 0) {
                    for (CampaignEx campaignEx : list) {
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("readyState", (Integer) 0);
                            String[] strArr = {str, campaignEx.getId(), campaignEx.getRequestId()};
                            getWritableDatabase().update("campaign", contentValues, z ? "unitid = ? AND id = ? AND request_id = ?  AND is_bid_campaign = 1" : "unitid = ? AND id = ? AND request_id = ?  AND is_bid_campaign = 0", strArr);
                        } catch (Exception e) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b("CampaignDao", e.getLocalizedMessage());
                            }
                        }
                    }
                }
                if (list2 != null && list2.size() > 0) {
                    for (CampaignEx campaignEx2 : list2) {
                        try {
                            if (campaignEx2.getLoadTimeoutState() == 0) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("unitid");
                                sb.append(" = ? AND ");
                                sb.append(og.d);
                                sb.append(" = ? AND ");
                                sb.append("request_id");
                                sb.append(" = ? ");
                                String[] strArr2 = {str, campaignEx2.getId(), campaignEx2.getRequestId()};
                                if (z) {
                                    sb.append(" AND is_bid_campaign = 1");
                                } else {
                                    sb.append(" AND is_bid_campaign = 0");
                                }
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("readyState", (Integer) 2);
                                getWritableDatabase().update("campaign", contentValues2, sb.toString(), strArr2);
                            }
                        } catch (SQLException e2) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b("CampaignDao", e2.getLocalizedMessage());
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CampaignDao", e3.getLocalizedMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(String str, List<CampaignEx> list, String str2) {
        if (list != null) {
            if (list.size() > 0) {
                for (CampaignEx campaignEx : list) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("local_request_id", str2);
                        SQLiteDatabase writableDatabase = getWritableDatabase();
                        if (writableDatabase != null) {
                            writableDatabase.update("campaign", contentValues, "unitid = ? AND id = ? AND request_id = ? ", new String[]{str, campaignEx.getId(), campaignEx.getRequestId()});
                        }
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("CampaignDao", e.getLocalizedMessage());
                        }
                    }
                }
            }
        }
    }

    public synchronized void a(String str, String str2, boolean z, String str3) {
        try {
            String[] strArr = new String[4];
            strArr[0] = str;
            strArr[1] = str2;
            strArr[2] = z ? "1" : "0";
            strArr[3] = str3;
            if (getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("readyState", (Integer) 2);
            getWritableDatabase().update("campaign", contentValues, "id = ? AND unitid = ? AND is_bid_campaign = ? AND request_id = ? ", strArr);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a(String str, String str2, String str3) {
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            getWritableDatabase().delete("campaign", "unitid = ? AND (local_request_id = ?  OR local_request_id = ? )", new String[]{str, str2, str3});
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a(String str, String str2, int i, int i2, boolean z) {
        String str3;
        try {
            String[] strArr = {str, str2, String.valueOf(i), String.valueOf(i2)};
            if (z) {
                str3 = "id = ? AND unitid = ? AND level = ? AND adSource = ?  AND is_bid_campaign = 1";
            } else {
                str3 = "id = ? AND unitid = ? AND level = ? AND adSource = ?  AND is_bid_campaign = 0";
            }
            if (getWritableDatabase() == null) {
                return;
            }
            getWritableDatabase().delete("campaign", str3, strArr);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a(String str) {
        try {
            String[] strArr = {str};
            if (getWritableDatabase() == null) {
            } else {
                getWritableDatabase().delete("campaign", "unitid = ? ", strArr);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a(String str, int i, boolean z) {
        String str2;
        String[] strArr;
        try {
            if (z) {
                str2 = "placement_id = ? AND ad_type = ? ";
                strArr = new String[]{str, String.valueOf(i)};
            } else {
                str2 = "ad_type = " + i;
                strArr = new String[]{String.valueOf(i)};
            }
            if (getWritableDatabase() == null) {
            } else {
                getWritableDatabase().delete("campaign", str2, strArr);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a() {
        try {
            String[] strArr = {String.valueOf(System.currentTimeMillis() - 3600000)};
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("campaign", "ts< ? AND ts>0", strArr);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a(long j, String str) {
        try {
            String[] strArr = {String.valueOf(System.currentTimeMillis() - j), str};
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("campaign", "ts< ? and unitid= ? ", strArr);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
    }

    public synchronized void a(List<CampaignEx> list, String str, String str2, int i) {
        if (list != null) {
            if (list.size() != 0) {
                if (getWritableDatabase() == null) {
                    return;
                }
                Iterator<CampaignEx> it = list.iterator();
                while (it.hasNext()) {
                    a(it.next(), str, str2, i);
                }
            }
        }
    }

    public synchronized long a(CampaignEx campaignEx, String str, String str2, int i) {
        if (campaignEx == null) {
            return 0L;
        }
        try {
            if (getWritableDatabase() == null) {
                return -1L;
            }
            ContentValues contentValues = new ContentValues();
            if (campaignEx.getPv_urls() != null && campaignEx.getPv_urls().size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = campaignEx.getPv_urls().iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                contentValues.put("pv_urls", jSONArray.toString());
            }
            contentValues.put(og.d, campaignEx.getId());
            if (TextUtils.isEmpty(str)) {
                str = VersionInfo.MAVEN_GROUP;
            }
            contentValues.put("placement_id", str);
            contentValues.put("unitid", str2);
            contentValues.put("tab", Integer.valueOf(campaignEx.getTab()));
            contentValues.put("package_name", campaignEx.getPackageName());
            contentValues.put("app_name", campaignEx.getAppName());
            contentValues.put("app_desc", campaignEx.getAppDesc());
            contentValues.put("app_size", campaignEx.getSize());
            contentValues.put("image_size", campaignEx.getImageSize());
            contentValues.put("icon_url", campaignEx.getIconUrl());
            contentValues.put("image_url", campaignEx.getImageUrl());
            contentValues.put("impression_url", campaignEx.getImpressionURL());
            contentValues.put("notice_url", campaignEx.getNoticeUrl());
            contentValues.put("download_url", campaignEx.getClickURL());
            contentValues.put("wtick", Integer.valueOf(campaignEx.getWtick()));
            contentValues.put("deeplink_url", campaignEx.getDeepLinkURL());
            contentValues.put("user_activation", Boolean.toString(campaignEx.getUserActivation()));
            contentValues.put("only_impression", campaignEx.getOnlyImpressionURL());
            contentValues.put("c_i", campaignEx.getNetAddress());
            contentValues.put("ac_s", Integer.valueOf(campaignEx.getAc_s()));
            contentValues.put("ac", campaignEx.getAc());
            contentValues.put(je.q1, Long.valueOf(campaignEx.getTimestamp()));
            contentValues.put("template", Integer.valueOf(campaignEx.getTemplate()));
            contentValues.put("click_mode", campaignEx.getClick_mode());
            contentValues.put("landing_type", campaignEx.getLandingType());
            contentValues.put("link_type", Integer.valueOf(campaignEx.getLinkType()));
            contentValues.put("star", Double.valueOf(campaignEx.getRating()));
            contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval()));
            contentValues.put("level", Integer.valueOf(campaignEx.getCacheLevel()));
            contentValues.put("adSource", Integer.valueOf(campaignEx.getType()));
            contentValues.put("ad_call", campaignEx.getAdCall());
            contentValues.put("fc_a", Integer.valueOf(campaignEx.getFca()));
            contentValues.put("fc_b", Integer.valueOf(campaignEx.getFcb()));
            contentValues.put("ad_url_list", campaignEx.getAd_url_list());
            contentValues.put("video_url", campaignEx.getVideoUrlEncode());
            contentValues.put("video_size", Integer.valueOf(campaignEx.getVideoSize()));
            contentValues.put("video_length", Integer.valueOf(campaignEx.getVideoLength()));
            contentValues.put("video_resolution", campaignEx.getVideoResolution());
            contentValues.put("endcard_click_result", Integer.valueOf(campaignEx.getEndcard_click_result()));
            contentValues.put("watch_mile", Integer.valueOf(campaignEx.getWatchMile()));
            contentValues.put("advImp", campaignEx.getAdvImp());
            contentValues.put("bty", Integer.valueOf(campaignEx.getBty()));
            contentValues.put("t_imp", Integer.valueOf(campaignEx.getTImp()));
            contentValues.put("guidelines", campaignEx.getGuidelines());
            contentValues.put("offer_type", Integer.valueOf(campaignEx.getOfferType()));
            contentValues.put("html_url", campaignEx.getHtmlUrl());
            contentValues.put("end_screen_url", campaignEx.getEndScreenUrl());
            contentValues.put("reward_amount", Integer.valueOf(campaignEx.getRewardAmount()));
            contentValues.put("reward_name", campaignEx.getRewardName());
            contentValues.put("reward_play_status", Integer.valueOf(campaignEx.getRewardPlayStatus()));
            contentValues.put("retarget", Integer.valueOf(campaignEx.getRetarget_offer()));
            contentValues.put("native_ad_tracking", campaignEx.getNativeVideoTrackingString());
            contentValues.put("playable_ads_without_video", Integer.valueOf(campaignEx.getPlayable_ads_without_video()));
            contentValues.put("endcard_url", campaignEx.getendcard_url());
            contentValues.put("video_end_type", Integer.valueOf(campaignEx.getVideo_end_type()));
            contentValues.put("md5_file", campaignEx.getVideoMD5Value());
            contentValues.put("nv_t2", Integer.valueOf(campaignEx.getNvT2()));
            contentValues.put("gif_url", campaignEx.getGifUrl());
            if (campaignEx.getRewardTemplateMode() != null) {
                contentValues.put("reward_teamplate", campaignEx.getRewardTemplateMode().d());
            }
            contentValues.put("c_coi", Integer.valueOf(campaignEx.getClickTimeOutInterval()));
            contentValues.put("c_ua", Integer.valueOf(campaignEx.getcUA()));
            contentValues.put("imp_ua", Integer.valueOf(campaignEx.getImpUA()));
            contentValues.put("jm_pd", Integer.valueOf(campaignEx.getJmPd()));
            contentValues.put("is_deleted", Integer.valueOf(campaignEx.getIsDeleted()));
            contentValues.put("is_click", Integer.valueOf(campaignEx.getIsClick()));
            contentValues.put("is_add_sucesful", Integer.valueOf(campaignEx.getIsAddSuccesful()));
            contentValues.put("short_ctime", String.valueOf(System.currentTimeMillis()));
            contentValues.put("ia_icon", campaignEx.getKeyIaIcon());
            contentValues.put("ia_url", campaignEx.getKeyIaUrl());
            contentValues.put("ia_rst", Integer.valueOf(campaignEx.getKeyIaRst()));
            contentValues.put("ia_ori", Integer.valueOf(campaignEx.getKeyIaOri()));
            contentValues.put("ad_type", Integer.valueOf(campaignEx.getAdType()));
            contentValues.put("ia_ext1", campaignEx.getIa_ext1());
            contentValues.put("ia_ext2", campaignEx.getIa_ext2());
            contentValues.put("is_download_zip", Integer.valueOf(campaignEx.getIsDownLoadZip()));
            contentValues.put("ia_cache", campaignEx.getInteractiveCache());
            contentValues.put("oc_time", Integer.valueOf(campaignEx.getOc_time()));
            contentValues.put("oc_type", Integer.valueOf(campaignEx.getOc_type()));
            contentValues.put("t_list", campaignEx.getT_list());
            CampaignEx.a adchoice = campaignEx.getAdchoice();
            if (adchoice != null) {
                contentValues.put("adchoice", adchoice.a());
                contentValues.put("adchoice_size_height", Integer.valueOf(adchoice.e()));
                contentValues.put("adchoice_size_width", Integer.valueOf(adchoice.f()));
            }
            contentValues.put("plct", Long.valueOf(campaignEx.getPlct()));
            contentValues.put("plctb", Long.valueOf(campaignEx.getPlctb()));
            contentValues.put("c_c_time", Long.valueOf(campaignEx.getCandidateCacheTime()));
            contentValues.put("ad_html", campaignEx.getAdHtml());
            contentValues.put("ad_zip", campaignEx.getAdZip());
            contentValues.put("banner_url", campaignEx.getBannerUrl());
            contentValues.put("banner_html", campaignEx.getBannerHtml());
            contentValues.put("creative_id", Long.valueOf(campaignEx.getCreativeId()));
            contentValues.put("vid_crtv_id", Long.valueOf(campaignEx.getVidCrtvId()));
            contentValues.put("ec_crtv_id", Long.valueOf(campaignEx.getEcCrtvId()));
            contentValues.put("ec_temp_id", Long.valueOf(campaignEx.getEcTemplateId()));
            contentValues.put("is_bid_campaign", Boolean.valueOf(campaignEx.isBidCampaign()));
            contentValues.put("bid_token", campaignEx.getBidToken());
            contentValues.put("mraid", campaignEx.getMraid());
            contentValues.put("is_mraid_campaign", Boolean.valueOf(campaignEx.isMraid()));
            contentValues.put("omid", campaignEx.getOmid());
            contentValues.put("mof_tplid", Integer.valueOf(campaignEx.getMof_tplid()));
            contentValues.put("ready_rate", Integer.valueOf(campaignEx.getReady_rate()));
            contentValues.put("ext_data", campaignEx.getExt_data());
            contentValues.put("nscpt", Integer.valueOf(campaignEx.getNscpt()));
            contentValues.put("mof_template_url", campaignEx.getMof_template_url());
            contentValues.put("req_ext_data", campaignEx.getReq_ext_data());
            contentValues.put("readyState", Integer.valueOf(campaignEx.getReadyState()));
            contentValues.put("request_id", campaignEx.getRequestId());
            contentValues.put("n_request_id", campaignEx.getNRid());
            contentValues.put("local_request_id", campaignEx.getLocalRequestId());
            contentValues.put("n_local_request_id", campaignEx.getNLRid());
            contentValues.put("err_type_default_ad", Integer.valueOf(campaignEx.getTyped()));
            contentValues.put("err_reason_default_ad", campaignEx.getReasond());
            contentValues.put("load_timeout", Integer.valueOf(campaignEx.getLoadTimeoutState()));
            contentValues.put("maitve", Integer.valueOf(campaignEx.getMaitve()));
            contentValues.put("maitve_src", campaignEx.getMaitve_src());
            contentValues.put("flb", Integer.valueOf(campaignEx.getFlb()));
            contentValues.put("flb_skiptime", Integer.valueOf(campaignEx.getFlbSkipTime()));
            contentValues.put("adspace_t", Integer.valueOf(campaignEx.getAdSpaceT()));
            contentValues.put("cbd", Integer.valueOf(campaignEx.getCbd()));
            contentValues.put("vst", Integer.valueOf(campaignEx.getVst()));
            contentValues.put("use_skip_time", Integer.valueOf(campaignEx.getUseSkipTime()));
            contentValues.put("prog_bar", Integer.valueOf(campaignEx.getProgressBarShow()));
            contentValues.put("vcn", Integer.valueOf(campaignEx.getVcn()));
            contentValues.put("token_r", Integer.valueOf(campaignEx.getTokenRule()));
            contentValues.put("encrypt_p", campaignEx.getEncryptPrice());
            contentValues.put("vck_t", Integer.valueOf(campaignEx.getVideoCheckType()));
            contentValues.put("vctn_t", Integer.valueOf(campaignEx.getVideoCtnType()));
            contentValues.put("rs_ignc_r", campaignEx.getRsIgnoreCheckRuleString());
            contentValues.put("view_com_time", Integer.valueOf(campaignEx.getVideoCompleteTime()));
            contentValues.put("tp_offer", Integer.valueOf(campaignEx.getTpOffer()));
            contentValues.put("fac", Integer.valueOf(campaignEx.getFac()));
            if (campaignEx.getAabEntity() != null) {
                contentValues.put("aab", campaignEx.getAabEntity().toJson().toString());
            }
            contentValues.put("privacy_url", campaignEx.getPrivacyUrl());
            contentValues.put("privacy_button_video", Integer.valueOf(campaignEx.getPrivacyButtonTemplateVisibility()));
            contentValues.put("imp_report_type", Integer.valueOf(campaignEx.getImpReportType()));
            contentValues.put("auto_minicard", Integer.valueOf(campaignEx.getAutoShowStoreMiniCard()));
            contentValues.put("mincard_trigger_time", Integer.valueOf(campaignEx.getShowStoreMiniCardDelayTime()));
            contentValues.put("f_a_s_c_s", Integer.valueOf(campaignEx.getFilterAdsShowCallState()));
            contentValues.put("f_a_v_c_s", Integer.valueOf(campaignEx.getFilterAdsVideoCallState()));
            contentValues.put("i_s_c_t", Integer.valueOf(campaignEx.getFilterCallBackState()));
            contentValues.put("r_index", Integer.valueOf(campaignEx.getSecondRequestIndex()));
            contentValues.put("s_show_index", Integer.valueOf(campaignEx.getSecondShowIndex()));
            return getWritableDatabase().insert("campaign", null, contentValues);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
            return -1L;
        }
    }

    public synchronized long a(CampaignEx campaignEx, String str, int i) {
        String str2;
        String[] strArr;
        if (campaignEx == null) {
            return 0L;
        }
        try {
            if (getWritableDatabase() == null) {
                return -1L;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(og.d, campaignEx.getId());
            if (campaignEx.getPv_urls() != null && campaignEx.getPv_urls().size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = campaignEx.getPv_urls().iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                contentValues.put("pv_urls", jSONArray.toString());
            }
            contentValues.put("unitid", str);
            contentValues.put("request_id", campaignEx.getRequestId());
            contentValues.put("n_request_id", campaignEx.getNRid());
            contentValues.put("local_request_id", campaignEx.getLocalRequestId());
            contentValues.put("n_local_request_id", campaignEx.getNLRid());
            contentValues.put("err_type_default_ad", Integer.valueOf(campaignEx.getTyped()));
            contentValues.put("err_reason_default_ad", campaignEx.getReasond());
            contentValues.put("tab", Integer.valueOf(campaignEx.getTab()));
            contentValues.put("package_name", campaignEx.getPackageName());
            contentValues.put("app_name", campaignEx.getAppName());
            contentValues.put("app_desc", campaignEx.getAppDesc());
            contentValues.put("app_size", campaignEx.getSize());
            contentValues.put("image_size", campaignEx.getImageSize());
            contentValues.put("icon_url", campaignEx.getIconUrl());
            contentValues.put("image_url", campaignEx.getImageUrl());
            contentValues.put("impression_url", campaignEx.getImpressionURL());
            contentValues.put("notice_url", campaignEx.getNoticeUrl());
            contentValues.put("download_url", campaignEx.getClickURL());
            contentValues.put("wtick", Integer.valueOf(campaignEx.getWtick()));
            contentValues.put("deeplink_url", campaignEx.getDeepLinkURL());
            contentValues.put("user_activation", Boolean.toString(campaignEx.getUserActivation()));
            contentValues.put("only_impression", campaignEx.getOnlyImpressionURL());
            contentValues.put("c_i", campaignEx.getNetAddress());
            contentValues.put("ac_s", Integer.valueOf(campaignEx.getAc_s()));
            contentValues.put("ac", campaignEx.getAc());
            contentValues.put(je.q1, Long.valueOf(campaignEx.getTimestamp()));
            contentValues.put("template", Integer.valueOf(campaignEx.getTemplate()));
            contentValues.put("click_mode", campaignEx.getClick_mode());
            contentValues.put("landing_type", campaignEx.getLandingType());
            contentValues.put("link_type", Integer.valueOf(campaignEx.getLinkType()));
            contentValues.put("star", Double.valueOf(campaignEx.getRating()));
            contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval()));
            contentValues.put("level", Integer.valueOf(campaignEx.getCacheLevel()));
            contentValues.put("adSource", Integer.valueOf(campaignEx.getType()));
            contentValues.put("ad_call", campaignEx.getAdCall());
            contentValues.put("fc_a", Integer.valueOf(campaignEx.getFca()));
            contentValues.put("fc_b", Integer.valueOf(campaignEx.getFcb()));
            contentValues.put("ad_url_list", campaignEx.getAd_url_list());
            contentValues.put("video_url", campaignEx.getVideoUrlEncode());
            contentValues.put("video_size", Integer.valueOf(campaignEx.getVideoSize()));
            contentValues.put("video_length", Integer.valueOf(campaignEx.getVideoLength()));
            contentValues.put("video_resolution", campaignEx.getVideoResolution());
            contentValues.put("endcard_click_result", Integer.valueOf(campaignEx.getEndcard_click_result()));
            contentValues.put("watch_mile", Integer.valueOf(campaignEx.getWatchMile()));
            contentValues.put("advImp", campaignEx.getAdvImp());
            contentValues.put("bty", Integer.valueOf(campaignEx.getBty()));
            contentValues.put("t_imp", Integer.valueOf(campaignEx.getTImp()));
            contentValues.put("guidelines", campaignEx.getGuidelines());
            contentValues.put("offer_type", Integer.valueOf(campaignEx.getOfferType()));
            contentValues.put("html_url", campaignEx.getHtmlUrl());
            contentValues.put("end_screen_url", campaignEx.getEndScreenUrl());
            contentValues.put("reward_amount", Integer.valueOf(campaignEx.getRewardAmount()));
            contentValues.put("reward_name", campaignEx.getRewardName());
            contentValues.put("reward_play_status", Integer.valueOf(campaignEx.getRewardPlayStatus()));
            contentValues.put("retarget", Integer.valueOf(campaignEx.getRetarget_offer()));
            contentValues.put("native_ad_tracking", campaignEx.getNativeVideoTrackingString());
            contentValues.put("playable_ads_without_video", Integer.valueOf(campaignEx.getPlayable_ads_without_video()));
            contentValues.put("endcard_url", campaignEx.getendcard_url());
            contentValues.put("video_end_type", Integer.valueOf(campaignEx.getVideo_end_type()));
            contentValues.put("md5_file", campaignEx.getVideoMD5Value());
            contentValues.put("nv_t2", Integer.valueOf(campaignEx.getNvT2()));
            contentValues.put("gif_url", campaignEx.getGifUrl());
            if (campaignEx.getRewardTemplateMode() != null) {
                contentValues.put("reward_teamplate", campaignEx.getRewardTemplateMode().d());
            }
            contentValues.put("c_coi", Integer.valueOf(campaignEx.getClickTimeOutInterval()));
            contentValues.put("c_ua", Integer.valueOf(campaignEx.getcUA()));
            contentValues.put("imp_ua", Integer.valueOf(campaignEx.getImpUA()));
            contentValues.put("jm_pd", Integer.valueOf(campaignEx.getJmPd()));
            contentValues.put("is_deleted", Integer.valueOf(campaignEx.getIsDeleted()));
            contentValues.put("is_click", Integer.valueOf(campaignEx.getIsClick()));
            contentValues.put("is_add_sucesful", Integer.valueOf(campaignEx.getIsAddSuccesful()));
            contentValues.put("short_ctime", String.valueOf(System.currentTimeMillis()));
            contentValues.put("ia_icon", campaignEx.getKeyIaIcon());
            contentValues.put("ia_url", campaignEx.getKeyIaUrl());
            contentValues.put("ia_rst", Integer.valueOf(campaignEx.getKeyIaRst()));
            contentValues.put("ia_ori", Integer.valueOf(campaignEx.getKeyIaOri()));
            contentValues.put("ad_type", Integer.valueOf(campaignEx.getAdType()));
            contentValues.put("ia_ext1", campaignEx.getIa_ext1());
            contentValues.put("ia_ext2", campaignEx.getIa_ext2());
            contentValues.put("is_download_zip", Integer.valueOf(campaignEx.getIsDownLoadZip()));
            contentValues.put("ia_cache", campaignEx.getInteractiveCache());
            contentValues.put("oc_time", Integer.valueOf(campaignEx.getOc_time()));
            contentValues.put("oc_type", Integer.valueOf(campaignEx.getOc_type()));
            contentValues.put("t_list", campaignEx.getT_list());
            CampaignEx.a adchoice = campaignEx.getAdchoice();
            if (adchoice != null) {
                contentValues.put("adchoice", adchoice.a());
                contentValues.put("adchoice_size_height", Integer.valueOf(adchoice.e()));
                contentValues.put("adchoice_size_width", Integer.valueOf(adchoice.f()));
            }
            contentValues.put("plct", Long.valueOf(campaignEx.getPlct()));
            contentValues.put("plctb", Long.valueOf(campaignEx.getPlctb()));
            contentValues.put("c_c_time", Long.valueOf(campaignEx.getCandidateCacheTime()));
            contentValues.put("ad_html", campaignEx.getAdHtml());
            contentValues.put("ad_zip", campaignEx.getAdZip());
            contentValues.put("banner_url", campaignEx.getBannerUrl());
            contentValues.put("banner_html", campaignEx.getBannerHtml());
            contentValues.put("creative_id", Long.valueOf(campaignEx.getCreativeId()));
            contentValues.put("vid_crtv_id", Long.valueOf(campaignEx.getVidCrtvId()));
            contentValues.put("ec_crtv_id", Long.valueOf(campaignEx.getEcCrtvId()));
            contentValues.put("ec_temp_id", Long.valueOf(campaignEx.getEcTemplateId()));
            contentValues.put("is_bid_campaign", Boolean.valueOf(campaignEx.isBidCampaign()));
            contentValues.put("bid_token", campaignEx.getBidToken());
            contentValues.put("mraid", campaignEx.getMraid());
            contentValues.put("is_mraid_campaign", Boolean.valueOf(campaignEx.isMraid()));
            contentValues.put("omid", campaignEx.getOmid());
            contentValues.put("mof_tplid", Integer.valueOf(campaignEx.getMof_tplid()));
            contentValues.put("ready_rate", Integer.valueOf(campaignEx.getReady_rate()));
            contentValues.put("ext_data", campaignEx.getExt_data());
            contentValues.put("nscpt", Integer.valueOf(campaignEx.getNscpt()));
            contentValues.put("mof_template_url", campaignEx.getMof_template_url());
            contentValues.put("req_ext_data", campaignEx.getReq_ext_data());
            contentValues.put("readyState", Integer.valueOf(campaignEx.getReadyState()));
            contentValues.put("load_timeout", Integer.valueOf(campaignEx.getLoadTimeoutState()));
            contentValues.put("placement_id", campaignEx.getPlacementId());
            contentValues.put("maitve", Integer.valueOf(campaignEx.getMaitve()));
            contentValues.put("maitve_src", campaignEx.getMaitve_src());
            contentValues.put("flb", Integer.valueOf(campaignEx.getFlb()));
            contentValues.put("flb_skiptime", Integer.valueOf(campaignEx.getFlbSkipTime()));
            contentValues.put("adspace_t", Integer.valueOf(campaignEx.getAdSpaceT()));
            contentValues.put("cbd", Integer.valueOf(campaignEx.getCbd()));
            contentValues.put("vst", Integer.valueOf(campaignEx.getVst()));
            contentValues.put("use_skip_time", Integer.valueOf(campaignEx.getUseSkipTime()));
            contentValues.put("prog_bar", Integer.valueOf(campaignEx.getProgressBarShow()));
            contentValues.put("vcn", Integer.valueOf(campaignEx.getVcn()));
            contentValues.put("token_r", Integer.valueOf(campaignEx.getTokenRule()));
            contentValues.put("encrypt_p", campaignEx.getEncryptPrice());
            contentValues.put("vck_t", Integer.valueOf(campaignEx.getVideoCheckType()));
            contentValues.put("vctn_t", Integer.valueOf(campaignEx.getVideoCtnType()));
            contentValues.put("rs_ignc_r", campaignEx.getRsIgnoreCheckRuleString());
            contentValues.put("view_com_time", Integer.valueOf(campaignEx.getVideoCompleteTime()));
            contentValues.put("tp_offer", Integer.valueOf(campaignEx.getTpOffer()));
            contentValues.put("fac", Integer.valueOf(campaignEx.getFac()));
            contentValues.put("privacy_url", campaignEx.getPrivacyUrl());
            contentValues.put("privacy_button_video", Integer.valueOf(campaignEx.getPrivacyButtonTemplateVisibility()));
            contentValues.put("imp_report_type", Integer.valueOf(campaignEx.getImpReportType()));
            if (campaignEx.getAabEntity() != null) {
                contentValues.put("aab", campaignEx.getAabEntity().toJson().toString());
            }
            contentValues.put("auto_minicard", Integer.valueOf(campaignEx.getAutoShowStoreMiniCard()));
            contentValues.put("mincard_trigger_time", Integer.valueOf(campaignEx.getShowStoreMiniCardDelayTime()));
            contentValues.put("f_a_s_c_s", Integer.valueOf(campaignEx.getFilterAdsShowCallState()));
            contentValues.put("f_a_v_c_s", Integer.valueOf(campaignEx.getFilterAdsVideoCallState()));
            contentValues.put("i_s_c_t", Integer.valueOf(campaignEx.getFilterCallBackState()));
            contentValues.put("r_index", Integer.valueOf(campaignEx.getSecondRequestIndex()));
            contentValues.put("s_show_index", Integer.valueOf(campaignEx.getSecondShowIndex()));
            if (a(campaignEx.getId(), campaignEx.getTab(), str, i, campaignEx.getType(), campaignEx.isBidCampaign())) {
                if (campaignEx.isBidCampaign()) {
                    str2 = "unitid = ? AND is_bid_campaign = 1";
                    strArr = new String[]{str};
                } else {
                    String[] strArr2 = {campaignEx.getId(), str};
                    str2 = "id = ? AND unitid = ? AND is_bid_campaign = 0";
                    strArr = strArr2;
                }
                return getWritableDatabase().update("campaign", contentValues, str2, strArr);
            }
            return getWritableDatabase().insert("campaign", null, contentValues);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
            return -1L;
        }
    }

    public synchronized void a(List<CampaignEx> list, String str) {
        if (list != null) {
            if (list.size() != 0) {
                new Thread(new a(list, str)).start();
            }
        }
    }

    public synchronized int a(String str, long j) {
        int i;
        try {
            com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD == null) {
                gVarD = com.mbridge.msdk.setting.h.b().a();
            }
            long jA0 = gVarD.a0() * 1000;
            b(jA0, str);
            List<CampaignEx> listA = a(str, 0, 0, 1, false);
            if (listA == null || listA.isEmpty()) {
                i = -1;
            } else {
                Iterator<CampaignEx> it = listA.iterator();
                while (it.hasNext()) {
                    if (!it.next().isSpareOffer(j, jA0)) {
                        return 0;
                    }
                }
                i = 1;
            }
            return i;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
            return 0;
        }
    }

    public synchronized boolean a(String str, int i, String str2, int i2, int i3, boolean z) {
        String str3;
        String[] strArr;
        try {
            if (z) {
                str3 = "SELECT id FROM campaign WHERE unitid = ? AND is_bid_campaign = 1";
                strArr = new String[]{str2};
            } else {
                String[] strArr2 = {str, String.valueOf(i), str2, String.valueOf(i2), String.valueOf(i3)};
                str3 = "SELECT id FROM campaign WHERE id= ? AND tab= ? AND unitid = ? AND level = ? AND adSource = ? AND is_bid_campaign = 0";
                strArr = strArr2;
            }
            Cursor cursorRawQuery = getReadableDatabase().rawQuery(str3, strArr);
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                cursorRawQuery.close();
                return true;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public List<CampaignEx> a(String str, int i, int i2, int i3) {
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(String.valueOf(i2));
        arrayList.add(String.valueOf(i3));
        if (i > 0) {
            arrayList.add(String.valueOf(i));
            str2 = " LIMIT ?";
        } else {
            str2 = VersionInfo.MAVEN_GROUP;
        }
        return a("SELECT * FROM campaign WHERE unitid = ? AND level = ? AND adSource = ?" + str2, (String[]) arrayList.toArray(new String[0]));
    }

    public synchronized List<CampaignEx> a(String str, int i, int i2, int i3, boolean z) {
        ArrayList arrayList;
        String str2;
        String str3;
        arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(String.valueOf(i2));
        arrayList.add(String.valueOf(i3));
        if (z) {
            str2 = " WHERE unitid = ? AND level = ? AND adSource = ? AND is_bid_campaign = 1";
        } else {
            str2 = " WHERE unitid = ? AND level = ? AND adSource = ? AND is_bid_campaign = 0";
        }
        str3 = VersionInfo.MAVEN_GROUP;
        if (i > 0) {
            str3 = " LIMIT ?";
            arrayList.add(String.valueOf(i));
        }
        return a("SELECT * FROM campaign" + str2 + str3, (String[]) arrayList.toArray(new String[0]));
    }

    public synchronized List<CampaignEx> a(String str, int i, int i2, int i3, String str2) {
        String str3;
        ArrayList arrayList;
        String str4;
        str3 = (" WHERE unitid = ?  AND level = ?  AND adSource = ?  AND is_bid_campaign = 1") + " AND readyState = '0'";
        arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(String.valueOf(i2));
        arrayList.add(String.valueOf(i3));
        if (!TextUtils.isEmpty(str2)) {
            str3 = str3 + " AND request_id = ? ";
            arrayList.add(str2);
        }
        str4 = VersionInfo.MAVEN_GROUP;
        if (i > 0) {
            str4 = " LIMIT ?";
            arrayList.add(String.valueOf(i));
        }
        return a("SELECT * FROM campaign" + (str3 + " order by ts ASC") + str4, (String[]) arrayList.toArray(new String[0]));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0746 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.database.Cursor] */
    private synchronized List<CampaignEx> a(String str, String[] strArr) {
        Throwable th;
        Exception e;
        ?? r0 = 0;
        try {
            try {
                try {
                    str = getReadableDatabase().rawQuery(str, strArr);
                    if (str != 0) {
                        try {
                            if (str.getCount() > 0) {
                                ArrayList arrayList = new ArrayList();
                                while (str.moveToNext()) {
                                    CampaignEx campaignEx = new CampaignEx();
                                    String string = str.getString(str.getColumnIndex("pv_urls"));
                                    boolean z = false;
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONArray jSONArray = new JSONArray(string);
                                        ArrayList arrayList2 = new ArrayList();
                                        for (int i = 0; i < jSONArray.length(); i++) {
                                            arrayList2.add(jSONArray.getString(i));
                                        }
                                        campaignEx.setPv_urls(arrayList2);
                                    }
                                    campaignEx.setId(str.getString(str.getColumnIndex(og.d)));
                                    campaignEx.setTab(str.getInt(str.getColumnIndex("tab")));
                                    campaignEx.setPackageName(str.getString(str.getColumnIndex("package_name")));
                                    campaignEx.setAppName(str.getString(str.getColumnIndex("app_name")));
                                    campaignEx.setAppDesc(str.getString(str.getColumnIndex("app_desc")));
                                    campaignEx.setSize(str.getString(str.getColumnIndex("app_size")));
                                    campaignEx.setImageSize(str.getString(str.getColumnIndex("image_size")));
                                    campaignEx.setIconUrl(str.getString(str.getColumnIndex("icon_url")));
                                    campaignEx.setImageUrl(str.getString(str.getColumnIndex("image_url")));
                                    campaignEx.setImpressionURL(str.getString(str.getColumnIndex("impression_url")));
                                    campaignEx.setNoticeUrl(str.getString(str.getColumnIndex("notice_url")));
                                    campaignEx.setClickURL(str.getString(str.getColumnIndex("download_url")));
                                    campaignEx.setWtick(str.getInt(str.getColumnIndex("wtick")));
                                    campaignEx.setDeepLinkUrl(str.getString(str.getColumnIndex("deeplink_url")));
                                    campaignEx.setUserActivation(Boolean.parseBoolean(str.getString(str.getColumnIndex("user_activation"))));
                                    campaignEx.setOnlyImpressionURL(str.getString(str.getColumnIndex("only_impression")));
                                    campaignEx.setNetAddress(str.getString(str.getColumnIndex("c_i")));
                                    campaignEx.setAc(str.getString(str.getColumnIndex("ac")));
                                    campaignEx.setAc_s(str.getInt(str.getColumnIndex("ac_s")));
                                    campaignEx.setTemplate(str.getInt(str.getColumnIndex("template")));
                                    campaignEx.setLandingType(str.getString(str.getColumnIndex("landing_type")));
                                    campaignEx.setLinkType(str.getInt(str.getColumnIndex("link_type")));
                                    campaignEx.setClick_mode(str.getString(str.getColumnIndex("click_mode")));
                                    campaignEx.setRating(Double.parseDouble(str.getString(str.getColumnIndex("star"))));
                                    campaignEx.setNumberRating(str.getInt(str.getColumnIndex("number_rating")));
                                    campaignEx.setClickInterval(str.getInt(str.getColumnIndex("cti")));
                                    campaignEx.setTimestamp(str.getLong(str.getColumnIndex(je.q1)));
                                    campaignEx.setCacheLevel(str.getInt(str.getColumnIndex("level")));
                                    campaignEx.setType(str.getInt(str.getColumnIndex("adSource")));
                                    campaignEx.setAdCall(str.getString(str.getColumnIndex("ad_call")));
                                    campaignEx.setFca(str.getInt(str.getColumnIndex("fc_a")));
                                    campaignEx.setFcb(str.getInt(str.getColumnIndex("fc_b")));
                                    campaignEx.setAd_url_list(str.getString(str.getColumnIndex("ad_url_list")));
                                    campaignEx.setVideoLength(str.getInt(str.getColumnIndex("video_length")));
                                    campaignEx.setVideoSize(str.getInt(str.getColumnIndex("video_size")));
                                    campaignEx.setVideoResolution(str.getString(str.getColumnIndex("video_resolution")));
                                    campaignEx.setEndcard_click_result(str.getInt(str.getColumnIndex("endcard_click_result")));
                                    campaignEx.setVideoUrlEncode(str.getString(str.getColumnIndex("video_url")));
                                    campaignEx.setWatchMile(str.getInt(str.getColumnIndex("watch_mile")));
                                    campaignEx.setTImp(str.getInt(str.getColumnIndex("t_imp")));
                                    campaignEx.setBty(str.getInt(str.getColumnIndex("bty")));
                                    campaignEx.setAdvImp(str.getString(str.getColumnIndex("advImp")));
                                    campaignEx.setLocalRequestId(str.getString(str.getColumnIndex("local_request_id")));
                                    campaignEx.setNRid(str.getString(str.getColumnIndex("n_request_id")));
                                    campaignEx.setNLRid(str.getString(str.getColumnIndex("n_local_request_id")));
                                    campaignEx.setTyped(str.getInt(str.getColumnIndex("err_type_default_ad")));
                                    campaignEx.setReasond(str.getString(str.getColumnIndex("err_reason_default_ad")));
                                    campaignEx.setOfferType(str.getInt(str.getColumnIndex("offer_type")));
                                    campaignEx.setGuidelines(str.getString(str.getColumnIndex("guidelines")));
                                    campaignEx.setHtmlUrl(str.getString(str.getColumnIndex("html_url")));
                                    campaignEx.setEndScreenUrl(str.getString(str.getColumnIndex("end_screen_url")));
                                    campaignEx.setRewardName(str.getString(str.getColumnIndex("reward_name")));
                                    campaignEx.setRewardAmount(str.getInt(str.getColumnIndex("reward_amount")));
                                    campaignEx.setRewardPlayStatus(str.getInt(str.getColumnIndex("reward_play_status")));
                                    campaignEx.setRetarget_offer(str.getInt(str.getColumnIndex("retarget")));
                                    campaignEx.setCampaignUnitId(str.getString(str.getColumnIndex("unitid")));
                                    campaignEx.setNativeVideoTracking(CampaignEx.TrackingStr2Object(str.getString(str.getColumnIndex("native_ad_tracking"))));
                                    campaignEx.setNativeVideoTrackingString(str.getString(str.getColumnIndex("native_ad_tracking")));
                                    campaignEx.setVideo_end_type(str.getInt(str.getColumnIndex("video_end_type")));
                                    campaignEx.setendcard_url(str.getString(str.getColumnIndex("endcard_url")));
                                    campaignEx.setPlayable_ads_without_video(str.getInt(str.getColumnIndex("playable_ads_without_video")));
                                    campaignEx.setMof_template_url(str.getString(str.getColumnIndex("mof_template_url")));
                                    campaignEx.setMof_tplid(str.getInt(str.getColumnIndex("mof_tplid")));
                                    campaignEx.setRewardTemplateMode(CampaignEx.c.a(str.getString(str.getColumnIndex("reward_teamplate"))));
                                    campaignEx.setVideoMD5Value(str.getString(str.getColumnIndex("md5_file")));
                                    campaignEx.setGifUrl(str.getString(str.getColumnIndex("gif_url")));
                                    campaignEx.setNvT2(str.getInt(str.getColumnIndex("nv_t2")));
                                    campaignEx.setClickTimeOutInterval(str.getInt(str.getColumnIndex("c_coi")));
                                    campaignEx.setcUA(str.getInt(str.getColumnIndex("c_ua")));
                                    campaignEx.setImpUA(str.getInt(str.getColumnIndex("imp_ua")));
                                    campaignEx.setOc_time(str.getInt(str.getColumnIndex("oc_time")));
                                    campaignEx.setOc_type(str.getInt(str.getColumnIndex("oc_type")));
                                    campaignEx.setT_list(str.getString(str.getColumnIndex("t_list")));
                                    campaignEx.setGhId(str.getString(str.getColumnIndex("gh_id")));
                                    campaignEx.setGhPath(str.getString(str.getColumnIndex("gh_path")));
                                    campaignEx.setBindId(str.getString(str.getColumnIndex("bind_id")));
                                    String string2 = str.getString(str.getColumnIndex("adchoice"));
                                    if (!TextUtils.isEmpty(string2)) {
                                        campaignEx.setAdchoice(CampaignEx.a.c(string2));
                                    }
                                    campaignEx.setAdchoiceSizeHeight(str.getInt(str.getColumnIndex("adchoice_size_height")));
                                    campaignEx.setAdchoiceSizeWidth(str.getInt(str.getColumnIndex("adchoice_size_width")));
                                    campaignEx.setPlct(str.getLong(str.getColumnIndex("plct")));
                                    campaignEx.setPlctb(str.getLong(str.getColumnIndex("plctb")));
                                    campaignEx.setCandidateCacheTime(str.getLong(str.getColumnIndex("c_c_time")));
                                    campaignEx.setAdZip(str.getString(str.getColumnIndex("ad_zip")));
                                    campaignEx.setAdHtml(str.getString(str.getColumnIndex("ad_html")));
                                    campaignEx.setBannerUrl(str.getString(str.getColumnIndex("banner_url")));
                                    campaignEx.setBannerHtml(str.getString(str.getColumnIndex("banner_html")));
                                    campaignEx.setCreativeId(str.getLong(str.getColumnIndex("creative_id")));
                                    campaignEx.setVidCrtvId(str.getLong(str.getColumnIndex("vid_crtv_id")));
                                    campaignEx.setEcCrtvId(str.getLong(str.getColumnIndex("ec_crtv_id")));
                                    campaignEx.setEcTemplateId(str.getLong(str.getColumnIndex("ec_temp_id")));
                                    campaignEx.setIsBidCampaign(str.getInt(str.getColumnIndex("is_bid_campaign")) == 1);
                                    campaignEx.setBidToken(str.getString(str.getColumnIndex("bid_token")));
                                    campaignEx.setAdType(str.getInt(str.getColumnIndex("ad_type")));
                                    campaignEx.setFac(str.getInt(str.getColumnIndex("fac")));
                                    campaignEx.setTpOffer(str.getInt(str.getColumnIndex("tp_offer")));
                                    campaignEx.setMraid(str.getString(str.getColumnIndex("mraid")));
                                    if (str.getInt(str.getColumnIndex("is_mraid_campaign")) == 1) {
                                        z = true;
                                    }
                                    campaignEx.setIsMraid(z);
                                    campaignEx.setOmid(str.getString(str.getColumnIndex("omid")));
                                    campaignEx.setReady_rate(str.getInt(str.getColumnIndex("ready_rate")));
                                    campaignEx.setExt_data(str.getString(str.getColumnIndex("ext_data")));
                                    campaignEx.setNscpt(str.getInt(str.getColumnIndex("nscpt")));
                                    campaignEx.setReq_ext_data(str.getString(str.getColumnIndex("req_ext_data")));
                                    campaignEx.setReadyState(str.getInt(str.getColumnIndex("readyState")));
                                    campaignEx.setLoadTimeoutState(str.getInt(str.getColumnIndex("load_timeout")));
                                    campaignEx.setPlacementId(str.getString(str.getColumnIndex("placement_id")));
                                    campaignEx.setMaitve(str.getInt(str.getColumnIndex("maitve")));
                                    campaignEx.setMaitve_src(str.getString(str.getColumnIndex("maitve_src")));
                                    campaignEx.setFlb(str.getInt(str.getColumnIndex("flb")));
                                    campaignEx.setFlbSkipTime(str.getInt(str.getColumnIndex("flb_skiptime")));
                                    campaignEx.setCbd(str.getInt(str.getColumnIndex("cbd")));
                                    campaignEx.setVst(str.getInt(str.getColumnIndex("vst")));
                                    campaignEx.setUseSkipTime(str.getInt(str.getColumnIndex("use_skip_time")));
                                    campaignEx.setProgressBarShow(str.getColumnIndex("prog_bar"));
                                    campaignEx.setAdSpaceT(str.getInt(str.getColumnIndex("adspace_t")));
                                    campaignEx.setVcn(str.getInt(str.getColumnIndex("vcn")));
                                    campaignEx.setTokenRule(str.getInt(str.getColumnIndex("token_r")));
                                    campaignEx.setEncryptPrice(str.getString(str.getColumnIndex("encrypt_p")));
                                    campaignEx.setVideoCheckType(str.getInt(str.getColumnIndex("vck_t")));
                                    campaignEx.setVideoCtnType(str.getInt(str.getColumnIndex("vctn_t")));
                                    campaignEx.setRsIgnoreCheckRuleByString(str.getString(str.getColumnIndex("rs_ignc_r")));
                                    campaignEx.setVideoCompleteTime(str.getInt(str.getColumnIndex("view_com_time")));
                                    campaignEx.setAabEntity(AabEntity.parser(str.getString(str.getColumnIndex("aab"))));
                                    campaignEx.setPrivacyUrl(str.getString(str.getColumnIndex("privacy_url")));
                                    campaignEx.setPrivacyButtonTemplateVisibility(str.getInt(str.getColumnIndex("privacy_button_video")));
                                    campaignEx.setImpReportType(str.getColumnIndex("imp_report_type"));
                                    campaignEx.setAutoShowStoreMiniCard(str.getInt(str.getColumnIndex("auto_minicard")));
                                    campaignEx.setShowStoreMiniCardDelayTime(str.getInt(str.getColumnIndex("mincard_trigger_time")));
                                    campaignEx.setFilterAdsVideoCallState(str.getInt(str.getColumnIndex("f_a_v_c_s")));
                                    campaignEx.setSecondRequestIndex(str.getInt(str.getColumnIndex("r_index")));
                                    campaignEx.setSecondShowIndex(str.getInt(str.getColumnIndex("s_show_index")));
                                    campaignEx.setFilterCallBackState(str.getInt(str.getColumnIndex("i_s_c_t")));
                                    campaignEx.setFilterAdsShowCallState(str.getInt(str.getColumnIndex("f_a_s_c_s")));
                                    arrayList.add(campaignEx);
                                }
                                str.close();
                                return arrayList;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            if (MBridgeConstans.DEBUG) {
                                o0.b("CampaignDao", e.getLocalizedMessage());
                            }
                            if (str != 0) {
                                str.close();
                            }
                        }
                    }
                    if (str != 0) {
                        str.close();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Exception e3) {
                e = e3;
                str = 0;
            } catch (Throwable th3) {
                th = th3;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            r0 = str;
        }
    }

    private CampaignEx a(Cursor cursor) {
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        CampaignEx campaignEx = new CampaignEx();
        try {
            String string = cursor.getString(cursor.getColumnIndex("pv_urls"));
            if (!TextUtils.isEmpty(string)) {
                JSONArray jSONArray = new JSONArray(string);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                campaignEx.setPv_urls(arrayList);
            }
        } catch (JSONException e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDao", e.getLocalizedMessage());
            }
        }
        campaignEx.setId(cursor.getString(cursor.getColumnIndex(og.d)));
        campaignEx.setTab(cursor.getInt(cursor.getColumnIndex("tab")));
        campaignEx.setPackageName(cursor.getString(cursor.getColumnIndex("package_name")));
        campaignEx.setAppName(cursor.getString(cursor.getColumnIndex("app_name")));
        campaignEx.setAppDesc(cursor.getString(cursor.getColumnIndex("app_desc")));
        campaignEx.setSize(cursor.getString(cursor.getColumnIndex("app_size")));
        campaignEx.setImageSize(cursor.getString(cursor.getColumnIndex("image_size")));
        campaignEx.setIconUrl(cursor.getString(cursor.getColumnIndex("icon_url")));
        campaignEx.setImageUrl(cursor.getString(cursor.getColumnIndex("image_url")));
        campaignEx.setImpressionURL(cursor.getString(cursor.getColumnIndex("impression_url")));
        campaignEx.setNoticeUrl(cursor.getString(cursor.getColumnIndex("notice_url")));
        campaignEx.setClickURL(cursor.getString(cursor.getColumnIndex("download_url")));
        campaignEx.setWtick(cursor.getInt(cursor.getColumnIndex("wtick")));
        campaignEx.setDeepLinkUrl(cursor.getString(cursor.getColumnIndex("deeplink_url")));
        campaignEx.setUserActivation(Boolean.parseBoolean(cursor.getString(cursor.getColumnIndex("user_activation"))));
        campaignEx.setOnlyImpressionURL(cursor.getString(cursor.getColumnIndex("only_impression")));
        campaignEx.setNetAddress(cursor.getString(cursor.getColumnIndex("c_i")));
        campaignEx.setAc(cursor.getString(cursor.getColumnIndex("ac")));
        campaignEx.setAc_s(cursor.getInt(cursor.getColumnIndex("ac_s")));
        campaignEx.setTemplate(cursor.getInt(cursor.getColumnIndex("template")));
        campaignEx.setLandingType(cursor.getString(cursor.getColumnIndex("landing_type")));
        campaignEx.setLinkType(cursor.getInt(cursor.getColumnIndex("link_type")));
        campaignEx.setClick_mode(cursor.getString(cursor.getColumnIndex("click_mode")));
        campaignEx.setRating(Double.parseDouble(cursor.getString(cursor.getColumnIndex("star"))));
        campaignEx.setNumberRating(cursor.getInt(cursor.getColumnIndex("number_rating")));
        campaignEx.setClickInterval(cursor.getInt(cursor.getColumnIndex("cti")));
        campaignEx.setTimestamp(cursor.getLong(cursor.getColumnIndex(je.q1)));
        campaignEx.setCacheLevel(cursor.getInt(cursor.getColumnIndex("level")));
        campaignEx.setAdCall(cursor.getString(cursor.getColumnIndex("ad_call")));
        campaignEx.setFcb(cursor.getInt(cursor.getColumnIndex("fc_b")));
        campaignEx.setAd_url_list(cursor.getString(cursor.getColumnIndex("ad_url_list")));
        campaignEx.setVideoLength(cursor.getInt(cursor.getColumnIndex("video_length")));
        campaignEx.setVideoSize(cursor.getInt(cursor.getColumnIndex("video_size")));
        campaignEx.setVideoResolution(cursor.getString(cursor.getColumnIndex("video_resolution")));
        campaignEx.setEndcard_click_result(cursor.getInt(cursor.getColumnIndex("endcard_click_result")));
        campaignEx.setVideoUrlEncode(cursor.getString(cursor.getColumnIndex("video_url")));
        campaignEx.setWatchMile(cursor.getInt(cursor.getColumnIndex("watch_mile")));
        campaignEx.setTImp(cursor.getInt(cursor.getColumnIndex("t_imp")));
        campaignEx.setBty(cursor.getInt(cursor.getColumnIndex("bty")));
        campaignEx.setAdvImp(cursor.getString(cursor.getColumnIndex("advImp")));
        campaignEx.setLocalRequestId(cursor.getString(cursor.getColumnIndex("local_request_id")));
        campaignEx.setNRid(cursor.getString(cursor.getColumnIndex("n_request_id")));
        campaignEx.setNLRid(cursor.getString(cursor.getColumnIndex("n_local_request_id")));
        campaignEx.setTyped(cursor.getInt(cursor.getColumnIndex("err_type_default_ad")));
        campaignEx.setReasond(cursor.getString(cursor.getColumnIndex("err_reason_default_ad")));
        campaignEx.setGuidelines(cursor.getString(cursor.getColumnIndex("guidelines")));
        campaignEx.setOfferType(cursor.getInt(cursor.getColumnIndex("offer_type")));
        campaignEx.setHtmlUrl(cursor.getString(cursor.getColumnIndex("html_url")));
        campaignEx.setGuidelines(cursor.getString(cursor.getColumnIndex("guidelines")));
        campaignEx.setHtmlUrl(cursor.getString(cursor.getColumnIndex("html_url")));
        campaignEx.setEndScreenUrl(cursor.getString(cursor.getColumnIndex("end_screen_url")));
        campaignEx.setRewardName(cursor.getString(cursor.getColumnIndex("reward_name")));
        campaignEx.setRewardAmount(cursor.getInt(cursor.getColumnIndex("reward_amount")));
        campaignEx.setRewardPlayStatus(cursor.getInt(cursor.getColumnIndex("reward_play_status")));
        campaignEx.setRetarget_offer(cursor.getInt(cursor.getColumnIndex("retarget")));
        campaignEx.setCampaignUnitId(cursor.getString(cursor.getColumnIndex("unitid")));
        campaignEx.setNativeVideoTracking(CampaignEx.TrackingStr2Object(cursor.getString(cursor.getColumnIndex("native_ad_tracking"))));
        campaignEx.setNativeVideoTrackingString(cursor.getString(cursor.getColumnIndex("native_ad_tracking")));
        campaignEx.setVideo_end_type(cursor.getInt(cursor.getColumnIndex("video_end_type")));
        campaignEx.setendcard_url(cursor.getString(cursor.getColumnIndex("endcard_url")));
        campaignEx.setPlayable_ads_without_video(cursor.getInt(cursor.getColumnIndex("playable_ads_without_video")));
        campaignEx.setMof_template_url(cursor.getString(cursor.getColumnIndex("mof_template_url")));
        campaignEx.setMof_tplid(cursor.getInt(cursor.getColumnIndex("mof_tplid")));
        campaignEx.setRewardTemplateMode(CampaignEx.c.a(cursor.getString(cursor.getColumnIndex("reward_teamplate"))));
        campaignEx.setVideoMD5Value(cursor.getString(cursor.getColumnIndex("md5_file")));
        campaignEx.setGifUrl(cursor.getString(cursor.getColumnIndex("gif_url")));
        campaignEx.setNvT2(cursor.getInt(cursor.getColumnIndex("nv_t2")));
        campaignEx.setClickTimeOutInterval(cursor.getInt(cursor.getColumnIndex("c_coi")));
        campaignEx.setcUA(cursor.getInt(cursor.getColumnIndex("c_ua")));
        campaignEx.setImpUA(cursor.getInt(cursor.getColumnIndex("imp_ua")));
        campaignEx.setJmPd(cursor.getInt(cursor.getColumnIndex("jm_pd")));
        campaignEx.setIsDeleted(cursor.getInt(cursor.getColumnIndex("is_deleted")));
        campaignEx.setIsClick(cursor.getInt(cursor.getColumnIndex("is_click")));
        campaignEx.setIsAddSuccesful(cursor.getInt(cursor.getColumnIndex("is_add_sucesful")));
        campaignEx.setIsDownLoadZip(cursor.getInt(cursor.getColumnIndex("is_download_zip")));
        campaignEx.setInteractiveCache(cursor.getString(cursor.getColumnIndex("ia_cache")));
        campaignEx.setKeyIaOri(cursor.getInt(cursor.getColumnIndex("ia_ori")));
        campaignEx.setAdType(cursor.getInt(cursor.getColumnIndex("ad_type")));
        campaignEx.setFac(cursor.getInt(cursor.getColumnIndex("fac")));
        campaignEx.setTpOffer(cursor.getInt(cursor.getColumnIndex("tp_offer")));
        campaignEx.setIa_ext1(cursor.getString(cursor.getColumnIndex("ia_ext1")));
        campaignEx.setIa_ext2(cursor.getString(cursor.getColumnIndex("ia_ext2")));
        campaignEx.setKeyIaRst(cursor.getInt(cursor.getColumnIndex("ia_rst")));
        campaignEx.setKeyIaUrl(cursor.getString(cursor.getColumnIndex("ia_url")));
        campaignEx.setKeyIaIcon(cursor.getString(cursor.getColumnIndex("ia_icon")));
        campaignEx.setOc_time(cursor.getInt(cursor.getColumnIndex("oc_time")));
        campaignEx.setOc_type(cursor.getInt(cursor.getColumnIndex("oc_type")));
        campaignEx.setT_list(cursor.getString(cursor.getColumnIndex("t_list")));
        campaignEx.setGhId(cursor.getString(cursor.getColumnIndex("gh_id")));
        campaignEx.setGhPath(cursor.getString(cursor.getColumnIndex("gh_path")));
        campaignEx.setBindId(cursor.getString(cursor.getColumnIndex("bind_id")));
        String string2 = cursor.getString(cursor.getColumnIndex("adchoice"));
        if (!TextUtils.isEmpty(string2)) {
            campaignEx.setAdchoice(CampaignEx.a.c(string2));
        }
        campaignEx.setAdchoiceSizeHeight(cursor.getInt(cursor.getColumnIndex("adchoice_size_height")));
        campaignEx.setAdchoiceSizeWidth(cursor.getInt(cursor.getColumnIndex("adchoice_size_width")));
        campaignEx.setPlct(cursor.getLong(cursor.getColumnIndex("plct")));
        campaignEx.setPlctb(cursor.getLong(cursor.getColumnIndex("plctb")));
        campaignEx.setCandidateCacheTime(cursor.getLong(cursor.getColumnIndex("c_c_time")));
        campaignEx.setAdZip(cursor.getString(cursor.getColumnIndex("ad_zip")));
        campaignEx.setAdHtml(cursor.getString(cursor.getColumnIndex("ad_html")));
        campaignEx.setBannerUrl(cursor.getString(cursor.getColumnIndex("banner_url")));
        campaignEx.setBannerHtml(cursor.getString(cursor.getColumnIndex("banner_html")));
        campaignEx.setCreativeId(cursor.getLong(cursor.getColumnIndex("creative_id")));
        campaignEx.setVidCrtvId(cursor.getLong(cursor.getColumnIndex("vid_crtv_id")));
        campaignEx.setEcCrtvId(cursor.getLong(cursor.getColumnIndex("ec_crtv_id")));
        campaignEx.setEcTemplateId(cursor.getLong(cursor.getColumnIndex("ec_temp_id")));
        campaignEx.setIsBidCampaign(cursor.getInt(cursor.getColumnIndex("is_bid_campaign")) == 1);
        campaignEx.setBidToken(cursor.getString(cursor.getColumnIndex("bid_token")));
        campaignEx.setMraid(cursor.getString(cursor.getColumnIndex("mraid")));
        campaignEx.setIsMraid(cursor.getInt(cursor.getColumnIndex("is_mraid_campaign")) == 1);
        campaignEx.setOmid(cursor.getString(cursor.getColumnIndex("omid")));
        campaignEx.setReady_rate(cursor.getInt(cursor.getColumnIndex("ready_rate")));
        campaignEx.setExt_data(cursor.getString(cursor.getColumnIndex("ext_data")));
        campaignEx.setNscpt(cursor.getInt(cursor.getColumnIndex("nscpt")));
        campaignEx.setReq_ext_data(cursor.getString(cursor.getColumnIndex("req_ext_data")));
        campaignEx.setReadyState(cursor.getInt(cursor.getColumnIndex("readyState")));
        campaignEx.setLoadTimeoutState(cursor.getInt(cursor.getColumnIndex("load_timeout")));
        campaignEx.setPlacementId(cursor.getString(cursor.getColumnIndex("placement_id")));
        campaignEx.setMaitve(cursor.getInt(cursor.getColumnIndex("maitve")));
        campaignEx.setMaitve_src(cursor.getString(cursor.getColumnIndex("maitve_src")));
        campaignEx.setFlb(cursor.getInt(cursor.getColumnIndex("flb")));
        campaignEx.setFlbSkipTime(cursor.getInt(cursor.getColumnIndex("flb_skiptime")));
        campaignEx.setCbd(cursor.getInt(cursor.getColumnIndex("cbd")));
        campaignEx.setVst(cursor.getInt(cursor.getColumnIndex("vst")));
        campaignEx.setUseSkipTime(cursor.getInt(cursor.getColumnIndex("use_skip_time")));
        campaignEx.setProgressBarShow(cursor.getColumnIndex("prog_bar"));
        campaignEx.setAdSpaceT(cursor.getInt(cursor.getColumnIndex("adspace_t")));
        campaignEx.setVcn(cursor.getInt(cursor.getColumnIndex("vcn")));
        campaignEx.setTokenRule(cursor.getInt(cursor.getColumnIndex("token_r")));
        campaignEx.setEncryptPrice(cursor.getString(cursor.getColumnIndex("encrypt_p")));
        campaignEx.setVideoCheckType(cursor.getInt(cursor.getColumnIndex("vck_t")));
        campaignEx.setVideoCtnType(cursor.getInt(cursor.getColumnIndex("vctn_t")));
        campaignEx.setRsIgnoreCheckRuleByString(cursor.getString(cursor.getColumnIndex("rs_ignc_r")));
        campaignEx.setVideoCompleteTime(cursor.getInt(cursor.getColumnIndex("view_com_time")));
        campaignEx.setAabEntity(AabEntity.parser(cursor.getString(cursor.getColumnIndex("aab"))));
        campaignEx.setPrivacyUrl(cursor.getString(cursor.getColumnIndex("privacy_url")));
        campaignEx.setPrivacyButtonTemplateVisibility(cursor.getInt(cursor.getColumnIndex("privacy_button_video")));
        campaignEx.setImpReportType(cursor.getColumnIndex("imp_report_type"));
        campaignEx.setAutoShowStoreMiniCard(cursor.getInt(cursor.getColumnIndex("auto_minicard")));
        campaignEx.setShowStoreMiniCardDelayTime(cursor.getInt(cursor.getColumnIndex("mincard_trigger_time")));
        campaignEx.setFilterAdsVideoCallState(cursor.getInt(cursor.getColumnIndex("f_a_v_c_s")));
        campaignEx.setSecondRequestIndex(cursor.getInt(cursor.getColumnIndex("r_index")));
        campaignEx.setSecondShowIndex(cursor.getInt(cursor.getColumnIndex("s_show_index")));
        campaignEx.setFilterCallBackState(cursor.getInt(cursor.getColumnIndex("i_s_c_t")));
        campaignEx.setFilterAdsShowCallState(cursor.getInt(cursor.getColumnIndex("f_a_s_c_s")));
        return campaignEx;
    }

    public synchronized void a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                String[] strArr = {str, str2};
                ContentValues contentValues = new ContentValues();
                contentValues.put("readyState", (Integer) 2);
                getWritableDatabase().update("campaign", contentValues, "unitid = ? AND bid_token = ? AND bid_token IS NOT NULL", strArr);
            }
        } catch (Exception e) {
            o0.b("CampaignDao", e.getLocalizedMessage());
        }
    }
}
