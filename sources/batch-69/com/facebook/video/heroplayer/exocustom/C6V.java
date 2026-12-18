package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.VideoStartReason;
import com.facebook.ads.redexgen.X.RH;
import com.facebook.ads.redexgen.X.U7;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6V, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C6V extends DX {
    public final /* synthetic */ RH A00;

    public C6V(RH rh) {
        this.A00 = rh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final void A03(C00783d c00783d) {
        RH.A00(this.A00).onCompleted();
        if (U7.A1e(RH.A00(this.A00).getContext())) {
            RH.A00(this.A00).play(VideoStartReason.AUTO_STARTED);
        }
    }
}
