package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;

/* JADX INFO: renamed from: com.inmobi.media.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0039y {
    public final AdEvents a;
    public final MediaEvents b;

    public C0039y(AdSession adSession, String str) {
        wh.p.g(adSession, "adSession");
        if (!wh.p.b(str, "native_video_ad")) {
            this.a = AdEvents.createAdEvents(adSession);
        } else {
            this.b = MediaEvents.createMediaEvents(adSession);
            this.a = AdEvents.createAdEvents(adSession);
        }
    }
}
