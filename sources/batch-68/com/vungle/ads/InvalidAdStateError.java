package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class InvalidAdStateError extends VungleError {
    public /* synthetic */ InvalidAdStateError(Sdk.SDKError.Reason reason, String str, int i, i iVar) {
        this(reason, (i & 2) != 0 ? "Ad state is invalid" : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidAdStateError(Sdk.SDKError.Reason reason, String str) {
        super(reason, str, null);
        p.g(reason, "loggableReason");
        p.g(str, "errorMessage");
    }
}
