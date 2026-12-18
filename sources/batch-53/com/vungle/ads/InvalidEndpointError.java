package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.p;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class InvalidEndpointError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidEndpointError(Sdk.SDKError.Reason reason, String str) {
        super(reason, str, null);
        p.g(reason, "reason");
        p.g(str, "msg");
    }
}
