package com.inmobi.ads.listeners;

import com.inmobi.ads.InMobiNative;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class VideoEventListener {
    public void onAudioStateChanged(InMobiNative inMobiNative, boolean z) {
        p.g(inMobiNative, "inMobiNative");
    }

    public void onVideoCompleted(InMobiNative inMobiNative) {
        p.g(inMobiNative, "ad");
    }

    public void onVideoSkipped(InMobiNative inMobiNative) {
        p.g(inMobiNative, "ad");
    }
}
