package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k1 extends R1 {
    public final Object a(ContentValues contentValues) {
        wh.p.g(contentValues, "contentValues");
        Integer asInteger = contentValues.getAsInteger("id");
        Integer asInteger2 = contentValues.getAsInteger("pending_attempts");
        String asString = contentValues.getAsString("url");
        String asString2 = contentValues.getAsString("disk_uri");
        Long asLong = contentValues.getAsLong("ts");
        Long asLong2 = contentValues.getAsLong("created_ts");
        Long asLong3 = contentValues.getAsLong("ttl");
        Long asLong4 = contentValues.getAsLong("soft_ttl");
        wh.p.d(asInteger);
        int iIntValue = asInteger.intValue();
        wh.p.d(asString);
        wh.p.d(asInteger2);
        int iIntValue2 = asInteger2.intValue();
        wh.p.d(asLong);
        long jLongValue = asLong.longValue();
        wh.p.d(asLong2);
        long jLongValue2 = asLong2.longValue();
        wh.p.d(asLong3);
        long jLongValue3 = asLong3.longValue();
        wh.p.d(asLong4);
        return new j(iIntValue, asString, asString2, iIntValue2, jLongValue, jLongValue2, jLongValue3, asLong4.longValue());
    }

    public final ContentValues b(Object obj) {
        j jVar = (j) obj;
        wh.p.g(jVar, "adAsset");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(jVar.a));
        contentValues.put("url", jVar.b);
        contentValues.put("disk_uri", jVar.c);
        contentValues.put("pending_attempts", Integer.valueOf(jVar.d));
        contentValues.put("ts", String.valueOf(jVar.e));
        contentValues.put("created_ts", String.valueOf(jVar.f));
        contentValues.put("ttl", String.valueOf(jVar.g));
        contentValues.put("soft_ttl", String.valueOf(jVar.h));
        return contentValues;
    }

    public k1() {
        super("asset", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, disk_uri TEXT, ts TEXT NOT NULL, created_ts TEXT NOT NULL, ttl TEXT NOT NULL, soft_ttl TEXT NOT NULL)");
    }

    public final ArrayList a() {
        ArrayList arrayListA = R1.a(this, null, null, null, null, "created_ts DESC ", null, 47);
        ArrayList<j> arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            j jVar = (j) obj;
            if (jVar != null && jVar.a()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (j jVar2 : arrayList) {
            if (jVar2 != null) {
                arrayList2.add(jVar2);
            }
        }
        return arrayList2;
    }

    public final ArrayList b() {
        ArrayList arrayListA = R1.a(this, null, null, null, null, "ts ASC ", null, 47);
        ArrayList<j> arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            j jVar = (j) obj;
            if (jVar != null && !jVar.a()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (j jVar2 : arrayList) {
            if (jVar2 != null) {
                arrayList2.add(jVar2);
            }
        }
        return arrayList2;
    }

    public final j a(String str) {
        wh.p.g(str, "remoteUrl");
        ArrayList arrayListA = R1.a(this, "url=? ", new String[]{str}, null, null, "created_ts DESC ", 1, 12);
        if (arrayListA.isEmpty()) {
            return null;
        }
        return (j) arrayListA.get(0);
    }

    public final j b(String str) {
        wh.p.g(str, "remoteUrl");
        ArrayList arrayListA = R1.a(this, "url=? ", new String[]{str}, null, null, "created_ts DESC ", 1, 12);
        if (arrayListA.isEmpty()) {
            return null;
        }
        return (j) arrayListA.get(0);
    }

    public final void a(j jVar) {
        wh.p.g(jVar, "asset");
        b(jVar, "url = ?", new String[]{jVar.b.toString()});
    }
}
