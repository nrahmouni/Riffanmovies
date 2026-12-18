package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.i;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class APIFailedStatusCodeError extends VungleError {
    public APIFailedStatusCodeError() {
        this(null, 1, null);
    }

    public /* synthetic */ APIFailedStatusCodeError(String str, int i, i iVar) {
        this((i & 1) != 0 ? null : str);
    }

    public APIFailedStatusCodeError(String str) {
        super(Sdk.SDKError.Reason.API_FAILED_STATUS_CODE, "Failed to get a successful response: " + str, null);
    }
}
