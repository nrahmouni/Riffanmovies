package com.facebook.video.heroplayer.exocustom;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.Td;
import com.facebook.ads.redexgen.X.Te;
import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.Zo;
import com.facebook.ads.redexgen.X.dL;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2p, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00642p extends AbstractC0319Da {
    public static String[] A04 = {"hk0dnqphYZ0B2FA2HHbeoaEOUC9cHUBv", "tTD1hmxYdA3U5n9t8Z20NsAIS", "BfpeWRttIDT9n", "BdF5VvNpfNEd8dAFz8yBB3tju8j2QPKu", "opIRFI8OjkHX6xnIsWRzCqWD0", "Ob0oYr4gU4dgC4EVWukqT8XlG8BtSCcB", "HPuRIIJ62FmEL4YF0ip1f4WrSa12U9bK", "7SB"};
    public final ImageView A00;
    public final dL A01;
    public final Tf<C00783d> A02;
    public final Tf<DQ> A03;

    public C00642p(dL dLVar) {
        this(dLVar, false);
    }

    public C00642p(dL dLVar, boolean z) {
        ImageView.ScaleType scaleType;
        int color;
        super(dLVar);
        this.A03 = new C0318Cz(this);
        this.A02 = new C0317Cy(this);
        this.A01 = dLVar;
        this.A00 = new ImageView(dLVar);
        if (!z) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
            color = -16777216;
        } else {
            scaleType = ImageView.ScaleType.FIT_START;
            color = 0;
        }
        this.A00.setScaleType(scaleType);
        XP.A0K(this.A00, color);
        this.A00.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.A00);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0319Da
    public final void A07() {
        super.A07();
        if (getVideoView() != null) {
            Te<Tf, Td> eventBus = getVideoView().getEventBus();
            Tf[] tfArr = new Tf[2];
            String[] strArr = A04;
            if (strArr[3].charAt(25) != strArr[5].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[7] = "Nqq";
            strArr2[2] = "4efeQvUmAeHBj";
            tfArr[0] = this.A03;
            tfArr[1] = this.A02;
            eventBus.A03(tfArr);
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0319Da
    public final void A08() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().A04(new Tf[]{this.A02, this.A03});
        }
        super.A08();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.A00.layout(0, 0, i3 - i, i4 - i2);
    }

    public void setImage(String str) {
        setImage(str, null);
    }

    public void setImage(String str, Zo zo) {
        if (str == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        KZ downloadImageTask = new KZ(this.A00, this.A01).A04();
        if (zo != null) {
            downloadImageTask.A06(zo);
        }
        downloadImageTask.A07(str);
    }
}
