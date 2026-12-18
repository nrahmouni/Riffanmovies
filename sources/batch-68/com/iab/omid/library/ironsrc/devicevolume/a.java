package com.iab.omid.library.ironsrc.devicevolume;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class a {
    public float a(int i, int i3) {
        if (i3 <= 0 || i <= 0) {
            return 0.0f;
        }
        float f = i / i3;
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }
}
