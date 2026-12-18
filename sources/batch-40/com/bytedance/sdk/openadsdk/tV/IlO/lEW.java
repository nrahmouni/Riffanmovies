package com.bytedance.sdk.openadsdk.tV.IlO;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lEW implements com.bytedance.sdk.component.vCE.IlO.IlO.Cc {
    public static final lEW IlO = new lEW();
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
                    this.MY = com.bytedance.sdk.openadsdk.core.Cc.IlO(context).IlO().IlO();
                }
            }
        }
        return this.MY;
    }
}
