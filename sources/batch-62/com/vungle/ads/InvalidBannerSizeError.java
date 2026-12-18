package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.i;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class InvalidBannerSizeError extends VungleError {
    public InvalidBannerSizeError() {
        this(null, 1, null);
    }

    public /* synthetic */ InvalidBannerSizeError(String str, int i2, i iVar) {
        this((i2 & 1) != 0 ? null : str);
    }

    public InvalidBannerSizeError(String str) {
        super(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE, "Invalidate size for banner ad: " + str, null);
    }
}
