package com.unity3d.ads.adplayer;

import android.util.Base64;
import androidx.annotation.CallSuper;
import com.google.protobuf.ByteString;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.f;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.adplayer.model.OnActivityDestroyedEvent;
import com.unity3d.ads.adplayer.model.OnAllowedPiiChangeEvent;
import com.unity3d.ads.adplayer.model.OnBroadcastEvent;
import com.unity3d.ads.adplayer.model.OnFocusChangeEvent;
import com.unity3d.ads.adplayer.model.OnGmaEvent;
import com.unity3d.ads.adplayer.model.OnMuteChangeEvent;
import com.unity3d.ads.adplayer.model.OnOfferwallEvent;
import com.unity3d.ads.adplayer.model.OnPrivacyFsmChangeEvent;
import com.unity3d.ads.adplayer.model.OnScarBannerEvent;
import com.unity3d.ads.adplayer.model.OnStorageEvent;
import com.unity3d.ads.adplayer.model.OnUserConsentChangeEvent;
import com.unity3d.ads.adplayer.model.OnVisibilityChangeEvent;
import com.unity3d.ads.adplayer.model.OnVolumeChangeEvent;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.model.OfferwallShowEvent;
import com.unity3d.ads.core.data.model.ScarEvent;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.banners.bridge.BannerBridge;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageEventInfo;
import com.vungle.ads.internal.protos.Sdk;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import hi.g0;
import hi.i0;
import hi.j0;
import ih.i;
import ih.s;
import java.util.LinkedHashMap;
import java.util.Map;
import jh.n;
import ki.g;
import ki.h;
import ki.r;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import org.json.JSONException;
import org.json.JSONObject;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: WebViewAdPlayer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class WebViewAdPlayer implements AdPlayer {
    private final WebViewBridge bridge;
    private final DeviceInfoRepository deviceInfoRepository;
    private final CoroutineDispatcher dispatcher;
    private final h<Boolean> isCompletedManually;
    private final ki.b<String> onBroadcastEvents;
    private final ki.b<LoadEvent> onLoadEvent;
    private final ki.b<OfferwallShowEvent.Show> onOfferwallEvent;
    private final ki.b<ScarEvent.Show> onScarEvent;
    private final ki.b<ShowEvent> onShowEvent;
    private final i0 scope;
    private final g0 scopeCancellationHandler;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final l<StorageEventInfo, s> storageEventCallback;
    private final WebViewContainer webViewContainer;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebViewAdPlayer.kt */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements p<String, c<? super s>, Object> {
        public AnonymousClass1(Object obj) {
            super(2, obj, g.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(String str, c<? super s> cVar) {
            return ((g) ((CallableReference) this).receiver).emit(str, cVar);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebViewAdPlayer.kt */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements p<String, c<? super s>, Object> {
        public AnonymousClass2(Object obj) {
            super(2, obj, WebViewAdPlayer.class, "onBroadcastEvent", "onBroadcastEvent(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(String str, c<? super s> cVar) {
            return ((WebViewAdPlayer) ((CallableReference) this).receiver).onBroadcastEvent(str, cVar);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$requestShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer", f = "WebViewAdPlayer.kt", l = {178, 179, 194}, m = "requestShow")
    public static final class C00171 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public int label;
        public /* synthetic */ Object result;

        public C00171(c<? super C00171> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewAdPlayer.this.requestShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer", f = "WebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE}, m = "sendEvent")
    public static final class C00191 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C00191(c<? super C00191> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewAdPlayer.this.sendEvent(null, this);
        }
    }

    public WebViewAdPlayer(WebViewBridge webViewBridge, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, CoroutineDispatcher coroutineDispatcher, SendDiagnosticEvent sendDiagnosticEvent, WebViewContainer webViewContainer, i0 i0Var) {
        wh.p.g(webViewBridge, "bridge");
        wh.p.g(deviceInfoRepository, "deviceInfoRepository");
        wh.p.g(sessionRepository, "sessionRepository");
        wh.p.g(coroutineDispatcher, "dispatcher");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        wh.p.g(webViewContainer, "webViewContainer");
        wh.p.g(i0Var, "adPlayerScope");
        this.bridge = webViewBridge;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.dispatcher = coroutineDispatcher;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.webViewContainer = webViewContainer;
        h<Boolean> hVarA = r.a(Boolean.FALSE);
        this.isCompletedManually = hVarA;
        l<StorageEventInfo, s> lVar = new l<StorageEventInfo, s>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$storageEventCallback$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StorageEventInfo) obj);
                return s.a;
            }

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$storageEventCallback$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: WebViewAdPlayer.kt */
            @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$storageEventCallback$1$1", f = "WebViewAdPlayer.kt", l = {67}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
                public final /* synthetic */ StorageEventInfo $it;
                public int label;
                public final /* synthetic */ WebViewAdPlayer this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(WebViewAdPlayer webViewAdPlayer, StorageEventInfo storageEventInfo, c<? super AnonymousClass1> cVar) {
                    super(2, cVar);
                    this.this$0 = webViewAdPlayer;
                    this.$it = storageEventInfo;
                }

                public final c<s> create(Object obj, c<?> cVar) {
                    return new AnonymousClass1(this.this$0, this.$it, cVar);
                }

                public final Object invoke(i0 i0Var, c<? super s> cVar) {
                    return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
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
                        WebViewBridge webViewBridge = this.this$0.bridge;
                        OnStorageEvent onStorageEvent = new OnStorageEvent(this.$it.getEventType(), this.$it.getStorageType(), this.$it.getValue());
                        this.label = 1;
                        if (webViewBridge.sendEvent(onStorageEvent, this) == objF) {
                            return objF;
                        }
                    }
                    return s.a;
                }
            }

            public final void invoke(StorageEventInfo storageEventInfo) {
                wh.p.g(storageEventInfo, "it");
                hi.h.d(this.this$0.getScope(), null, null, new AnonymousClass1(this.this$0, storageEventInfo, null), 3, null);
            }
        };
        this.storageEventCallback = lVar;
        WebViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1 webViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1 = new WebViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1(g0.W7, this);
        this.scopeCancellationHandler = webViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1;
        this.scope = j0.h(j0.h(j0.h(i0Var, coroutineDispatcher), new kotlinx.coroutines.b("WebViewAdPlayer")), webViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1);
        final ki.l onInvocation = webViewBridge.getOnInvocation();
        final ki.b<Invocation> bVar = new ki.b<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2", f = "WebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj2);
                        ki.c cVar2 = this.$this_unsafeFlow;
                        if (n.v(new String[]{"com.unity3d.services.ads.api.AdViewer.showScarAd"}, ((Invocation) obj).getLocation())) {
                            anonymousClass1.label = 1;
                            if (cVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj2);
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = onInvocation.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
        this.onScarEvent = new ki.b<ScarEvent.Show>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2", f = "WebViewAdPlayer.kt", l = {224, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    ki.c cVar2;
                    Invocation invocation;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            invocation = (Invocation) anonymousClass1.L$1;
                            cVar2 = (ki.c) anonymousClass1.L$0;
                            kotlin.c.b(obj2);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.c.b(obj2);
                        }
                        return s.a;
                    }
                    kotlin.c.b(obj2);
                    cVar2 = this.$this_unsafeFlow;
                    invocation = (Invocation) obj;
                    anonymousClass1.L$0 = cVar2;
                    anonymousClass1.L$1 = invocation;
                    anonymousClass1.label = 1;
                    if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                        return objF;
                    }
                    if (!wh.p.b(invocation.getLocation(), "com.unity3d.services.ads.api.AdViewer.showScarAd")) {
                        throw new IllegalStateException(("Unexpected location: " + invocation.getLocation()).toString());
                    }
                    ScarEvent.Show show = ScarEvent.Show.INSTANCE;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (cVar2.emit(show, anonymousClass1) == objF) {
                        return objF;
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = bVar.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
        final ki.l onInvocation2 = webViewBridge.getOnInvocation();
        final ki.b<Invocation> bVar2 = new ki.b<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2", f = "WebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj2);
                        ki.c cVar2 = this.$this_unsafeFlow;
                        if (n.v(new String[]{"com.unity3d.services.ads.api.AdViewer.showOfferwallAd"}, ((Invocation) obj).getLocation())) {
                            anonymousClass1.label = 1;
                            if (cVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj2);
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = onInvocation2.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
        this.onOfferwallEvent = new ki.b<OfferwallShowEvent.Show>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2", f = "WebViewAdPlayer.kt", l = {224, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    ki.c cVar2;
                    Invocation invocation;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            invocation = (Invocation) anonymousClass1.L$1;
                            cVar2 = (ki.c) anonymousClass1.L$0;
                            kotlin.c.b(obj2);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.c.b(obj2);
                        }
                        return s.a;
                    }
                    kotlin.c.b(obj2);
                    cVar2 = this.$this_unsafeFlow;
                    invocation = (Invocation) obj;
                    anonymousClass1.L$0 = cVar2;
                    anonymousClass1.L$1 = invocation;
                    anonymousClass1.label = 1;
                    if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                        return objF;
                    }
                    if (!wh.p.b(invocation.getLocation(), "com.unity3d.services.ads.api.AdViewer.showOfferwallAd")) {
                        throw new IllegalStateException(("Unexpected location: " + invocation.getLocation()).toString());
                    }
                    OfferwallShowEvent.Show show = OfferwallShowEvent.Show.INSTANCE;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (cVar2.emit(show, anonymousClass1) == objF) {
                        return objF;
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = bVar2.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
        final ki.l onInvocation3 = webViewBridge.getOnInvocation();
        final ki.b<Invocation> bVar3 = new ki.b<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2", f = "WebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj2);
                        ki.c cVar2 = this.$this_unsafeFlow;
                        if (n.v(WebViewAdPlayerKt.access$getSHOW_EVENTS$p(), ((Invocation) obj).getLocation())) {
                            anonymousClass1.label = 1;
                            if (cVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj2);
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = onInvocation3.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
        this.onShowEvent = ki.d.u(new ki.b<ShowEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2", f = "WebViewAdPlayer.kt", l = {244, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:51:0x00fd */
                /* JADX WARN: Code duplicated, block: B:52:0x00fe */
                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    ki.c cVar2;
                    ShowEvent completed;
                    ShowEvent showEvent;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            showEvent = (ShowEvent) anonymousClass1.L$1;
                            cVar2 = (ki.c) anonymousClass1.L$0;
                            kotlin.c.b(obj2);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.c.b(obj2);
                        }
                        return s.a;
                    }
                    kotlin.c.b(obj2);
                    cVar2 = this.$this_unsafeFlow;
                    Invocation invocation = (Invocation) obj;
                    String location = invocation.getLocation();
                    switch (location) {
                        case "com.unity3d.services.ads.api.AdViewer.cancelShowTimeout":
                            completed = ShowEvent.CancelTimeout.INSTANCE;
                            anonymousClass1.L$0 = cVar2;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.completed":
                            Object objA = n.A(invocation.getParameters());
                            String str = objA instanceof String ? (String) objA : null;
                            completed = new ShowEvent.Completed(wh.p.b(str, "COMPLETED") ? ShowStatus.COMPLETED : wh.p.b(str, "SKIPPED") ? ShowStatus.SKIPPED : ShowStatus.ERROR, null, null, 6, null);
                            anonymousClass1.L$0 = cVar2;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.leftApplication":
                            completed = ShowEvent.LeftApplication.INSTANCE;
                            anonymousClass1.L$0 = cVar2;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.clicked":
                            completed = ShowEvent.Clicked.INSTANCE;
                            anonymousClass1.L$0 = cVar2;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.started":
                            completed = ShowEvent.Started.INSTANCE;
                            anonymousClass1.L$0 = cVar2;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.failed":
                            Object objA2 = n.A(invocation.getParameters());
                            wh.p.e(objA2, "null cannot be cast to non-null type org.json.JSONObject");
                            JSONObject jSONObject = (JSONObject) objA2;
                            int iOptInt = jSONObject.optInt("code");
                            String strOptString = jSONObject.optString("message");
                            wh.p.f(strOptString, "errorMessage");
                            completed = new ShowEvent.Error(strOptString, iOptInt, "adviewer");
                            anonymousClass1.L$0 = cVar2;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        default:
                            if (location.equals("com.unity3d.services.ads.api.AdViewer.cancelShowTimeout")) {
                                completed = ShowEvent.CancelTimeout.INSTANCE;
                                anonymousClass1.L$0 = cVar2;
                                anonymousClass1.L$1 = completed;
                                anonymousClass1.label = 1;
                                if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                    return objF;
                                }
                                showEvent = completed;
                                break;
                            }
                            throw new IllegalStateException("Unexpected location: " + invocation.getLocation());
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (cVar2.emit(showEvent, anonymousClass1) == objF) {
                        return objF;
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = bVar3.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        }, hVarA, new WebViewAdPlayer$onShowEvent$3(null));
        final ki.l onInvocation4 = webViewBridge.getOnInvocation();
        final ki.b<Invocation> bVar4 = new ki.b<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2", f = "WebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj2);
                        ki.c cVar2 = this.$this_unsafeFlow;
                        if (n.v(WebViewAdPlayerKt.access$getLOAD_EVENTS$p(), ((Invocation) obj).getLocation())) {
                            anonymousClass1.label = 1;
                            if (cVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj2);
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = onInvocation4.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
        this.onLoadEvent = ki.d.E(ki.d.C(new ki.b<LoadEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2", f = "WebViewAdPlayer.kt", l = {224, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    ki.c cVar2;
                    Invocation invocation;
                    Object error;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            invocation = (Invocation) anonymousClass1.L$1;
                            cVar2 = (ki.c) anonymousClass1.L$0;
                            kotlin.c.b(obj2);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.c.b(obj2);
                        }
                        return s.a;
                    }
                    kotlin.c.b(obj2);
                    cVar2 = this.$this_unsafeFlow;
                    invocation = (Invocation) obj;
                    anonymousClass1.L$0 = cVar2;
                    anonymousClass1.L$1 = invocation;
                    anonymousClass1.label = 1;
                    if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                        return objF;
                    }
                    if (wh.p.b(invocation.getLocation(), "com.unity3d.services.ads.api.AdViewer.loadError")) {
                        Object objA = n.A(invocation.getParameters());
                        wh.p.e(objA, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject = (JSONObject) objA;
                        int iOptInt = jSONObject.optInt("code");
                        String strOptString = jSONObject.optString("message");
                        wh.p.f(strOptString, "errorMessage");
                        error = new LoadEvent.Error(strOptString, iOptInt);
                    } else {
                        error = LoadEvent.Completed.INSTANCE;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (cVar2.emit(error, anonymousClass1) == objF) {
                        return objF;
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = bVar4.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        }, getScope(), kotlinx.coroutines.flow.a.a.a(), 1), 1);
        final ki.l onInvocation5 = webViewBridge.getOnInvocation();
        final ki.b<Invocation> bVar5 = new ki.b<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2", f = "WebViewAdPlayer.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj2);
                        ki.c cVar2 = this.$this_unsafeFlow;
                        if (wh.p.b(((Invocation) obj).getLocation(), "com.unity3d.services.ads.api.AdViewer.broadcastEvent")) {
                            anonymousClass1.label = 1;
                            if (cVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj2);
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = onInvocation5.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
        ki.b<String> bVar6 = new ki.b<String>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2", f = "WebViewAdPlayer.kt", l = {224, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    ki.c cVar2;
                    Invocation invocation;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(cVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            invocation = (Invocation) anonymousClass1.L$1;
                            cVar2 = (ki.c) anonymousClass1.L$0;
                            kotlin.c.b(obj2);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.c.b(obj2);
                        }
                        return s.a;
                    }
                    kotlin.c.b(obj2);
                    cVar2 = this.$this_unsafeFlow;
                    invocation = (Invocation) obj;
                    anonymousClass1.L$0 = cVar2;
                    anonymousClass1.L$1 = invocation;
                    anonymousClass1.label = 1;
                    if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                        return objF;
                    }
                    String string = n.A(invocation.getParameters()).toString();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (cVar2.emit(string, anonymousClass1) == objF) {
                        return objF;
                    }
                    return s.a;
                }
            }

            public Object collect(ki.c cVar, c cVar2) {
                Object objCollect = bVar5.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
        this.onBroadcastEvents = bVar6;
        Storage.Companion.addStorageEventCallback(lVar);
        AdPlayer.Companion companion = AdPlayer.Companion;
        ki.d.w(ki.d.z(bVar6, new AnonymousClass1(companion.getBroadcastEventChannel())), getScope());
        ki.d.w(ki.d.z(companion.getBroadcastEventChannel(), new AnonymousClass2(this)), getScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public final Object sendEvent(vh.a<? extends WebViewEvent> aVar, c<? super s> cVar) {
        C00191 c00191;
        vh.a<? extends WebViewEvent> aVar2;
        WebViewAdPlayer webViewAdPlayer;
        if (cVar instanceof C00191) {
            c00191 = (C00191) cVar;
            int i = c00191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00191.label = i - Integer.MIN_VALUE;
            } else {
                c00191 = new C00191(cVar);
            }
        } else {
            c00191 = new C00191(cVar);
        }
        Object objD = c00191.result;
        Object objF = nh.a.f();
        int i2 = c00191.label;
        if (i2 != 0) {
            if (i2 == 1) {
                aVar2 = (vh.a) c00191.L$1;
                webViewAdPlayer = (WebViewAdPlayer) c00191.L$0;
                kotlin.c.b(objD);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(objD);
            }
            return s.a;
        }
        kotlin.c.b(objD);
        ki.b<LoadEvent> onLoadEvent = getOnLoadEvent();
        c00191.L$0 = this;
        aVar2 = aVar;
        c00191.L$1 = aVar2;
        c00191.label = 1;
        objD = ki.d.D(onLoadEvent, c00191);
        if (objD == objF) {
            return objF;
        }
        webViewAdPlayer = this;
        LoadEvent loadEvent = (LoadEvent) objD;
        if (loadEvent instanceof LoadEvent.Error) {
            LoadEvent.Error error = (LoadEvent.Error) loadEvent;
            SendDiagnosticEvent.DefaultImpls.invoke$default(webViewAdPlayer.sendDiagnosticEvent, "bridge_send_event_failed", null, kotlin.collections.a.k(new Pair[]{i.a("reason", "adviewer"), i.a("reason_debug", error.getMessage()), i.a("reason_code", String.valueOf(error.getErrorCode()))}), null, null, null, 58, null);
            return s.a;
        }
        WebViewEvent webViewEvent = (WebViewEvent) aVar2.invoke();
        WebViewBridge webViewBridge = webViewAdPlayer.bridge;
        c00191.L$0 = null;
        c00191.L$1 = null;
        c00191.label = 2;
        if (webViewBridge.sendEvent(webViewEvent, c00191) == objF) {
            return objF;
        }
        return s.a;
    }

    public void dispatchShowCompleted() {
        this.isCompletedManually.setValue(Boolean.TRUE);
    }

    public ki.b<LoadEvent> getOnLoadEvent() {
        return this.onLoadEvent;
    }

    public ki.b<OfferwallShowEvent.Show> getOnOfferwallEvent() {
        return this.onOfferwallEvent;
    }

    public ki.b<ScarEvent.Show> getOnScarEvent() {
        return this.onScarEvent;
    }

    public ki.b<ShowEvent> getOnShowEvent() {
        return this.onShowEvent;
    }

    public i0 getScope() {
        return this.scope;
    }

    public WebViewContainer getWebViewContainer() {
        return this.webViewContainer;
    }

    public Object onAllowedPiiChange(final byte[] bArr, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.onAllowedPiiChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m3invoke() {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                wh.p.f(strEncodeToString, "encodeToString(value, Base64.NO_WRAP)");
                return new OnAllowedPiiChangeEvent(strEncodeToString);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object onBroadcastEvent(final String str, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.onBroadcastEvent.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m4invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("eventType");
                String strOptString = jSONObject.optString(f.B);
                wh.p.f(string, "eventType");
                return new OnBroadcastEvent(string, strOptString);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0128 */
    /* JADX WARN: Code duplicated, block: B:35:0x013b */
    /* JADX WARN: Code duplicated, block: B:40:0x0161 */
    /* JADX WARN: Code duplicated, block: B:43:0x0189 */
    /* JADX WARN: Code duplicated, block: B:47:0x014e */
    /* JADX WARN: Code duplicated, block: B:49:0x0135 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object requestShow(Map<String, ? extends Object> map, c<? super s> cVar) throws JSONException {
        C00171 c00171;
        JSONObject jSONObject;
        WebViewAdPlayer webViewAdPlayer;
        Map<String, ? extends Object> map2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String str;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        Map<String, ? extends Object> map3;
        WebViewAdPlayer webViewAdPlayer2;
        String str2;
        JSONObject jSONObject6;
        WebViewBridge webViewBridge;
        Object[] objArr;
        LinkedHashMap linkedHashMap;
        if (cVar instanceof C00171) {
            c00171 = (C00171) cVar;
            int i = c00171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00171.label = i - Integer.MIN_VALUE;
            } else {
                c00171 = new C00171(cVar);
            }
        } else {
            c00171 = new C00171(cVar);
        }
        Object privacyFsm = c00171.result;
        Object objF = nh.a.f();
        int i2 = c00171.label;
        if (i2 != 0) {
            if (i2 == 1) {
                jSONObject2 = (JSONObject) c00171.L$5;
                String str3 = (String) c00171.L$4;
                JSONObject jSONObject7 = (JSONObject) c00171.L$3;
                jSONObject3 = (JSONObject) c00171.L$2;
                map2 = (Map) c00171.L$1;
                webViewAdPlayer = (WebViewAdPlayer) c00171.L$0;
                kotlin.c.b(privacyFsm);
                str = str3;
                jSONObject = jSONObject7;
            } else if (i2 == 2) {
                jSONObject6 = (JSONObject) c00171.L$5;
                str2 = (String) c00171.L$4;
                jSONObject4 = (JSONObject) c00171.L$3;
                jSONObject5 = (JSONObject) c00171.L$2;
                map3 = (Map) c00171.L$1;
                webViewAdPlayer2 = (WebViewAdPlayer) c00171.L$0;
                kotlin.c.b(privacyFsm);
                jSONObject6.put(str2, ProtobufExtensionsKt.toBase64$default((ByteString) privacyFsm, false, 1, null));
                ByteString byteString = ((AllowedPiiOuterClass.AllowedPii) webViewAdPlayer2.deviceInfoRepository.getAllowedPii().getValue()).toByteString();
                wh.p.f(byteString, "deviceInfoRepository.all…dPii.value.toByteString()");
                jSONObject4.put("allowedPii", ProtobufExtensionsKt.toBase64$default(byteString, false, 1, null));
                if (map3 != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, ? extends Object> entry : map3.entrySet()) {
                        if (!wh.p.b(entry.getKey(), LegacyShowUseCase.KEY_OBJECT_ID)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!linkedHashMap.isEmpty()) {
                        jSONObject4.put("showOptions", new JSONObject(linkedHashMap));
                    }
                }
                webViewBridge = webViewAdPlayer2.bridge;
                objArr = new Object[]{jSONObject5};
                c00171.L$0 = null;
                c00171.L$1 = null;
                c00171.L$2 = null;
                c00171.L$3 = null;
                c00171.L$4 = null;
                c00171.L$5 = null;
                c00171.label = 3;
                if (webViewBridge.request("webview", "show", objArr, c00171) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(privacyFsm);
            }
            return s.a;
        }
        kotlin.c.b(privacyFsm);
        DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo = this.deviceInfoRepository.getDynamicDeviceInfo();
        jSONObject = new JSONObject();
        jSONObject.put("orientation", this.deviceInfoRepository.getOrientation());
        jSONObject.put("connectionType", this.deviceInfoRepository.getConnectionTypeStr());
        jSONObject.put("isMuted", this.deviceInfoRepository.getRingerMode() != 2);
        jSONObject.put("volume", dynamicDeviceInfo.getAndroid().getVolume());
        SessionRepository sessionRepository = this.sessionRepository;
        c00171.L$0 = this;
        c00171.L$1 = map;
        c00171.L$2 = jSONObject;
        c00171.L$3 = jSONObject;
        c00171.L$4 = "privacy";
        c00171.L$5 = jSONObject;
        c00171.label = 1;
        Object privacy = sessionRepository.getPrivacy(c00171);
        if (privacy == objF) {
            return objF;
        }
        webViewAdPlayer = this;
        map2 = map;
        jSONObject2 = jSONObject;
        jSONObject3 = jSONObject2;
        str = "privacy";
        privacyFsm = privacy;
        jSONObject2.put(str, ProtobufExtensionsKt.toBase64$default((ByteString) privacyFsm, false, 1, null));
        SessionRepository sessionRepository2 = webViewAdPlayer.sessionRepository;
        c00171.L$0 = webViewAdPlayer;
        c00171.L$1 = map2;
        c00171.L$2 = jSONObject3;
        c00171.L$3 = jSONObject;
        c00171.L$4 = "privacyFsm";
        c00171.L$5 = jSONObject;
        c00171.label = 2;
        privacyFsm = sessionRepository2.getPrivacyFsm(c00171);
        if (privacyFsm == objF) {
            return objF;
        }
        jSONObject4 = jSONObject;
        jSONObject5 = jSONObject3;
        map3 = map2;
        webViewAdPlayer2 = webViewAdPlayer;
        str2 = "privacyFsm";
        jSONObject6 = jSONObject4;
        jSONObject6.put(str2, ProtobufExtensionsKt.toBase64$default((ByteString) privacyFsm, false, 1, null));
        ByteString byteString2 = ((AllowedPiiOuterClass.AllowedPii) webViewAdPlayer2.deviceInfoRepository.getAllowedPii().getValue()).toByteString();
        wh.p.f(byteString2, "deviceInfoRepository.all…dPii.value.toByteString()");
        jSONObject4.put("allowedPii", ProtobufExtensionsKt.toBase64$default(byteString2, false, 1, null));
        if (map3 != null) {
            linkedHashMap = new LinkedHashMap();
            while (r15.hasNext()) {
                if (!wh.p.b(entry.getKey(), LegacyShowUseCase.KEY_OBJECT_ID)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                jSONObject4.put("showOptions", new JSONObject(linkedHashMap));
            }
        }
        webViewBridge = webViewAdPlayer2.bridge;
        objArr = new Object[]{jSONObject5};
        c00171.L$0 = null;
        c00171.L$1 = null;
        c00171.L$2 = null;
        c00171.L$3 = null;
        c00171.L$4 = null;
        c00171.L$5 = null;
        c00171.label = 3;
        if (webViewBridge.request("webview", "show", objArr, c00171) == objF) {
            return objF;
        }
        return s.a;
    }

    public Object sendActivityDestroyed(c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendActivityDestroyed.2
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m5invoke() {
                return new OnActivityDestroyedEvent();
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendFocusChange(final boolean z, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendFocusChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m6invoke() {
                return new OnFocusChangeEvent(z);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendGmaEvent(final GMAEvent gMAEvent, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendGmaEvent.2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m7invoke() {
                return new OnGmaEvent(gMAEvent);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendMuteChange(final boolean z, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendMuteChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m8invoke() {
                return new OnMuteChangeEvent(z);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendOfferwallEvent(final OfferwallEvent offerwallEvent, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendOfferwallEvent.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m9invoke() {
                return new OnOfferwallEvent(offerwallEvent);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendPrivacyFsmChange(final byte[] bArr, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendPrivacyFsmChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m10invoke() {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                wh.p.f(strEncodeToString, "encodeToString(value, Base64.NO_WRAP)");
                return new OnPrivacyFsmChangeEvent(strEncodeToString);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendScarBannerEvent(final BannerBridge.BannerEvent bannerEvent, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendScarBannerEvent.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m11invoke() {
                return new OnScarBannerEvent(bannerEvent);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendUserConsentChange(final byte[] bArr, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendUserConsentChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m12invoke() {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                wh.p.f(strEncodeToString, "encodeToString(value, Base64.NO_WRAP)");
                return new OnUserConsentChangeEvent(strEncodeToString);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendVisibilityChange(final boolean z, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendVisibilityChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m13invoke() {
                return new OnVisibilityChangeEvent(z);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    public Object sendVolumeChange(final double d, c<? super s> cVar) {
        Object objSendEvent = sendEvent(new vh.a<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendVolumeChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final WebViewEvent m14invoke() {
                return new OnVolumeChangeEvent(d);
            }
        }, cVar);
        return objSendEvent == nh.a.f() ? objSendEvent : s.a;
    }

    @CallSuper
    public Object destroy(c<? super s> cVar) {
        return AdPlayer.DefaultImpls.destroy(this, cVar);
    }

    public void show(ShowOptions showOptions) {
        AdPlayer.DefaultImpls.show(this, showOptions);
    }
}
