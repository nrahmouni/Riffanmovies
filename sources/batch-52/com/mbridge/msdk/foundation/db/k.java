package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.o0;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReplaceTempDao.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class k extends a {
    private static String a = "ReplaceTempDao";
    private static k b;

    public static k a(f fVar) {
        if (b == null) {
            synchronized (e.class) {
                if (b == null) {
                    b = new k(fVar);
                }
            }
        }
        return b;
    }

    private k(f fVar) {
        super(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005a */
    public JSONObject b(String str) {
        JSONObject jSONObject = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM c_replace_temp WHERE d_key = ? ", new String[]{str});
        try {
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                jSONObject = new JSONObject();
                while (cursorRawQuery.moveToNext()) {
                    jSONObject = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("d_value")));
                }
            } else if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused) {
                }
            }
            if (cursorRawQuery != null) {
            }
        } catch (Throwable th) {
            try {
                o0.b(a, th.getMessage());
            } finally {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return jSONObject;
    }

    public void a(String str, JSONObject jSONObject) {
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("d_key", str);
            contentValues.put("d_value", jSONObject.toString());
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            if (!a(str)) {
                getWritableDatabase().insert("c_replace_temp", null, contentValues);
            } else {
                getWritableDatabase().update("c_replace_temp", contentValues, "d_key = ? ", new String[]{str});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean a(String str) {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT d_value FROM c_replace_temp WHERE d_key= ? ", new String[]{str});
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            try {
                cursorRawQuery.close();
            } catch (Exception unused) {
            }
            return true;
        }
        if (cursorRawQuery != null) {
            try {
                cursorRawQuery.close();
            } catch (Exception unused2) {
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0064 */
    public JSONObject a() {
        Throwable th;
        JSONObject jSONObject;
        a(7);
        JSONObject jSONObject2 = null;
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM c_replace_temp", null);
        try {
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                jSONObject = new JSONObject();
                while (cursorRawQuery.moveToNext()) {
                    try {
                        jSONObject.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("d_key")), new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("d_value"))));
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            o0.b(a, th.getMessage());
                        } finally {
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
                jSONObject2 = jSONObject;
            } else if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            jSONObject = jSONObject2;
            if (cursorRawQuery != null) {
            }
        } catch (Throwable th3) {
            JSONObject jSONObject3 = jSONObject2;
            th = th3;
            jSONObject = jSONObject3;
        }
        return jSONObject;
    }

    public void a(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (i * 86400000));
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            getWritableDatabase().delete("c_replace_temp", "time<?", new String[]{String.valueOf(jCurrentTimeMillis)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
