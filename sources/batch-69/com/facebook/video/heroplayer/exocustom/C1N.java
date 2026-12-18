package com.facebook.video.heroplayer.exocustom;

import android.media.AudioAttributes;
import com.facebook.ads.redexgen.X.oy;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1N, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C1N {
    public final AudioAttributes A00;

    public C1N(oy oyVar) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(oyVar.A02).setFlags(oyVar.A03).setUsage(oyVar.A05);
        if (AbstractC01014a.A02 >= 29) {
            C1L.A00(usage, oyVar.A01);
        }
        if (AbstractC01014a.A02 >= 32) {
            C1M.A00(usage, oyVar.A04);
        }
        this.A00 = usage.build();
    }
}
