package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j2 extends R1 {
    public final Object a(ContentValues contentValues) {
        wh.p.g(contentValues, "contentValues");
        Integer asInteger = contentValues.getAsInteger("id");
        Integer asInteger2 = contentValues.getAsInteger("pending_attempts");
        String asString = contentValues.getAsString("url");
        Long asLong = contentValues.getAsLong("ts");
        Long asLong2 = contentValues.getAsLong("created_ts");
        Boolean asBoolean = contentValues.getAsBoolean("follow_redirect");
        Boolean asBoolean2 = contentValues.getAsBoolean("ping_in_webview");
        String asString2 = contentValues.getAsString("track_extras");
        HashMap map = new HashMap();
        if (asString2 != null) {
            try {
                map.putAll(a(new JSONObject(asString2)));
            } catch (JSONException unused) {
                wh.p.f("j2", "TAG");
            } catch (Exception unused2) {
                wh.p.f("j2", "TAG");
            }
        }
        wh.p.d(asInteger);
        int iIntValue = asInteger.intValue();
        wh.p.d(asString);
        wh.p.d(asBoolean);
        boolean zBooleanValue = asBoolean.booleanValue();
        wh.p.d(asBoolean2);
        boolean zBooleanValue2 = asBoolean2.booleanValue();
        wh.p.d(asInteger2);
        int iIntValue2 = asInteger2.intValue();
        wh.p.d(asLong);
        long jLongValue = asLong.longValue();
        wh.p.d(asLong2);
        return new i2(iIntValue, asString, map, zBooleanValue, zBooleanValue2, iIntValue2, jLongValue, asLong2.longValue());
    }

    public j2() {
        super("click", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, ping_in_webview TEXT NOT NULL, follow_redirect TEXT NOT NULL, ts TEXT NOT NULL, track_extras TEXT, created_ts TEXT NOT NULL )");
    }

    public final ContentValues b(Object obj) {
        i2 i2Var = (i2) obj;
        wh.p.g(i2Var, "click");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(i2Var.a));
        contentValues.put("url", i2Var.b);
        contentValues.put("pending_attempts", Integer.valueOf(i2Var.f));
        contentValues.put("ts", Long.valueOf(i2Var.g));
        contentValues.put("created_ts", Long.valueOf(i2Var.h));
        contentValues.put("follow_redirect", Boolean.valueOf(i2Var.d));
        contentValues.put("ping_in_webview", Boolean.valueOf(i2Var.e));
        Map map = i2Var.c;
        if (map != null && !map.isEmpty()) {
            Map map2 = i2Var.c;
            wh.p.e(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            contentValues.put("track_extras", new JSONObject(map2).toString());
        }
        return contentValues;
    }

    public final ArrayList a(int i, int i2) {
        if (R1.a(this) == 0) {
            return new ArrayList();
        }
        ArrayList<i2> arrayListA = R1.a(this, null, null, "ts", "ts < " + (System.currentTimeMillis() - ((long) i2)), "ts ASC ", -1 == i ? null : Integer.valueOf(i), 3);
        ArrayList arrayList = new ArrayList();
        for (i2 i2Var : arrayListA) {
            if (i2Var != null) {
                arrayList.add(i2Var);
            }
        }
        return arrayList;
    }

    public static HashMap a(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            wh.p.d(next);
            Object obj = jSONObject.get(next);
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.String");
            map.put(next, (String) obj);
        }
        return map;
    }
}
