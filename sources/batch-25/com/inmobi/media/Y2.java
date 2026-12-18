package com.inmobi.media;

import android.content.ContentValues;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Y2 extends R1 {
    public Y2() {
        super("c_data", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, e_data TEXT NOT NULL, timestamp INTEGER NOT NULL )");
        wh.p.f(Y2.class.getSimpleName(), "getSimpleName(...)");
    }

    public final Object a(ContentValues contentValues) {
        wh.p.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("e_data");
        wh.p.f(asString, "getAsString(...)");
        Long asLong = contentValues.getAsLong("timestamp");
        wh.p.f(asLong, "getAsLong(...)");
        return new Z3(asString, asLong.longValue());
    }

    public final ContentValues b(Object obj) {
        Z3 z3 = (Z3) obj;
        wh.p.g(z3, "data");
        ContentValues contentValues = new ContentValues();
        contentValues.put("e_data", z3.a);
        contentValues.put("timestamp", Long.valueOf(z3.b));
        return contentValues;
    }
}
