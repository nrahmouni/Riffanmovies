package com.yk.e.pl;

import android.content.Context;
import ym.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class OktAndroidMediaPlayerFactory extends c<OktAndroidMediaPlayer> {
    public static OktAndroidMediaPlayerFactory create() {
        return new OktAndroidMediaPlayerFactory();
    }

    /* JADX INFO: renamed from: createPlayer, reason: from bridge method before code generation */
    public OktAndroidMediaPlayer m25createPlayer(Context context) {
        return new OktAndroidMediaPlayer(context);
    }
}
