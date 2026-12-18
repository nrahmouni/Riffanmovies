package com.inmobi.media;

import android.content.ContentValues;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class L2 extends Lambda implements vh.l {
    public static final L2 a = new L2();

    public L2() {
        super(1);
    }

    public final Object invoke(Object obj) {
        ContentValues contentValues = (ContentValues) obj;
        wh.p.g(contentValues, "contentValues");
        if (contentValues.getAsString("config_value") != null) {
            return contentValues.getAsLong("update_ts");
        }
        return null;
    }
}
