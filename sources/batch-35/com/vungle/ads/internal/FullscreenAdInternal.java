package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.VungleAdSize;
import wh.p;

/* JADX INFO: compiled from: FullscreenAdInternal.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class FullscreenAdInternal extends AdInternal {
    public VungleAdSize getAdSizeForAdRequest() {
        return null;
    }

    public boolean isValidAdSize(VungleAdSize vungleAdSize) {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenAdInternal(Context context) {
        super(context);
        p.g(context, "context");
    }
}
