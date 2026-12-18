package com.unity3d.ads.core.domain;

import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import gi.j;
import hi.i0;
import ih.i;
import ih.s;
import java.util.Map;
import jh.k0;
import jh.n;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.TimeoutKt;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: CommonInitAwaitingGetHeaderBiddingToken.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class CommonInitAwaitingGetHeaderBiddingToken implements GetAsyncHeaderBiddingToken {
    private final AwaitInitialization awaitInitialization;
    private boolean didAwaitInit;
    private final GetHeaderBiddingToken getHeaderBiddingToken;
    private final GetInitializationState getInitializationState;
    private IUnityAdsTokenListener listener;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private InitializationState startState;
    private final long startTime;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonInitAwaitingGetHeaderBiddingToken.kt */
    @d(c = "com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken", f = "CommonInitAwaitingGetHeaderBiddingToken.kt", l = {73}, m = "fetchToken")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonInitAwaitingGetHeaderBiddingToken.this.fetchToken(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$invoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonInitAwaitingGetHeaderBiddingToken.kt */
    @d(c = "com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken", f = "CommonInitAwaitingGetHeaderBiddingToken.kt", l = {54, 66}, m = "invoke")
    public static final class C00171 extends ContinuationImpl {
        public int I$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C00171(c<? super C00171> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonInitAwaitingGetHeaderBiddingToken.this.invoke(0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: CommonInitAwaitingGetHeaderBiddingToken.kt */
    @d(c = "com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$invoke$2", f = "CommonInitAwaitingGetHeaderBiddingToken.kt", l = {57}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return CommonInitAwaitingGetHeaderBiddingToken.this.new AnonymousClass2(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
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
                if (n.v(new InitializationState[]{InitializationState.NOT_INITIALIZED, InitializationState.INITIALIZING}, GetInitializationState.DefaultImpls.invoke$default(CommonInitAwaitingGetHeaderBiddingToken.this.getGetInitializationState(), false, 1, null))) {
                    CommonInitAwaitingGetHeaderBiddingToken.this.didAwaitInit = true;
                    AwaitInitialization awaitInitialization = CommonInitAwaitingGetHeaderBiddingToken.this.getAwaitInitialization();
                    this.label = 1;
                    if (AwaitInitialization.DefaultImpls.invoke$default(awaitInitialization, 0L, this, 1, null) == objF) {
                        return objF;
                    }
                }
            }
            return s.a;
        }
    }

    public CommonInitAwaitingGetHeaderBiddingToken(GetHeaderBiddingToken getHeaderBiddingToken, SendDiagnosticEvent sendDiagnosticEvent, GetInitializationState getInitializationState, AwaitInitialization awaitInitialization, SessionRepository sessionRepository, SafeCallbackInvoke safeCallbackInvoke) {
        wh.p.g(getHeaderBiddingToken, "getHeaderBiddingToken");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        wh.p.g(getInitializationState, "getInitializationState");
        wh.p.g(awaitInitialization, "awaitInitialization");
        wh.p.g(sessionRepository, "sessionRepository");
        wh.p.g(safeCallbackInvoke, "safeCallbackInvoke");
        this.getHeaderBiddingToken = getHeaderBiddingToken;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getInitializationState = getInitializationState;
        this.awaitInitialization = awaitInitialization;
        this.sessionRepository = sessionRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.startTime = j.a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.unity3d.ads.TokenConfiguration] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final Object fetchToken(int i, TokenConfiguration tokenConfiguration, c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        Exception e;
        String shortenedStackTrace$default;
        String str;
        ?? r7;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objInvoke = anonymousClass1.result;
        Object objF = nh.a.f();
        int i3 = anonymousClass1.label;
        String str2 = null;
        try {
            if (i3 == 0) {
                kotlin.c.b(objInvoke);
                try {
                    GetHeaderBiddingToken getHeaderBiddingToken = this.getHeaderBiddingToken;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 1;
                    objInvoke = getHeaderBiddingToken.invoke(i, tokenConfiguration, anonymousClass1);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    tokenConfiguration = this;
                } catch (Exception e2) {
                    e = e2;
                    tokenConfiguration = this;
                    shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, 1, null);
                    str = "uncaught_exception";
                    r7 = tokenConfiguration;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = anonymousClass1.I$0;
                CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken = (CommonInitAwaitingGetHeaderBiddingToken) anonymousClass1.L$0;
                kotlin.c.b(objInvoke);
                tokenConfiguration = commonInitAwaitingGetHeaderBiddingToken;
            }
            str = null;
            str2 = (String) objInvoke;
            shortenedStackTrace$default = null;
            r7 = tokenConfiguration;
        } catch (Exception e3) {
            e = e3;
        }
        if (str2 == null) {
            r7.tokenFailure(i, str, shortenedStackTrace$default);
        } else {
            r7.tokenSuccess(i, str2);
        }
        return s.a;
    }

    private final void tokenFailure(int i, String str, String str2) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        Double dValueOf = Double.valueOf(TimeExtensionsKt.elapsedMillis(j.a.b(this.startTime)));
        Map mapC = k0.c();
        mapC.put("sync", "false");
        mapC.put("state", String.valueOf(this.startState));
        mapC.put("complete_state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString());
        mapC.put("awaited_init", String.valueOf(this.didAwaitInit));
        if (str != null) {
        }
        if (str2 != null) {
            mapC.put("reason_debug", str2);
        }
        s sVar = s.a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_gateway_token_failure_time", dValueOf, k0.b(mapC), null, null, Integer.valueOf(i), 24, null);
        this.safeCallbackInvoke.invoke(new vh.a<s>() { // from class: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken.tokenFailure.2
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m8invoke();
                return s.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8invoke() {
                IUnityAdsTokenListener listener = CommonInitAwaitingGetHeaderBiddingToken.this.getListener();
                if (listener != null) {
                    listener.onUnityAdsTokenReady(null);
                }
            }
        });
    }

    public static /* synthetic */ void tokenFailure$default(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        commonInitAwaitingGetHeaderBiddingToken.tokenFailure(i, str, str2);
    }

    private final void tokenStart(int i) {
        this.startState = GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_gateway_token_started", null, kotlin.collections.a.k(new Pair[]{i.a("sync", "false"), i.a("state", String.valueOf(this.startState))}), null, null, Integer.valueOf(i), 26, null);
    }

    private final void tokenSuccess(int i, final String str) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_gateway_token_success_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(j.a.b(this.startTime))), kotlin.collections.a.k(new Pair[]{i.a("sync", "false"), i.a("state", String.valueOf(this.startState)), i.a("complete_state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString()), i.a("awaited_init", String.valueOf(this.didAwaitInit))}), null, null, Integer.valueOf(i), 24, null);
        this.safeCallbackInvoke.invoke(new vh.a<s>() { // from class: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken.tokenSuccess.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m9invoke();
                return s.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m9invoke() {
                IUnityAdsTokenListener listener = CommonInitAwaitingGetHeaderBiddingToken.this.getListener();
                if (listener != null) {
                    listener.onUnityAdsTokenReady(str);
                }
            }
        });
    }

    public final AwaitInitialization getAwaitInitialization() {
        return this.awaitInitialization;
    }

    public final GetHeaderBiddingToken getGetHeaderBiddingToken() {
        return this.getHeaderBiddingToken;
    }

    public final GetInitializationState getGetInitializationState() {
        return this.getInitializationState;
    }

    public final IUnityAdsTokenListener getListener() {
        return this.listener;
    }

    public final SafeCallbackInvoke getSafeCallbackInvoke() {
        return this.safeCallbackInvoke;
    }

    public final SendDiagnosticEvent getSendDiagnosticEvent() {
        return this.sendDiagnosticEvent;
    }

    public final SessionRepository getSessionRepository() {
        return this.sessionRepository;
    }

    /* JADX INFO: renamed from: getStartTime-z9LOYto, reason: not valid java name */
    public final long m7getStartTimez9LOYto() {
        return this.startTime;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object invoke(int i, TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener, c<? super s> cVar) {
        C00171 c00171;
        CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken;
        if (cVar instanceof C00171) {
            c00171 = (C00171) cVar;
            int i2 = c00171.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00171.label = i2 - Integer.MIN_VALUE;
            } else {
                c00171 = new C00171(cVar);
            }
        } else {
            c00171 = new C00171(cVar);
        }
        Object obj = c00171.result;
        Object objF = nh.a.f();
        int i3 = c00171.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i = c00171.I$0;
                tokenConfiguration = (TokenConfiguration) c00171.L$1;
                commonInitAwaitingGetHeaderBiddingToken = (CommonInitAwaitingGetHeaderBiddingToken) c00171.L$0;
                kotlin.c.b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
        kotlin.c.b(obj);
        this.listener = iUnityAdsTokenListener;
        tokenStart(i);
        if (iUnityAdsTokenListener == null) {
            tokenFailure(i, "listener_null", "IUnityAdsTokenListener is null");
            return s.a;
        }
        if (!this.sessionRepository.getShouldInitialize()) {
            tokenFailure(i, "gateway", "!sessionRepository.shouldInitialize");
            return s.a;
        }
        long getTokenTimeoutMs = this.sessionRepository.getNativeConfiguration().getAdOperations().getGetTokenTimeoutMs();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
        c00171.L$0 = this;
        c00171.L$1 = tokenConfiguration;
        c00171.I$0 = i;
        c00171.label = 1;
        if (TimeoutKt.d(getTokenTimeoutMs, anonymousClass2, c00171) == objF) {
            return objF;
        }
        commonInitAwaitingGetHeaderBiddingToken = this;
        if (!commonInitAwaitingGetHeaderBiddingToken.sessionRepository.getShouldInitialize()) {
            commonInitAwaitingGetHeaderBiddingToken.tokenFailure(i, "gateway", "!sessionRepository.shouldInitialize");
            return s.a;
        }
        c00171.L$0 = null;
        c00171.L$1 = null;
        c00171.label = 2;
        if (commonInitAwaitingGetHeaderBiddingToken.fetchToken(i, tokenConfiguration, c00171) == objF) {
            return objF;
        }
        return s.a;
    }

    public final void setListener(IUnityAdsTokenListener iUnityAdsTokenListener) {
        this.listener = iUnityAdsTokenListener;
    }
}
