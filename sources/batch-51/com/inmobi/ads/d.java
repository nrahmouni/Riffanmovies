package com.inmobi.ads;

import com.inmobi.media.P1;
import com.inmobi.media.f5;
import com.inmobi.media.g5;
import ih.s;
import kotlin.jvm.internal.Lambda;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d extends Lambda implements vh.a {
    public final /* synthetic */ InMobiBanner a;
    public final /* synthetic */ byte[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InMobiBanner inMobiBanner, byte[] bArr) {
        super(0);
        this.a = inMobiBanner;
        this.b = bArr;
    }

    public final Object invoke() {
        f5 f5VarP;
        P1 mAdManager$media_release = this.a.getMAdManager$media_release();
        if (mAdManager$media_release != null && (f5VarP = mAdManager$media_release.p()) != null) {
            String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
            p.f(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            ((g5) f5VarP).c(strAccess$getTAG$cp, "load with response");
        }
        P1 mAdManager$media_release2 = this.a.getMAdManager$media_release();
        if (mAdManager$media_release2 != null) {
            mAdManager$media_release2.a(this.b, InMobiBanner.access$getCallbacks$p(this.a));
        }
        return s.a;
    }
}
