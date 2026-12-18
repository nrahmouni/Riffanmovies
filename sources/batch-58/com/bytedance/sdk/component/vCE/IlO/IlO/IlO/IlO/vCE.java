package com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO;

import android.content.Context;
import com.bytedance.sdk.component.vCE.IlO.lEW;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class vCE extends Bc {
    public byte EO() {
        return (byte) 3;
    }

    public byte IlO() {
        return (byte) 1;
    }

    public static String IlO(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public vCE(Context context, com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        super(context, ilO);
    }

    public String MY() {
        return lEW.Bc().tV().Cc();
    }
}
