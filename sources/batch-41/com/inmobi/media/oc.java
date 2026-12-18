package com.inmobi.media;

import android.content.ContentValues;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class oc extends e4 {
    public oc() {
        super("telemetry", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, eventSource TEXT NOT NULL, ts TEXT NOT NULL)");
    }

    public final Object a(ContentValues contentValues) {
        wh.p.g(contentValues, "contentValues");
        wh.p.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("eventType");
        String asString2 = contentValues.getAsString("payload");
        String asString3 = contentValues.getAsString("eventSource");
        String asString4 = contentValues.getAsString("ts");
        wh.p.f(asString4, "getAsString(...)");
        long j = Long.parseLong(asString4);
        wh.p.d(asString);
        wh.p.d(asString3);
        pc pcVar = new pc(asString, asString2, asString3);
        ((S1) pcVar).b = j;
        Integer asInteger = contentValues.getAsInteger("id");
        wh.p.f(asInteger, "getAsInteger(...)");
        ((S1) pcVar).c = asInteger.intValue();
        return pcVar;
    }

    public final ContentValues b(Object obj) {
        pc pcVar = (pc) obj;
        wh.p.g(pcVar, "item");
        pcVar.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventType", ((S1) pcVar).a);
        contentValues.put("payload", pcVar.a());
        contentValues.put("eventSource", pcVar.e);
        contentValues.put("ts", String.valueOf(((S1) pcVar).b));
        return contentValues;
    }
}
