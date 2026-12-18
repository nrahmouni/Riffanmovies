package com.inmobi.media;

import android.view.WindowInsets;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class Md {
    public void a(I9 i9, Od od) {
        wh.p.g(i9, "orientation");
        wh.p.g(od, "finalInsets");
    }

    public boolean a() {
        return true;
    }

    public void a(WindowInsets windowInsets) {
        wh.p.g(windowInsets, "insets");
    }
}
