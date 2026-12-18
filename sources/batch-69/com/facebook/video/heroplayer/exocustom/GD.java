package com.facebook.video.heroplayer.exocustom;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.Zn;
import com.facebook.ads.redexgen.X.Zo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class GD implements Zo {
    public final /* synthetic */ C4K A00;

    public GD(C4K c4k) {
        this.A00 = c4k;
    }

    public final void ADT(Zn zn) {
        if (this.A00.A02 != null && zn.A00() != null) {
            this.A00.A02.setImageBitmap(zn.A00());
            this.A00.A02.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.A00.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }
}
