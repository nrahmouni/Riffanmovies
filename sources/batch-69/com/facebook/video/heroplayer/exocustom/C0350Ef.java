package com.facebook.video.heroplayer.exocustom;

import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.facebook.ads.internal.view.rewardedvideo.EndCardV2ScreenshotRecyclerAdapter;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.QC;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.dF;
import com.facebook.ads.redexgen.X.dG;
import com.facebook.ads.redexgen.X.dL;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0350Ef extends QC<EY> {
    public int A01;
    public final int A02;
    public final C01596g A05;
    public final dL A06;
    public final KE A07;
    public final List<String> A09;
    public int A00 = 0;
    public final Application.ActivityLifecycleCallbacks A03 = new EndCardV2ScreenshotRecyclerAdapter.1(this);
    public final Handler A04 = new Handler(Looper.getMainLooper());
    public final Runnable A08 = new dF(this);

    public C0350Ef(dL dLVar, List<String> screenshotUrls, int i, C01596g c01596g, KE ke, int i2) {
        this.A09 = screenshotUrls;
        this.A02 = i;
        this.A06 = dLVar;
        this.A05 = c01596g;
        this.A07 = ke;
        this.A01 = i2;
        this.A04.post(this.A08);
        if (Build.VERSION.SDK_INT >= 29 && this.A06.A0E() != null) {
            this.A06.A0E().registerActivityLifecycleCallbacks(this.A03);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A05, reason: from bridge method before code generation */
    public final EY A0F(ViewGroup viewGroup, int i) {
        EW ew = new EW(this.A06);
        if (U7.A1C(this.A06)) {
            ew.setOnClickListener(new dG(this));
        }
        return new EY(ew);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A07, reason: from bridge method before code generation */
    public final void A0K(EY ey, int i) {
        String str = this.A09.get(i % this.A09.size());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(400, -1);
        int i2 = this.A02;
        int actualPosition = this.A02;
        marginLayoutParams.setMargins(i2, 0, actualPosition, 0);
        ey.A0p().setLayoutParams(marginLayoutParams);
        ey.A0p().setUrl(str);
    }

    public final int A0B() {
        return this.A09.size() * 1000;
    }

    public final void A0L(C01596g c01596g) {
        super.A0L(c01596g);
        this.A04.removeCallbacks(this.A08);
        if (Build.VERSION.SDK_INT >= 29 && this.A06.A0E() != null) {
            this.A06.A0E().unregisterActivityLifecycleCallbacks(this.A03);
        }
    }

    public final void A0O(int i) {
        this.A01 = i;
    }
}
