package com.inmobi.ads.exceptions;

import androidx.annotation.Keep;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@Keep
public final class SdkNotInitializedException extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkNotInitializedException(String str) {
        super("Please initialize the SDK before creating " + str + " ad");
        p.g(str, "adType");
    }
}
