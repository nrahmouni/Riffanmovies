package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.p;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class TemplateUnzipError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateUnzipError(String str) {
        super(Sdk.SDKError.Reason.TEMPLATE_UNZIP_ERROR, str, null);
        p.g(str, "msg");
    }
}
