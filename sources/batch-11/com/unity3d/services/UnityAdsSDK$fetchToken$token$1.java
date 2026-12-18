package com.unity3d.services;

import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.TokenNumberProvider;
import hi.i0;
import ih.h;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: UnityAdsSDK.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "com.unity3d.services.UnityAdsSDK$fetchToken$token$1", f = "UnityAdsSDK.kt", l = {171}, m = "invokeSuspend")
public final class UnityAdsSDK$fetchToken$token$1 extends SuspendLambda implements p<i0, c<? super String>, Object> {
    public final /* synthetic */ h<GetHeaderBiddingToken> $getHeaderBiddingToken$delegate;
    public final /* synthetic */ h<TokenNumberProvider> $tokenNumberProvider$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UnityAdsSDK$fetchToken$token$1(h<? extends GetHeaderBiddingToken> hVar, h<? extends TokenNumberProvider> hVar2, c<? super UnityAdsSDK$fetchToken$token$1> cVar) {
        super(2, cVar);
        this.$getHeaderBiddingToken$delegate = hVar;
        this.$tokenNumberProvider$delegate = hVar2;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new UnityAdsSDK$fetchToken$token$1(this.$getHeaderBiddingToken$delegate, this.$tokenNumberProvider$delegate, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super String> cVar) {
        return ((UnityAdsSDK$fetchToken$token$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            GetHeaderBiddingToken getHeaderBiddingTokenFetchToken$lambda$10 = UnityAdsSDK.fetchToken$lambda$10(this.$getHeaderBiddingToken$delegate);
            int iInvoke = UnityAdsSDK.fetchToken$lambda$9(this.$tokenNumberProvider$delegate).invoke();
            this.label = 1;
            obj = GetHeaderBiddingToken.DefaultImpls.invoke$default(getHeaderBiddingTokenFetchToken$lambda$10, iInvoke, null, this, 2, null);
            if (obj == objF) {
                return objF;
            }
        }
        return obj;
    }
}
