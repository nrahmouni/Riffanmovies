package com.unity3d.ads.core.domain;

import com.unity3d.ads.TokenConfiguration;
import gatewayprotocol.v1.HeaderBiddingTokenOuterClass;
import mh.c;

/* JADX INFO: compiled from: BuildHeaderBiddingToken.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface BuildHeaderBiddingToken {

    /* JADX INFO: compiled from: BuildHeaderBiddingToken.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(BuildHeaderBiddingToken buildHeaderBiddingToken, int i2, TokenConfiguration tokenConfiguration, boolean z, c cVar, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i4 & 2) != 0) {
                tokenConfiguration = null;
            }
            if ((i4 & 4) != 0) {
                z = false;
            }
            return buildHeaderBiddingToken.invoke(i2, tokenConfiguration, z, cVar);
        }
    }

    Object invoke(int i2, TokenConfiguration tokenConfiguration, boolean z, c<? super HeaderBiddingTokenOuterClass.HeaderBiddingToken> cVar);
}
