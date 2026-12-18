package com.unity3d.ads.core.domain;

import com.unity3d.ads.TokenConfiguration;
import mh.c;

/* JADX INFO: compiled from: GetHeaderBiddingToken.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface GetHeaderBiddingToken {

    /* JADX INFO: compiled from: GetHeaderBiddingToken.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(GetHeaderBiddingToken getHeaderBiddingToken, int i, TokenConfiguration tokenConfiguration, c cVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i2 & 2) != 0) {
                tokenConfiguration = null;
            }
            return getHeaderBiddingToken.invoke(i, tokenConfiguration, cVar);
        }
    }

    Object invoke(int i, TokenConfiguration tokenConfiguration, c<? super String> cVar);
}
