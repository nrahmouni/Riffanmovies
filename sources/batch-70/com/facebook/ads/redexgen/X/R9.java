package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.internal.api.BidderTokenProviderApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class R9 implements BidderTokenProviderApi {
    public final S6 A00 = new S6();

    public final S6 A00() {
        return this.A00;
    }

    public final String getBidderToken(Context context) {
        return this.A00.A06(RB.A09(context));
    }
}
