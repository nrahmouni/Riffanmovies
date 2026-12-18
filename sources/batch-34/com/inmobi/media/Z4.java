package com.inmobi.media;

import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.controllers.PublisherCallbacks;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Z4 extends Lambda implements vh.a {
    public final /* synthetic */ InMobiBanner a;
    public final /* synthetic */ PublisherCallbacks b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z4(InMobiBanner inMobiBanner, PublisherCallbacks publisherCallbacks, boolean z) {
        super(0);
        this.a = inMobiBanner;
        this.b = publisherCallbacks;
        this.c = z;
    }

    public final Object invoke() {
        P1 mAdManager$media_release;
        InMobiBanner.access$cancelScheduledRefresh(this.a);
        if (InMobiBanner.access$checkForRefreshRate(this.a) && (mAdManager$media_release = this.a.getMAdManager$media_release()) != null) {
            mAdManager$media_release.a(this.b, InMobiBanner.access$getFrameSizeString(this.a), this.c);
        }
        return ih.s.a;
    }
}
