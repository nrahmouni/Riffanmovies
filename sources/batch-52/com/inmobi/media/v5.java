package com.inmobi.media;

import android.content.ContentValues;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class v5 extends e4 {
    public v5() {
        super("crash", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, componentType TEXT NOT NULL, eventId TEXT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)");
    }

    public final Object a(ContentValues contentValues) {
        wh.p.g(contentValues, "contentValues");
        wh.p.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("eventId");
        String asString2 = contentValues.getAsString("eventType");
        String asString3 = contentValues.getAsString("componentType");
        String asString4 = contentValues.getAsString("payload");
        String asString5 = contentValues.getAsString("ts");
        wh.p.f(asString5, "getAsString(...)");
        long j = Long.parseLong(asString5);
        wh.p.d(asString);
        wh.p.d(asString3);
        wh.p.d(asString2);
        x5 x5Var = new x5(asString, asString3, asString2, asString4);
        ((S1) x5Var).b = j;
        Integer asInteger = contentValues.getAsInteger("id");
        wh.p.f(asInteger, "getAsInteger(...)");
        ((S1) x5Var).c = asInteger.intValue();
        return x5Var;
    }

    public final ContentValues b(Object obj) {
        x5 x5Var = (x5) obj;
        wh.p.g(x5Var, "item");
        x5Var.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventId", x5Var.e);
        contentValues.put("componentType", x5Var.f);
        contentValues.put("eventType", ((S1) x5Var).a);
        contentValues.put("payload", x5Var.a());
        contentValues.put("ts", String.valueOf(((S1) x5Var).b));
        return contentValues;
    }
}
