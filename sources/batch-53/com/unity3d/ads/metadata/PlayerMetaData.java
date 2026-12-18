package com.unity3d.ads.metadata;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class PlayerMetaData extends MetaData {
    public static final String KEY_SERVER_ID = "server_id";

    public void setServerId(String str) {
        set(KEY_SERVER_ID, str);
    }

    public PlayerMetaData(Context context) {
        super(context);
        setCategory("player");
    }
}
