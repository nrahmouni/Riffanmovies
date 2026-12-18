package com.ironsource;

import com.unity3d.mediation.LevelPlay;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class vp {
    private final String a;
    private final LevelPlay.AdFormat b;

    public vp(String str, LevelPlay.AdFormat adFormat) {
        wh.p.g(str, wp.d);
        wh.p.g(adFormat, "adFormat");
        this.a = str;
        this.b = adFormat;
    }

    public final String a() {
        return this.a + '_' + this.b;
    }
}
