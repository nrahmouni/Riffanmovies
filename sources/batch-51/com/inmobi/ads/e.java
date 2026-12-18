package com.inmobi.ads;

import com.inmobi.media.F1;
import com.inmobi.media.I6;
import com.inmobi.media.M1;
import com.inmobi.media.P1;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e implements PreloadManager {
    public final M1 a;
    public final /* synthetic */ InMobiBanner b;

    public e(InMobiBanner inMobiBanner) {
        this.b = inMobiBanner;
        this.a = new M1(inMobiBanner);
    }

    public final void load() {
        try {
            P1 mAdManager$media_release = this.b.getMAdManager$media_release();
            if (mAdManager$media_release != null) {
                mAdManager$media_release.G();
            }
        } catch (IllegalStateException e) {
            String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
            p.f(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            I6.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
            F1 mPubListener$media_release = this.b.getMPubListener$media_release();
            if (mPubListener$media_release != null) {
                mPubListener$media_release.a(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        }
    }

    public final void preload() {
        this.b.setEnableAutoRefresh(false);
        InMobiBanner.access$load(this.b, this.a, false, "Preload");
    }
}
