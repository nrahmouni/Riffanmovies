package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.oH;
import com.facebook.ads.redexgen.X.or;
import com.facebook.video.heroplayer.exocustom.E5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class E5<T extends E5<T>> {
    public final int A00;
    public final int A01;
    public final or A02;
    public final oH A03;

    public abstract int A08();

    public abstract boolean A09(T t);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.E5 != com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TrackInfo<T extends com.facebook.ads.redexgen.X.E5<T>> */
    public E5(int i, oH oHVar, int i2) {
        this.A00 = i;
        this.A03 = oHVar;
        this.A01 = i2;
        this.A02 = oHVar.A08(i2);
    }
}
