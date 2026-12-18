package com.inmobi.ads;

import androidx.annotation.UiThread;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface PreloadManager {
    @UiThread
    void load();

    @UiThread
    void preload();
}
