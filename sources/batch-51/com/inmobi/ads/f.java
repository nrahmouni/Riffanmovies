package com.inmobi.ads;

import android.content.Context;
import com.inmobi.media.I6;
import com.inmobi.media.R5;
import com.inmobi.media.S5;
import com.inmobi.media.Y9;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f implements PreloadManager {
    public final R5 a;
    public final /* synthetic */ InMobiInterstitial b;

    public f(InMobiInterstitial inMobiInterstitial) {
        this.b = inMobiInterstitial;
        this.a = new R5(inMobiInterstitial);
    }

    public final void load() {
        try {
            this.b.getMAdManager$media_release().D();
        } catch (IllegalStateException e) {
            String strAccess$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
            p.f(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            I6.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
            this.b.getMPubListener$media_release().a(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    public final void preload() {
        this.b.b = true;
        this.b.d.e = "Preload";
        S5 mAdManager$media_release = this.b.getMAdManager$media_release();
        Y9 y9 = this.b.d;
        Context context = this.b.a;
        if (context == null) {
            p.y("mContext");
            context = null;
        }
        S5.a(mAdManager$media_release, y9, context, false, null, 12, null);
        this.b.getMAdManager$media_release().c(this.a);
    }
}
