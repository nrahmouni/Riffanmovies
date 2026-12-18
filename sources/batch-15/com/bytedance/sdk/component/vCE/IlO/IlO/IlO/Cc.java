package com.bytedance.sdk.component.vCE.IlO.IlO.IlO;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Cc implements com.bytedance.sdk.component.vCE.IlO.IlO.Cc {
    public static final Cc IlO = new Cc();
    private volatile SQLiteDatabase MY;

    public String Cc() {
        return "logstatsbatch";
    }

    public String EO() {
        return null;
    }

    public String IlO() {
        return "loghighpriority";
    }

    public String MY() {
        return "adevent";
    }

    public String tV() {
        return "logstats";
    }

    public String vCE() {
        return null;
    }

    public SQLiteDatabase IlO(Context context) {
        if (this.MY == null) {
            synchronized (this) {
                if (this.MY == null) {
                    this.MY = new tV(context).getWritableDatabase();
                }
            }
        }
        return this.MY;
    }
}
