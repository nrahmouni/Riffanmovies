package com.inmobi.media;

import android.content.ContentValues;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class A6 extends R1 {
    public i5 b;

    public final Object a(ContentValues contentValues) {
        wh.p.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("filename");
        Long asLong = contentValues.getAsLong("saveTimestamp");
        Integer asInteger = contentValues.getAsInteger("retryCount");
        Long asLong2 = contentValues.getAsLong("lastRetryTimestamp");
        Integer asInteger2 = contentValues.getAsInteger("checkpoints");
        Integer asInteger3 = contentValues.getAsInteger("hasLoggerFinished");
        boolean z = asInteger3 != null && asInteger3.intValue() == 1;
        wh.p.d(asString);
        wh.p.d(asLong);
        long jLongValue = asLong.longValue();
        wh.p.d(asInteger);
        int iIntValue = asInteger.intValue();
        wh.p.d(asLong2);
        long jLongValue2 = asLong2.longValue();
        wh.p.d(asInteger2);
        return new z6(asString, jLongValue, iIntValue, jLongValue2, z, asInteger2.intValue());
    }

    public final ContentValues b(Object obj) {
        z6 z6Var = (z6) obj;
        wh.p.g(z6Var, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("filename", z6Var.a);
        contentValues.put("saveTimestamp", Long.valueOf(z6Var.b));
        contentValues.put("retryCount", Integer.valueOf(z6Var.c));
        contentValues.put("lastRetryTimestamp", Long.valueOf(z6Var.d));
        contentValues.put("checkpoints", Integer.valueOf(z6Var.f));
        contentValues.put("hasLoggerFinished", Integer.valueOf(z6Var.e ? 1 : 0));
        return contentValues;
    }

    static {
        wh.p.f(A6.class.getSimpleName(), "getSimpleName(...)");
    }

    public A6() {
        super("logs_v2", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, filename TEXT NOT NULL, saveTimestamp INTEGER NOT NULL, retryCount INTEGER NOT NULL, hasLoggerFinished INTEGER NOT NULL, checkpoints INTEGER NOT NULL,lastRetryTimestamp INTEGER NOT NULL )");
    }

    public final void a(z6 z6Var) {
        wh.p.g(z6Var, "data");
        a("filename=\"" + z6Var.a + '\"', null);
    }

    public final void b(z6 z6Var) {
        wh.p.g(z6Var, "data");
        b(z6Var, "filename=\"" + z6Var.a + '\"', null);
        if (this.b != null) {
            i5.a();
        }
    }
}
