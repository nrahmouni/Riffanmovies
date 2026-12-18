package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.y0;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VideoReportDataDao.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class n extends a<com.mbridge.msdk.foundation.entity.m> {
    private static final String a = "com.mbridge.msdk.foundation.db.n";
    private static n b;

    public static n a(f fVar) {
        if (b == null) {
            synchronized (n.class) {
                if (b == null) {
                    b = new n(fVar);
                }
            }
        }
        return b;
    }

    private n(f fVar) {
        super(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0024 */
    public synchronized int a() {
        int i;
        Cursor cursorRawQuery = null;
        i = 0;
        try {
            try {
                cursorRawQuery = getReadableDatabase().rawQuery("select count(*) from reward_report", null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    i = cursorRawQuery.getInt(0);
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused2) {
                    }
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0342 */
    /* JADX WARN: Code duplicated, block: B:119:0x034a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v16, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v17, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public synchronized List<com.mbridge.msdk.foundation.entity.m> a(String str) {
        Throwable th;
        ?? r10;
        Exception e;
        ?? Query;
        ?? r13;
        ?? string;
        ArrayList arrayList;
        ?? r16;
        com.mbridge.msdk.foundation.entity.m mVar;
        com.mbridge.msdk.foundation.entity.m mVar2;
        ArrayList arrayList2;
        String str2 = str;
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        Query = getReadableDatabase().query("reward_report", null, "key=?", new String[]{str2}, null, null, null);
                        if (Query != 0) {
                            try {
                                if (Query.getCount() > 0) {
                                    ArrayList arrayList3 = new ArrayList();
                                    Query = Query;
                                    while (Query.moveToNext()) {
                                        String string2 = Query.getString(Query.getColumnIndex("key"));
                                        int i = Query.getInt(Query.getColumnIndex("networkType"));
                                        string = Query.getString(Query.getColumnIndex("network_str"));
                                        Query.getInt(Query.getColumnIndex("isCompleteView"));
                                        Query.getInt(Query.getColumnIndex("watchedMillis"));
                                        int i2 = Query.getInt(Query.getColumnIndex("videoLength"));
                                        String string3 = Query.getString(Query.getColumnIndex("offerUrl"));
                                        String string4 = Query.getString(Query.getColumnIndex("reason"));
                                        int i3 = Query.getInt(Query.getColumnIndex("result"));
                                        String string5 = Query.getString(Query.getColumnIndex("duration"));
                                        int i4 = Query.getInt(Query.getColumnIndex("videoSize"));
                                        String string6 = Query.getString(Query.getColumnIndex("campaignId"));
                                        String string7 = Query.getString(Query.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL));
                                        String string8 = Query.getString(Query.getColumnIndex(CampaignEx.JSON_KEY_CAMPAIGN_UNITID));
                                        String string9 = Query.getString(Query.getColumnIndex("rid"));
                                        String string10 = Query.getString(Query.getColumnIndex("rid_n"));
                                        String string11 = Query.getString(Query.getColumnIndex(CampaignEx.KEY_AD_TYPE));
                                        String string12 = Query.getString(Query.getColumnIndex("resource_type"));
                                        String string13 = Query.getString(Query.getColumnIndex("device_id"));
                                        String string14 = Query.getString(Query.getColumnIndex("creative"));
                                        int i5 = Query.getInt(Query.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T));
                                        try {
                                            try {
                                                if (str2.equals("2000021")) {
                                                    mVar2 = new com.mbridge.msdk.foundation.entity.m(string2, i, string3, string4, string);
                                                    mVar2.b(string6);
                                                    mVar2.v(string7);
                                                    mVar2.n(string9);
                                                    mVar2.o(string10);
                                                    mVar2.u(string8);
                                                    string = Query;
                                                    arrayList = arrayList3;
                                                } else if (str2.equals("2000022")) {
                                                    arrayList = arrayList3;
                                                    mVar2 = new com.mbridge.msdk.foundation.entity.m(string2, i, i2, string3, i3, string5, i4, string);
                                                    mVar2.b(string6);
                                                    mVar2.v(string7);
                                                    mVar2.n(string9);
                                                    mVar2.u(string8);
                                                    mVar2.m(string4);
                                                    mVar2.o(string10);
                                                    mVar2.a(string11);
                                                    string = Query;
                                                } else {
                                                    arrayList = arrayList3;
                                                    if (str2.equals("2000025")) {
                                                        mVar2 = new com.mbridge.msdk.foundation.entity.m(string2, i, i2, string3, i3, string5, i4, string);
                                                        string = Query;
                                                    } else if (str2.equals("2000024")) {
                                                        mVar2 = new com.mbridge.msdk.foundation.entity.m(string2, i, string3, string4, string);
                                                        string = Query;
                                                    } else if ("2000039".equals(str2)) {
                                                        mVar2 = new com.mbridge.msdk.foundation.entity.m(Query.getString(Query.getColumnIndex("h5_click_data")));
                                                        string = Query;
                                                    } else if ("2000043".equals(str2)) {
                                                        try {
                                                            r16 = Query;
                                                            mVar2 = mVar;
                                                            try {
                                                                mVar = new com.mbridge.msdk.foundation.entity.m(str, i3, string5, Query.getString(Query.getColumnIndex(CampaignEx.ENDCARD_URL)), string6, string8, string4, Query.getString(Query.getColumnIndex("type")));
                                                                mVar2.n(string9);
                                                                mVar2.o(string10);
                                                                if (!TextUtils.isEmpty(string6)) {
                                                                    mVar2.b(string6);
                                                                }
                                                                mVar2.a(i5);
                                                                mVar2.a(string11);
                                                                mVar2.p(string12);
                                                                mVar2.d(string13);
                                                                mVar2.c(string14);
                                                                str2 = str;
                                                                string = r16;
                                                            } catch (Exception e2) {
                                                                e = e2;
                                                                Query = r16;
                                                                e.printStackTrace();
                                                                o0.b(a, e.getMessage());
                                                                r13 = Query;
                                                                if (Query != 0) {
                                                                    try {
                                                                        r13.close();
                                                                    } catch (Exception unused) {
                                                                    }
                                                                }
                                                                return null;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                r10 = r16;
                                                                if (r10 != 0) {
                                                                    try {
                                                                        r10.close();
                                                                    } catch (Exception unused2) {
                                                                    }
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            r16 = Query;
                                                        }
                                                    } else {
                                                        ?? r17 = Query;
                                                        try {
                                                            str2 = str;
                                                            if ("2000045".equals(str2)) {
                                                                mVar2 = new com.mbridge.msdk.foundation.entity.m();
                                                                mVar2.j(str2);
                                                                mVar2.c(i);
                                                                mVar2.d(i3);
                                                                mVar2.b(string6);
                                                                ?? r7 = r17;
                                                                mVar2.t(r7.getString(r7.getColumnIndex("template_url")));
                                                                mVar2.m(string4);
                                                                mVar2.n(string9);
                                                                mVar2.o(string10);
                                                                mVar2.u(string8);
                                                                string = r7;
                                                            } else {
                                                                ?? r8 = r17;
                                                                if ("2000044".equals(str2)) {
                                                                    mVar2 = new com.mbridge.msdk.foundation.entity.m();
                                                                    mVar2.j(str2);
                                                                    mVar2.c(i);
                                                                    mVar2.b(string6);
                                                                    mVar2.i(r8.getString(r8.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_URL)));
                                                                    mVar2.m(string4);
                                                                    mVar2.n(string9);
                                                                    mVar2.o(string10);
                                                                    mVar2.u(string8);
                                                                    string = r8;
                                                                } else if ("2000054".equals(str2)) {
                                                                    mVar2 = new com.mbridge.msdk.foundation.entity.m();
                                                                    mVar2.j(str2);
                                                                    mVar2.p(string12);
                                                                    mVar2.u(string8);
                                                                    mVar2.d(string13);
                                                                    mVar2.a(string11);
                                                                    mVar2.b(string6);
                                                                    mVar2.n(string9);
                                                                    mVar2.o(string10);
                                                                    mVar2.d(i3);
                                                                    mVar2.m(string4);
                                                                    mVar2.c(i);
                                                                    mVar2.c(string14);
                                                                    mVar2.a(i5);
                                                                    string = r8;
                                                                } else {
                                                                    mVar2 = null;
                                                                    string = r8;
                                                                }
                                                            }
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            string = r17;
                                                            Query = string;
                                                            e.printStackTrace();
                                                            o0.b(a, e.getMessage());
                                                            r13 = Query;
                                                            if (Query != 0) {
                                                                try {
                                                                    r13.close();
                                                                } catch (Exception unused3) {
                                                                }
                                                            }
                                                            return null;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            string = r17;
                                                            r10 = string;
                                                            if (r10 != 0) {
                                                                try {
                                                                    r10.close();
                                                                } catch (Exception unused4) {
                                                                }
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                if (mVar2 != null) {
                                                    arrayList2 = arrayList;
                                                    arrayList2.add(mVar2);
                                                } else {
                                                    arrayList2 = arrayList;
                                                }
                                                int i6 = string.getInt(string.getColumnIndex("id"));
                                                getWritableDatabase().delete("reward_report", "id = ?", new String[]{i6 + ""});
                                                arrayList3 = arrayList2;
                                                Query = string;
                                            } catch (Exception e5) {
                                                e = e5;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    }
                                    ArrayList arrayList4 = arrayList3;
                                    try {
                                        Query.close();
                                    } catch (Exception unused5) {
                                    }
                                    return arrayList4;
                                }
                            } catch (Exception e7) {
                                e = e7;
                            } catch (Throwable th6) {
                                th = th6;
                                string = Query;
                            }
                        }
                        if (Query != 0) {
                            r13 = Query;
                            try {
                                r13.close();
                            } catch (Exception unused6) {
                            }
                        }
                    } catch (Exception e8) {
                        e = e8;
                        Query = 0;
                    } catch (Throwable th7) {
                        th = th7;
                        r10 = 0;
                    }
                }
                return null;
            } catch (Throwable th8) {
                th = th8;
                r10 = Query;
            }
        }
    }

    public synchronized long a(com.mbridge.msdk.foundation.entity.m mVar) {
        if (mVar != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("key", mVar.n());
                contentValues.put("networkType", Integer.valueOf(mVar.q()));
                contentValues.put("network_str", mVar.r());
                contentValues.put("isCompleteView", Integer.valueOf(mVar.m()));
                contentValues.put("watchedMillis", Integer.valueOf(mVar.F()));
                contentValues.put("videoLength", Integer.valueOf(mVar.C()));
                if (!TextUtils.isEmpty(mVar.s())) {
                    contentValues.put("offerUrl", mVar.s());
                }
                if (!TextUtils.isEmpty(mVar.t())) {
                    contentValues.put("reason", URLEncoder.encode(mVar.t(), "utf-8"));
                }
                contentValues.put("result", Integer.valueOf(mVar.x()));
                contentValues.put("duration", mVar.g());
                contentValues.put("videoSize", Long.valueOf(mVar.D()));
                contentValues.put("type", mVar.h());
                String strI = mVar.i();
                if (!TextUtils.isEmpty(strI)) {
                    contentValues.put(CampaignEx.ENDCARD_URL, strI);
                }
                String strE = mVar.E();
                if (!TextUtils.isEmpty(strE)) {
                    contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, strE);
                }
                String strU = mVar.u();
                if (!TextUtils.isEmpty(strU)) {
                    contentValues.put("rid", strU);
                }
                String strV = mVar.v();
                if (!TextUtils.isEmpty(strV)) {
                    contentValues.put("rid_n", strV);
                }
                String strZ = mVar.z();
                if (!TextUtils.isEmpty(strZ)) {
                    contentValues.put("template_url", strZ);
                }
                String strL = mVar.l();
                if (!TextUtils.isEmpty(strL)) {
                    contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, strL);
                }
                String strA = mVar.a();
                if (!TextUtils.isEmpty(strA)) {
                    contentValues.put(CampaignEx.KEY_AD_TYPE, URLEncoder.encode(strA, "utf-8"));
                }
                contentValues.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, mVar.B());
                contentValues.put("campaignId", mVar.d());
                if ("2000039".equals(mVar.n())) {
                    String strB = o.b(mVar);
                    if (y0.b(strB)) {
                        contentValues.put("h5_click_data", strB);
                    }
                }
                String strW = mVar.w();
                if (!TextUtils.isEmpty(strW)) {
                    contentValues.put("resource_type", URLEncoder.encode(strW, "utf-8"));
                }
                String strF = mVar.f();
                if (!TextUtils.isEmpty(strF)) {
                    contentValues.put("device_id", URLEncoder.encode(strF, "utf-8"));
                }
                String strE2 = mVar.e();
                if (!TextUtils.isEmpty(strE2)) {
                    contentValues.put("creative", URLEncoder.encode(strE2, "utf-8"));
                }
                contentValues.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(mVar.b()));
                return getWritableDatabase().insert("reward_report", null, contentValues);
            } catch (Exception e) {
                o0.b(a, e.getMessage());
                return -1L;
            }
        }
        return -1L;
    }
}
