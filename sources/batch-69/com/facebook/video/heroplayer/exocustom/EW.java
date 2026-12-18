package com.facebook.video.heroplayer.exocustom;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.Zn;
import com.facebook.ads.redexgen.X.Zo;
import com.facebook.ads.redexgen.X.aL;
import com.facebook.ads.redexgen.X.dL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class EW extends aL {
    public final ImageView A00;
    public final dL A01;

    public EW(dL dLVar) {
        super(dLVar);
        this.A01 = dLVar;
        setRadius(30);
        this.A00 = new ImageView(dLVar);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final /* synthetic */ void A00(Zn zn) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = -2;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.updateViewLayout(this, layoutParams);
        }
    }

    public void setUrl(String str) {
        KZ kz = new KZ(this.A00, this.A01);
        kz.A04();
        kz.A07(str);
        kz.A06(new Zo() { // from class: com.facebook.ads.redexgen.X.EX
            public final void ADT(Zn zn) {
                this.A00.A00(zn);
            }
        });
    }
}
