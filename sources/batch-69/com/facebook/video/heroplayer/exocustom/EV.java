package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.dI;
import com.facebook.ads.redexgen.X.ew;
import com.facebook.ads.redexgen.X.ey;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class EV implements ew {
    public final /* synthetic */ dI A00;

    public EV(dI dIVar) {
        this.A00 = dIVar;
    }

    public final void AGQ() {
        if (dI.A00(this.A00) != null) {
            dI.A00(this.A00).A4b(dI.A01(this.A00).A8w());
        }
    }

    public final void AGS(ey eyVar) {
        if (dI.A00(this.A00) == null) {
            return;
        }
        if (eyVar != null && eyVar.A00()) {
            dI.A00(this.A00).A4b(dI.A01(this.A00).A8x());
        } else {
            dI.A00(this.A00).A4b(dI.A01(this.A00).A8w());
        }
    }
}
