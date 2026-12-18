package com.facebook.video.heroplayer.exocustom;

import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.N9;
import com.facebook.ads.redexgen.X.R0;
import com.facebook.ads.redexgen.X.Td;
import com.facebook.ads.redexgen.X.dh;
import com.facebook.ads.redexgen.X.fw;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6P, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C6P extends fw {
    public C6P(R0 r0) {
        super(r0);
    }

    public final /* bridge */ /* synthetic */ void A3w(View view, int i, RelativeLayout.LayoutParams layoutParams) {
        super.A3w(view, i, layoutParams);
    }

    public final /* bridge */ /* synthetic */ void A3x(View view, RelativeLayout.LayoutParams layoutParams) {
        super.A3x(view, layoutParams);
    }

    public final void A4b(String str) {
        super.A4b(str);
        if (((fw) this).A00.get() == null) {
            return;
        }
        String strA03 = dh.A08.A03();
        String rewardedVideoError = dh.A09.A03();
        if (str.equals(strA03)) {
            ((R0) ((fw) this).A00.get()).finish(11);
        } else if (str.equals(rewardedVideoError)) {
            ((R0) ((fw) this).A00.get()).finish(12);
        }
    }

    public final /* bridge */ /* synthetic */ void A4c(String str, Td td) {
        super.A4c(str, td);
    }

    public final /* bridge */ /* synthetic */ void AAf(String str, N9 n9) {
        super.AAf(str, n9);
    }

    public final /* bridge */ /* synthetic */ void ACf(int i) {
        super.ACf(i);
    }
}
