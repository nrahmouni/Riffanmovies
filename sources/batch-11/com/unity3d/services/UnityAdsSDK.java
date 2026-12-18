package com.unity3d.services;

import android.app.Activity;
import android.content.Context;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.ShouldAllowInitialization;
import com.unity3d.ads.core.domain.TokenNumberProvider;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.domain.task.EmptyParams;
import com.unity3d.services.core.domain.task.InitializeSDK;
import gi.j;
import hi.h;
import hi.i0;
import hi.j0;
import hi.m1;
import hi.p1;
import hi.z;
import ih.i;
import java.util.Map;
import jh.k0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.a;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: UnityAdsSDK.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UnityAdsSDK implements IServiceComponent {
    private final IServiceProvider serviceProvider;

    public UnityAdsSDK() {
        this(null, 1, null);
    }

    public UnityAdsSDK(IServiceProvider iServiceProvider) {
        p.g(iServiceProvider, "serviceProvider");
        this.serviceProvider = iServiceProvider;
    }

    public final String getToken() {
        return (String) h.f(null, new AnonymousClass1(null), 1, null);
    }

    public final synchronized m1 initialize(String str, String str2) {
        p.g(str2, "source");
        final String str3 = "";
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        if (!initialize$lambda$0(b.a(lazyThreadSafetyMode, new a<ShouldAllowInitialization>() { // from class: com.unity3d.services.UnityAdsSDK$initialize$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.ShouldAllowInitialization, java.lang.Object] */
            public final ShouldAllowInitialization invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str3, s.b(ShouldAllowInitialization.class));
            }
        })).invoke(str)) {
            return p1.b(null, 1, null);
        }
        final String str4 = "";
        ih.h hVarA = b.a(lazyThreadSafetyMode, new a<AlternativeFlowReader>() { // from class: com.unity3d.services.UnityAdsSDK$initialize$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.configuration.AlternativeFlowReader, java.lang.Object] */
            public final AlternativeFlowReader invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str4, s.b(AlternativeFlowReader.class));
            }
        });
        final String str5 = "";
        ih.h hVarA2 = b.a(lazyThreadSafetyMode, new a<InitializeSDK>() { // from class: com.unity3d.services.UnityAdsSDK$initialize$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.services.core.domain.task.InitializeSDK, java.lang.Object] */
            public final InitializeSDK invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, s.b(InitializeSDK.class));
            }
        });
        final String str6 = "";
        ih.h hVarA3 = b.a(lazyThreadSafetyMode, new a<InitializeBoldSDK>() { // from class: com.unity3d.services.UnityAdsSDK$initialize$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.InitializeBoldSDK, java.lang.Object] */
            public final InitializeBoldSDK invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str6, s.b(InitializeBoldSDK.class));
            }
        });
        i0 i0Var = (i0) getServiceProvider().getRegistry().getService("init_scope", s.b(i0.class));
        return h.d(i0Var, null, null, new C00151(str2, i0Var, hVarA, hVarA3, hVarA2, null), 3, null);
    }

    public final m1 load(String str, UnityAdsLoadOptions unityAdsLoadOptions, IUnityAdsLoadListener iUnityAdsLoadListener, UnityBannerSize unityBannerSize) {
        p.g(unityAdsLoadOptions, "loadOptions");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str2 = "";
        initialize(load$lambda$4(b.a(lazyThreadSafetyMode, new a<GetGameId>() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetGameId, java.lang.Object] */
            public final GetGameId invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, s.b(GetGameId.class));
            }
        })).invoke(), "load");
        i0 i0Var = (i0) getServiceProvider().getRegistry().getService("load_scope", s.b(i0.class));
        return h.d(i0Var, null, null, new C00161(str, unityAdsLoadOptions, iUnityAdsLoadListener, unityBannerSize, i0Var, b.a(lazyThreadSafetyMode, new a<Context>() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, java.lang.Object] */
            public final Context invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, s.b(Context.class));
            }
        }), null), 3, null);
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$finishOMIDSession$2, reason: invalid class name */
    /* JADX INFO: compiled from: UnityAdsSDK.kt */
    @d(c = "com.unity3d.services.UnityAdsSDK$finishOMIDSession$2", f = "UnityAdsSDK.kt", l = {203}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements vh.p<i0, c<? super ih.s>, Object> {
        public final /* synthetic */ ih.h<GetAdObject> $getAdObject$delegate;
        public final /* synthetic */ ih.h<OmFinishSession> $omFinishSession$delegate;
        public final /* synthetic */ i0 $omidScope;
        public final /* synthetic */ String $opportunityId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(String str, i0 i0Var, ih.h<? extends GetAdObject> hVar, ih.h<? extends OmFinishSession> hVar2, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$opportunityId = str;
            this.$omidScope = i0Var;
            this.$getAdObject$delegate = hVar;
            this.$omFinishSession$delegate = hVar2;
        }

        public final c<ih.s> create(Object obj, c<?> cVar) {
            return new AnonymousClass2(this.$opportunityId, this.$omidScope, this.$getAdObject$delegate, this.$omFinishSession$delegate, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super ih.s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                AdObject adObjectInvoke = UnityAdsSDK.finishOMIDSession$lambda$18(this.$getAdObject$delegate).invoke(this.$opportunityId);
                if (adObjectInvoke != null) {
                    OmFinishSession omFinishSessionFinishOMIDSession$lambda$19 = UnityAdsSDK.finishOMIDSession$lambda$19(this.$omFinishSession$delegate);
                    this.label = 1;
                    if (omFinishSessionFinishOMIDSession$lambda$19.invoke(adObjectInvoke, this) == objF) {
                        return objF;
                    }
                }
            }
            j0.d(this.$omidScope, null, 1, null);
            return ih.s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$getToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: UnityAdsSDK.kt */
    @d(c = "com.unity3d.services.UnityAdsSDK$getToken$1", f = "UnityAdsSDK.kt", l = {131}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements vh.p<i0, c<? super String>, Object> {
        public int label;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        public final c<ih.s> create(Object obj, c<?> cVar) {
            return UnityAdsSDK.this.new AnonymousClass1(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super String> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                UnityAdsSDK unityAdsSDK = UnityAdsSDK.this;
                this.label = 1;
                obj = unityAdsSDK.fetchToken("true", this);
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$getToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UnityAdsSDK.kt */
    @d(c = "com.unity3d.services.UnityAdsSDK$getToken$2", f = "UnityAdsSDK.kt", l = {147}, m = "invokeSuspend")
    public static final class C00142 extends SuspendLambda implements vh.p<i0, c<? super ih.s>, Object> {
        public final /* synthetic */ ih.h<GetAsyncHeaderBiddingToken> $getAsyncHeaderBiddingToken$delegate;
        public final /* synthetic */ i0 $getTokenScope;
        public final /* synthetic */ IUnityAdsTokenListener $listener;
        public final /* synthetic */ TokenConfiguration $tokenConfiguration;
        public final /* synthetic */ ih.h<TokenNumberProvider> $tokenNumberProvider$delegate;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00142(TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener, i0 i0Var, ih.h<? extends GetAsyncHeaderBiddingToken> hVar, ih.h<? extends TokenNumberProvider> hVar2, c<? super C00142> cVar) {
            super(2, cVar);
            this.$tokenConfiguration = tokenConfiguration;
            this.$listener = iUnityAdsTokenListener;
            this.$getTokenScope = i0Var;
            this.$getAsyncHeaderBiddingToken$delegate = hVar;
            this.$tokenNumberProvider$delegate = hVar2;
        }

        public final c<ih.s> create(Object obj, c<?> cVar) {
            return new C00142(this.$tokenConfiguration, this.$listener, this.$getTokenScope, this.$getAsyncHeaderBiddingToken$delegate, this.$tokenNumberProvider$delegate, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super ih.s> cVar) {
            return ((C00142) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                GetAsyncHeaderBiddingToken token$lambda$8 = UnityAdsSDK.getToken$lambda$8(this.$getAsyncHeaderBiddingToken$delegate);
                int iInvoke = UnityAdsSDK.getToken$lambda$7(this.$tokenNumberProvider$delegate).invoke();
                TokenConfiguration tokenConfiguration = this.$tokenConfiguration;
                IUnityAdsTokenListener iUnityAdsTokenListener = this.$listener;
                this.label = 1;
                if (token$lambda$8.invoke(iInvoke, tokenConfiguration, iUnityAdsTokenListener, this) == objF) {
                    return objF;
                }
            }
            j0.d(this.$getTokenScope, null, 1, null);
            return ih.s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UnityAdsSDK.kt */
    @d(c = "com.unity3d.services.UnityAdsSDK$initialize$1", f = "UnityAdsSDK.kt", l = {87, 89}, m = "invokeSuspend")
    public static final class C00151 extends SuspendLambda implements vh.p<i0, c<? super ih.s>, Object> {
        public final /* synthetic */ ih.h<AlternativeFlowReader> $alternativeFlowReader$delegate;
        public final /* synthetic */ i0 $initScope;
        public final /* synthetic */ ih.h<InitializeBoldSDK> $initializeBoldSDK$delegate;
        public final /* synthetic */ ih.h<InitializeSDK> $initializeSDK$delegate;
        public final /* synthetic */ String $source;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00151(String str, i0 i0Var, ih.h<AlternativeFlowReader> hVar, ih.h<? extends InitializeBoldSDK> hVar2, ih.h<InitializeSDK> hVar3, c<? super C00151> cVar) {
            super(2, cVar);
            this.$source = str;
            this.$initScope = i0Var;
            this.$alternativeFlowReader$delegate = hVar;
            this.$initializeBoldSDK$delegate = hVar2;
            this.$initializeSDK$delegate = hVar3;
        }

        public final c<ih.s> create(Object obj, c<?> cVar) {
            return new C00151(this.$source, this.$initScope, this.$alternativeFlowReader$delegate, this.$initializeBoldSDK$delegate, this.$initializeSDK$delegate, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super ih.s> cVar) {
            return ((C00151) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        kotlin.c.b(obj);
                        ((Result) obj).unbox-impl();
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                }
            } else {
                kotlin.c.b(obj);
                if (UnityAdsSDK.initialize$lambda$1(this.$alternativeFlowReader$delegate).invoke()) {
                    InitializeBoldSDK initializeBoldSDKInitialize$lambda$3 = UnityAdsSDK.initialize$lambda$3(this.$initializeBoldSDK$delegate);
                    String str = this.$source;
                    this.label = 1;
                    if (initializeBoldSDKInitialize$lambda$3.invoke(str, this) == objF) {
                        return objF;
                    }
                } else {
                    InitializeSDK initializeSDKInitialize$lambda$2 = UnityAdsSDK.initialize$lambda$2(this.$initializeSDK$delegate);
                    EmptyParams emptyParams = EmptyParams.INSTANCE;
                    this.label = 2;
                    if (initializeSDKInitialize$lambda$2.m4invokegIAlus(emptyParams, this) == objF) {
                        return objF;
                    }
                }
            }
            j0.d(this.$initScope, null, 1, null);
            return ih.s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UnityAdsSDK.kt */
    @d(c = "com.unity3d.services.UnityAdsSDK$load$1", f = "UnityAdsSDK.kt", l = {110}, m = "invokeSuspend")
    public static final class C00161 extends SuspendLambda implements vh.p<i0, c<? super ih.s>, Object> {
        public final /* synthetic */ UnityBannerSize $bannerSize;
        public final /* synthetic */ ih.h<Context> $context$delegate;
        public final /* synthetic */ IUnityAdsLoadListener $listener;
        public final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        public final /* synthetic */ i0 $loadScope;
        public final /* synthetic */ String $placementId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00161(String str, UnityAdsLoadOptions unityAdsLoadOptions, IUnityAdsLoadListener iUnityAdsLoadListener, UnityBannerSize unityBannerSize, i0 i0Var, ih.h<? extends Context> hVar, c<? super C00161> cVar) {
            super(2, cVar);
            this.$placementId = str;
            this.$loadOptions = unityAdsLoadOptions;
            this.$listener = iUnityAdsLoadListener;
            this.$bannerSize = unityBannerSize;
            this.$loadScope = i0Var;
            this.$context$delegate = hVar;
        }

        public final c<ih.s> create(Object obj, c<?> cVar) {
            return UnityAdsSDK.this.new C00161(this.$placementId, this.$loadOptions, this.$listener, this.$bannerSize, this.$loadScope, this.$context$delegate, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super ih.s> cVar) {
            return ((C00161) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                LegacyLoadUseCase legacyLoadUseCase = (LegacyLoadUseCase) UnityAdsSDK.this.getServiceProvider().getRegistry().getService("", s.b(LegacyLoadUseCase.class));
                Context contextLoad$lambda$5 = UnityAdsSDK.load$lambda$5(this.$context$delegate);
                String str = this.$placementId;
                UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                IUnityAdsLoadListener iUnityAdsLoadListener = this.$listener;
                UnityBannerSize unityBannerSize = this.$bannerSize;
                this.label = 1;
                if (legacyLoadUseCase.invoke(contextLoad$lambda$5, str, unityAdsLoadOptions, iUnityAdsLoadListener, unityBannerSize, this) == objF) {
                    return objF;
                }
            }
            j0.d(this.$loadScope, null, 1, null);
            return ih.s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UnityAdsSDK.kt */
    @d(c = "com.unity3d.services.UnityAdsSDK$show$1", f = "UnityAdsSDK.kt", l = {120}, m = "invokeSuspend")
    public static final class C00171 extends SuspendLambda implements vh.p<i0, c<? super ih.s>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Listeners $listener;
        public final /* synthetic */ String $placementId;
        public final /* synthetic */ LegacyShowUseCase $showBoldSDK;
        public final /* synthetic */ UnityAdsShowOptions $showOptions;
        public final /* synthetic */ i0 $showScope;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00171(LegacyShowUseCase legacyShowUseCase, Activity activity, String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, i0 i0Var, c<? super C00171> cVar) {
            super(2, cVar);
            this.$showBoldSDK = legacyShowUseCase;
            this.$activity = activity;
            this.$placementId = str;
            this.$showOptions = unityAdsShowOptions;
            this.$listener = listeners;
            this.$showScope = i0Var;
        }

        public final c<ih.s> create(Object obj, c<?> cVar) {
            return new C00171(this.$showBoldSDK, this.$activity, this.$placementId, this.$showOptions, this.$listener, this.$showScope, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super ih.s> cVar) {
            return ((C00171) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                LegacyShowUseCase legacyShowUseCase = this.$showBoldSDK;
                Activity activity = this.$activity;
                String str = this.$placementId;
                UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                Listeners listeners = this.$listener;
                this.label = 1;
                if (legacyShowUseCase.invoke(activity, str, unityAdsShowOptions, listeners, this) == objF) {
                    return objF;
                }
            }
            j0.d(this.$showScope, null, 1, null);
            return ih.s.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchToken(String str, c<? super String> cVar) {
        String str2;
        String str3;
        String str4;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str5 = "";
        ih.h hVarA = b.a(lazyThreadSafetyMode, new a<TokenNumberProvider>() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.TokenNumberProvider, java.lang.Object] */
            public final TokenNumberProvider invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, s.b(TokenNumberProvider.class));
            }
        });
        ih.h hVarA2 = b.a(lazyThreadSafetyMode, new a<GetHeaderBiddingToken>() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetHeaderBiddingToken, java.lang.Object] */
            public final GetHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, s.b(GetHeaderBiddingToken.class));
            }
        });
        ih.h hVarA3 = b.a(lazyThreadSafetyMode, new a<GetInitializationState>() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetInitializationState, java.lang.Object] */
            public final GetInitializationState invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, s.b(GetInitializationState.class));
            }
        });
        ih.h hVarA4 = b.a(lazyThreadSafetyMode, new a<SendDiagnosticEvent>() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, s.b(SendDiagnosticEvent.class));
            }
        });
        long jB = j.a.b();
        SendDiagnosticEvent.DefaultImpls.invoke$default(fetchToken$lambda$12(hVarA4), "native_gateway_token_started", null, kotlin.collections.a.k(new Pair[]{i.a("sync", str), i.a("state", GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$11(hVarA3), false, 1, null).toString())}), null, null, null, 58, null);
        if (GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$11(hVarA3), false, 1, null) != InitializationState.INITIALIZED) {
            str2 = "not_initialized";
            str3 = null;
            str4 = null;
        } else {
            try {
                str4 = (String) h.f(null, new UnityAdsSDK$fetchToken$token$1(hVarA2, hVarA, null), 1, null);
                str2 = null;
                str3 = null;
            } catch (Exception e2) {
                String shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(e2, 0, 1, null);
                str2 = "uncaught_exception";
                str3 = shortenedStackTrace$default;
                str4 = null;
            }
        }
        SendDiagnosticEvent sendDiagnosticEventFetchToken$lambda$12 = fetchToken$lambda$12(hVarA4);
        String str6 = str4 == null ? "native_gateway_token_failure_time" : "native_gateway_token_success_time";
        Double dB = oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(jB)));
        Map mapC = k0.c();
        mapC.put("sync", str);
        mapC.put("state", GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$11(hVarA3), false, 1, null).toString());
        if (str2 != null) {
        }
        if (str3 != null) {
            mapC.put("reason_debug", str3);
        }
        ih.s sVar = ih.s.a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventFetchToken$lambda$12, str6, dB, k0.b(mapC), null, null, oh.a.c(fetchToken$lambda$9(hVarA).invoke()), 24, null);
        return str4;
    }

    public static /* synthetic */ m1 initialize$default(UnityAdsSDK unityAdsSDK, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "api";
        }
        return unityAdsSDK.initialize(str, str2);
    }

    public static /* synthetic */ m1 load$default(UnityAdsSDK unityAdsSDK, String str, UnityAdsLoadOptions unityAdsLoadOptions, IUnityAdsLoadListener iUnityAdsLoadListener, UnityBannerSize unityBannerSize, int i, Object obj) {
        if ((i & 8) != 0) {
            unityBannerSize = null;
        }
        return unityAdsSDK.load(str, unityAdsLoadOptions, iUnityAdsLoadListener, unityBannerSize);
    }

    public final m1 finishOMIDSession(String str) {
        p.g(str, "opportunityId");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str2 = "";
        if (!finishOMIDSession$lambda$16(b.a(lazyThreadSafetyMode, new a<AlternativeFlowReader>() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.configuration.AlternativeFlowReader, java.lang.Object] */
            public final AlternativeFlowReader invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, s.b(AlternativeFlowReader.class));
            }
        })).invoke()) {
            z zVarB = p1.b(null, 1, null);
            zVarB.complete();
            return zVarB;
        }
        ih.h hVarA = b.a(lazyThreadSafetyMode, new a<GetAdObject>() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetAdObject, java.lang.Object] */
            public final GetAdObject invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, s.b(GetAdObject.class));
            }
        });
        ih.h hVarA2 = b.a(lazyThreadSafetyMode, new a<OmFinishSession>() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.om.OmFinishSession, java.lang.Object] */
            public final OmFinishSession invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, s.b(OmFinishSession.class));
            }
        });
        i0 i0Var = (i0) getServiceProvider().getRegistry().getService("omid_scope", s.b(i0.class));
        return h.d(i0Var, null, null, new AnonymousClass2(str, i0Var, hVarA, hVarA2, null), 3, null);
    }

    public IServiceProvider getServiceProvider() {
        return this.serviceProvider;
    }

    public final m1 getToken(IUnityAdsTokenListener iUnityAdsTokenListener) {
        return getToken(null, iUnityAdsTokenListener);
    }

    public final void sendBannerDestroyed() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str = "";
        if (sendBannerDestroyed$lambda$20(b.a(lazyThreadSafetyMode, new a<AlternativeFlowReader>() { // from class: com.unity3d.services.UnityAdsSDK$sendBannerDestroyed$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.configuration.AlternativeFlowReader, java.lang.Object] */
            public final AlternativeFlowReader invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, s.b(AlternativeFlowReader.class));
            }
        })).invoke()) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendBannerDestroyed$lambda$21(b.a(lazyThreadSafetyMode, new a<SendDiagnosticEvent>() { // from class: com.unity3d.services.UnityAdsSDK$sendBannerDestroyed$$inlined$inject$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
                public final SendDiagnosticEvent invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str, s.b(SendDiagnosticEvent.class));
                }
            })), "native_banner_destroyed", null, null, null, null, null, 62, null);
        }
    }

    public final m1 show(Activity activity, String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners) {
        p.g(activity, "activity");
        p.g(listeners, "listener");
        i0 i0Var = (i0) getServiceProvider().getRegistry().getService("show_scope", s.b(i0.class));
        return h.d(i0Var, null, null, new C00171((LegacyShowUseCase) getServiceProvider().getRegistry().getService("", s.b(LegacyShowUseCase.class)), activity, str, unityAdsShowOptions, listeners, i0Var, null), 3, null);
    }

    public /* synthetic */ UnityAdsSDK(IServiceProvider iServiceProvider, int i, wh.i iVar) {
        this((i & 1) != 0 ? ServiceProvider.INSTANCE : iServiceProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetHeaderBiddingToken fetchToken$lambda$10(ih.h<? extends GetHeaderBiddingToken> hVar) {
        return (GetHeaderBiddingToken) hVar.getValue();
    }

    private static final GetInitializationState fetchToken$lambda$11(ih.h<? extends GetInitializationState> hVar) {
        return (GetInitializationState) hVar.getValue();
    }

    private static final SendDiagnosticEvent fetchToken$lambda$12(ih.h<? extends SendDiagnosticEvent> hVar) {
        return (SendDiagnosticEvent) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider fetchToken$lambda$9(ih.h<? extends TokenNumberProvider> hVar) {
        return (TokenNumberProvider) hVar.getValue();
    }

    private static final AlternativeFlowReader finishOMIDSession$lambda$16(ih.h<AlternativeFlowReader> hVar) {
        return (AlternativeFlowReader) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdObject finishOMIDSession$lambda$18(ih.h<? extends GetAdObject> hVar) {
        return (GetAdObject) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmFinishSession finishOMIDSession$lambda$19(ih.h<? extends OmFinishSession> hVar) {
        return (OmFinishSession) hVar.getValue();
    }

    private static final GetGameId getToken$lambda$6(ih.h<? extends GetGameId> hVar) {
        return (GetGameId) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider getToken$lambda$7(ih.h<? extends TokenNumberProvider> hVar) {
        return (TokenNumberProvider) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAsyncHeaderBiddingToken getToken$lambda$8(ih.h<? extends GetAsyncHeaderBiddingToken> hVar) {
        return (GetAsyncHeaderBiddingToken) hVar.getValue();
    }

    private static final ShouldAllowInitialization initialize$lambda$0(ih.h<? extends ShouldAllowInitialization> hVar) {
        return (ShouldAllowInitialization) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AlternativeFlowReader initialize$lambda$1(ih.h<AlternativeFlowReader> hVar) {
        return (AlternativeFlowReader) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeSDK initialize$lambda$2(ih.h<InitializeSDK> hVar) {
        return (InitializeSDK) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeBoldSDK initialize$lambda$3(ih.h<? extends InitializeBoldSDK> hVar) {
        return (InitializeBoldSDK) hVar.getValue();
    }

    private static final GetGameId load$lambda$4(ih.h<? extends GetGameId> hVar) {
        return (GetGameId) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context load$lambda$5(ih.h<? extends Context> hVar) {
        return (Context) hVar.getValue();
    }

    private static final AlternativeFlowReader sendBannerDestroyed$lambda$20(ih.h<AlternativeFlowReader> hVar) {
        return (AlternativeFlowReader) hVar.getValue();
    }

    private static final SendDiagnosticEvent sendBannerDestroyed$lambda$21(ih.h<? extends SendDiagnosticEvent> hVar) {
        return (SendDiagnosticEvent) hVar.getValue();
    }

    public final m1 getToken(TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str = "";
        initialize(getToken$lambda$6(b.a(lazyThreadSafetyMode, new a<GetGameId>() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetGameId, java.lang.Object] */
            public final GetGameId invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, s.b(GetGameId.class));
            }
        })).invoke(), "get_token");
        ih.h hVarA = b.a(lazyThreadSafetyMode, new a<TokenNumberProvider>() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.TokenNumberProvider, java.lang.Object] */
            public final TokenNumberProvider invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, s.b(TokenNumberProvider.class));
            }
        });
        ih.h hVarA2 = b.a(lazyThreadSafetyMode, new a<GetAsyncHeaderBiddingToken>() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken, java.lang.Object] */
            public final GetAsyncHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, s.b(GetAsyncHeaderBiddingToken.class));
            }
        });
        i0 i0Var = (i0) getServiceProvider().getRegistry().getService("get_token_scope", s.b(i0.class));
        return h.d(i0Var, null, null, new C00142(tokenConfiguration, iUnityAdsTokenListener, i0Var, hVarA2, hVarA, null), 3, null);
    }
}
