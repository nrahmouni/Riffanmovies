package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.i;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AdNotLoadedCantPlay extends VungleError {
    public AdNotLoadedCantPlay() {
        this(null, 1, null);
    }

    public /* synthetic */ AdNotLoadedCantPlay(String str, int i, i iVar) {
        this((i & 1) != 0 ? null : str);
    }

    public AdNotLoadedCantPlay(String str) {
        super(Sdk.SDKError.Reason.AD_NOT_LOADED, "Failed to retrieve the ad object: " + str, null);
    }
}
