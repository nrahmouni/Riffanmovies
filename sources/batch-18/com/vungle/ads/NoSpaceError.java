package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class NoSpaceError extends VungleError {
    public NoSpaceError() {
        this(null, 1, null);
    }

    public /* synthetic */ NoSpaceError(String str, int i, i iVar) {
        this((i & 1) != 0 ? "No space left on device" : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoSpaceError(String str) {
        super(Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE, str, null);
        p.g(str, "msg");
    }
}
