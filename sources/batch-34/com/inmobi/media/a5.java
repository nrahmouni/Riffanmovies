package com.inmobi.media;

import android.view.ViewTreeObserver;
import com.inmobi.ads.InMobiBanner;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ InMobiBanner a;

    public a5(InMobiBanner inMobiBanner) {
        this.a = inMobiBanner;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        f5 f5VarP;
        try {
            InMobiBanner inMobiBanner = this.a;
            InMobiBanner.access$setMBannerWidthInDp$p(inMobiBanner, y2.b(inMobiBanner.getMeasuredWidth() / N3.b()));
            InMobiBanner inMobiBanner2 = this.a;
            InMobiBanner.access$setMBannerHeightInDp$p(inMobiBanner2, y2.b(inMobiBanner2.getMeasuredHeight() / N3.b()));
            if (InMobiBanner.access$hasValidSize(this.a)) {
                this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        } catch (Exception e) {
            P1 mAdManager$media_release = this.a.getMAdManager$media_release();
            if (mAdManager$media_release == null || (f5VarP = mAdManager$media_release.p()) == null) {
                return;
            }
            String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
            wh.p.f(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            ((g5) f5VarP).a(strAccess$getTAG$cp, "InMobiBanner$1.onGlobalLayout() handler threw unexpected error: ", e);
        }
    }
}
