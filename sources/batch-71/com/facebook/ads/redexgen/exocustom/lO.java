package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.20;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.Gy;
import com.facebook.ads.redexgen.X.Gz;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.or;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class lO implements H1 {
    public final byte[] A00 = new byte[4096];

    public final /* synthetic */ int AI5(20 r2, int i, boolean z) {
        return Gy.A00(this, r2, i, z);
    }

    public final /* synthetic */ void AI7(4J r1, int i) {
        Gy.A01(this, r1, i);
    }

    public final void A6W(or orVar) {
    }

    public final int AI6(20 r4, int i, boolean z, int i2) throws IOException {
        int bytesSkipped = r4.read(this.A00, 0, Math.min(this.A00.length, i));
        if (bytesSkipped == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return bytesSkipped;
    }

    public final void AI8(4J r1, int i, int i2) {
        r1.A0g(i);
    }

    public final void AIA(long j, int i, int i2, int i3, Gz gz) {
    }

    @MetaExoPlayerCustomization("New API added for Meta")
    public final void AJu(Uri uri) {
    }
}
