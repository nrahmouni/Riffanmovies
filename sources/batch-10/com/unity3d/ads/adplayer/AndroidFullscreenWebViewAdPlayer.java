package com.unity3d.ads.adplayer;

import android.app.Activity;
import android.content.Intent;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.manager.ScarManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OfferwallShowEvent;
import com.unity3d.ads.core.data.model.ScarEvent;
import com.unity3d.ads.core.data.model.SessionChange;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import com.unity3d.ads.core.domain.scar.GmaEventData;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.banners.bridge.BannerBridge;
import hi.i0;
import hi.m1;
import hi.o0;
import hi.w;
import hi.y;
import ih.e;
import ih.h;
import ih.s;
import java.util.Map;
import java.util.UUID;
import jh.k0;
import ki.g;
import ki.m;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import mh.c;
import oh.d;
import org.json.JSONObject;
import vh.p;
import wh.i;
import wh.l;

/* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AndroidFullscreenWebViewAdPlayer implements AdPlayer, FullscreenAdPlayer {
    public static final Companion Companion = new Companion(null);
    private static final g<DisplayMessage> displayMessages = m.b(0, 0, null, 7, null);
    private final h adObject$delegate;
    private final AdRepository adRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final OfferwallManager offerwallManager;
    private final OpenMeasurementRepository openMeasurementRepository;
    private final String opportunityId;
    private final ScarManager scarManager;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final WebViewAdPlayer webViewAdPlayer;
    private final AndroidWebViewContainer webViewContainer;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {170, 175, 179, 181}, m = "destroy")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return AndroidFullscreenWebViewAdPlayer.this.destroy(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {144, 149}, m = "invokeSuspend")
    public static final class AnonymousClass10 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ ShowOptions $showOptions;
        public int label;

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$4, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
        public /* synthetic */ class AnonymousClass4 implements ki.c, l {
            public final /* synthetic */ WebViewAdPlayer $tmp0;

            public AnonymousClass4(WebViewAdPlayer webViewAdPlayer) {
                this.$tmp0 = webViewAdPlayer;
            }

            public final Object emit(OfferwallEvent offerwallEvent, c<? super s> cVar) {
                Object objSendOfferwallEvent = this.$tmp0.sendOfferwallEvent(offerwallEvent, cVar);
                return objSendOfferwallEvent == nh.a.f() ? objSendOfferwallEvent : s.a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof ki.c) && (obj instanceof l)) {
                    return wh.p.b(getFunctionDelegate(), ((l) obj).getFunctionDelegate());
                }
                return false;
            }

            public final e<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.$tmp0, WebViewAdPlayer.class, "sendOfferwallEvent", "sendOfferwallEvent(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // ki.c
            public /* bridge */ /* synthetic */ Object emit(Object obj, c cVar) {
                return emit((OfferwallEvent) obj, (c<? super s>) cVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(ShowOptions showOptions, c<? super AnonymousClass10> cVar) {
            super(2, cVar);
            this.$showOptions = showOptions;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidFullscreenWebViewAdPlayer.this.new AnonymousClass10(this.$showOptions, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass10) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
        @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {143}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements p<ki.c<? super OfferwallShowEvent>, c<? super s>, Object> {
            public final /* synthetic */ ShowOptions $showOptions;
            public int label;
            public final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, ShowOptions showOptions, c<? super AnonymousClass1> cVar) {
                super(2, cVar);
                this.this$0 = androidFullscreenWebViewAdPlayer;
                this.$showOptions = showOptions;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                return new AnonymousClass1(this.this$0, this.$showOptions, cVar);
            }

            public final Object invoke(ki.c<? super OfferwallShowEvent> cVar, c<? super s> cVar2) {
                return ((AnonymousClass1) create(cVar, cVar2)).invokeSuspend(s.a);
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
                    g<DisplayMessage> displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    DisplayMessage.DisplayReady displayReady = new DisplayMessage.DisplayReady(this.this$0.opportunityId, ((AndroidShowOptions) this.$showOptions).getUnityAdsShowOptions());
                    this.label = 1;
                    if (displayMessages.emit(displayReady, this) == objF) {
                        return objF;
                    }
                }
                return s.a;
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$2, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
        @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass2 extends SuspendLambda implements p<OfferwallShowEvent, c<? super Boolean>, Object> {
            public /* synthetic */ Object L$0;
            public int label;

            public AnonymousClass2(c<? super AnonymousClass2> cVar) {
                super(2, cVar);
            }

            public final c<s> create(Object obj, c<?> cVar) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            public final Object invoke(OfferwallShowEvent offerwallShowEvent, c<? super Boolean> cVar) {
                return ((AnonymousClass2) create(offerwallShowEvent, cVar)).invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.label == 0) {
                    kotlin.c.b(obj);
                    return oh.a.a(wh.p.b((OfferwallShowEvent) this.L$0, OfferwallShowEvent.Show.INSTANCE));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                }
                return s.a;
            }
            kotlin.c.b(obj);
            ki.b bVarA = ki.d.A(AndroidFullscreenWebViewAdPlayer.this.getOnOfferwallEvent(), new AnonymousClass1(AndroidFullscreenWebViewAdPlayer.this, this.$showOptions, null));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            this.label = 1;
            if (ki.d.s(bVarA, anonymousClass2, this) == objF) {
                return objF;
            }
            OfferwallManager offerwallManager = AndroidFullscreenWebViewAdPlayer.this.offerwallManager;
            String offerwallPlacementName = ((AndroidShowOptions) this.$showOptions).getOfferwallPlacementName();
            if (offerwallPlacementName == null) {
                offerwallPlacementName = "";
            }
            final ki.l lVarC = ki.d.C(offerwallManager.showAd(offerwallPlacementName), AndroidFullscreenWebViewAdPlayer.this.getScope(), kotlinx.coroutines.flow.a.a.a(), 5);
            ki.b<OfferwallEvent> bVar = new ki.b<OfferwallEvent>() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$invokeSuspend$$inlined$mapNotNull$1

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                public static final class AnonymousClass2<T> implements ki.c {
                    public final /* synthetic */ ki.c $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$10$invokeSuspend$$inlined$mapNotNull$1$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {225}, m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        public Object L$0;
                        public int label;
                        public /* synthetic */ Object result;

                        public AnonymousClass1(c cVar) {
                            super(cVar);
                        }

                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Cue.TYPE_UNSET;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(ki.c cVar) {
                        this.$this_unsafeFlow = cVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                    @Override // ki.c
                    public final Object emit(Object obj, c cVar) {
                        AnonymousClass1 anonymousClass1;
                        if (cVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) cVar;
                            int i = anonymousClass1.label;
                            if ((i & Cue.TYPE_UNSET) != 0) {
                                anonymousClass1.label = i - Cue.TYPE_UNSET;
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
                            OfferwallEvent offerwallEvent = ((OfferwallEventData) obj).getOfferwallEvent();
                            if (offerwallEvent != null) {
                                anonymousClass1.label = 1;
                                if (cVar2.emit(offerwallEvent, anonymousClass1) == objF) {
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

                @Override // ki.b
                public Object collect(ki.c<? super OfferwallEvent> cVar, c cVar2) {
                    Object objCollect = lVarC.collect(new AnonymousClass2(cVar), cVar2);
                    return objCollect == nh.a.f() ? objCollect : s.a;
                }
            };
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(AndroidFullscreenWebViewAdPlayer.this.webViewAdPlayer);
            this.label = 2;
            if (bVar.collect(anonymousClass4, this) == objF) {
                return objF;
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    public /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements p<DisplayMessage, c<? super s>, Object> {
        public AnonymousClass3(Object obj) {
            super(2, obj, AndroidFullscreenWebViewAdPlayer.class, "displayEventsRouter", "displayEventsRouter(Lcom/unity3d/ads/adplayer/DisplayMessage;)Lkotlinx/coroutines/Job;", 12);
        }

        public final Object invoke(DisplayMessage displayMessage, c<? super s> cVar) {
            return AndroidFullscreenWebViewAdPlayer.show$displayEventsRouter((AndroidFullscreenWebViewAdPlayer) ((AdaptedFunctionReference) this).receiver, displayMessage, cVar);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements p<VolumeSettingsChange, c<? super s>, Object> {
        public AnonymousClass4(Object obj) {
            super(2, obj, AndroidFullscreenWebViewAdPlayer.class, "handleVolumeSettingsChange", "handleVolumeSettingsChange(Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(VolumeSettingsChange volumeSettingsChange, c<? super s> cVar) {
            return ((AndroidFullscreenWebViewAdPlayer) ((CallableReference) this).receiver).handleVolumeSettingsChange(volumeSettingsChange, cVar);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$7, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    public /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements p<SessionChange, c<? super s>, Object> {
        public AnonymousClass7(Object obj) {
            super(2, obj, AndroidFullscreenWebViewAdPlayer.class, "handleSessionChange", "handleSessionChange(Lcom/unity3d/ads/core/data/model/SessionChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(SessionChange sessionChange, c<? super s> cVar) {
            return ((AndroidFullscreenWebViewAdPlayer) ((CallableReference) this).receiver).handleSessionChange(sessionChange, cVar);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {131, 135}, m = "invokeSuspend")
    public static final class AnonymousClass9 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ ki.l<GmaEventData> $scarEvents;
        public final /* synthetic */ ShowOptions $showOptions;
        public int label;

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$4, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
        public /* synthetic */ class AnonymousClass4 implements ki.c, l {
            public final /* synthetic */ WebViewAdPlayer $tmp0;

            public AnonymousClass4(WebViewAdPlayer webViewAdPlayer) {
                this.$tmp0 = webViewAdPlayer;
            }

            public final Object emit(GMAEvent gMAEvent, c<? super s> cVar) {
                Object objSendGmaEvent = this.$tmp0.sendGmaEvent(gMAEvent, cVar);
                return objSendGmaEvent == nh.a.f() ? objSendGmaEvent : s.a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof ki.c) && (obj instanceof l)) {
                    return wh.p.b(getFunctionDelegate(), ((l) obj).getFunctionDelegate());
                }
                return false;
            }

            public final e<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.$tmp0, WebViewAdPlayer.class, "sendGmaEvent", "sendGmaEvent(Lcom/unity3d/scar/adapter/common/GMAEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // ki.c
            public /* bridge */ /* synthetic */ Object emit(Object obj, c cVar) {
                return emit((GMAEvent) obj, (c<? super s>) cVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(ki.l<GmaEventData> lVar, ShowOptions showOptions, c<? super AnonymousClass9> cVar) {
            super(2, cVar);
            this.$scarEvents = lVar;
            this.$showOptions = showOptions;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidFullscreenWebViewAdPlayer.this.new AnonymousClass9(this.$scarEvents, this.$showOptions, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass9) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
        @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {130}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements p<ki.c<? super ScarEvent>, c<? super s>, Object> {
            public final /* synthetic */ ShowOptions $showOptions;
            public int label;
            public final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, ShowOptions showOptions, c<? super AnonymousClass1> cVar) {
                super(2, cVar);
                this.this$0 = androidFullscreenWebViewAdPlayer;
                this.$showOptions = showOptions;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                return new AnonymousClass1(this.this$0, this.$showOptions, cVar);
            }

            public final Object invoke(ki.c<? super ScarEvent> cVar, c<? super s> cVar2) {
                return ((AnonymousClass1) create(cVar, cVar2)).invokeSuspend(s.a);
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
                    g<DisplayMessage> displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    DisplayMessage.DisplayReady displayReady = new DisplayMessage.DisplayReady(this.this$0.opportunityId, ((AndroidShowOptions) this.$showOptions).getUnityAdsShowOptions());
                    this.label = 1;
                    if (displayMessages.emit(displayReady, this) == objF) {
                        return objF;
                    }
                }
                return s.a;
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$2, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
        @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass2 extends SuspendLambda implements p<ScarEvent, c<? super Boolean>, Object> {
            public /* synthetic */ Object L$0;
            public int label;

            public AnonymousClass2(c<? super AnonymousClass2> cVar) {
                super(2, cVar);
            }

            public final c<s> create(Object obj, c<?> cVar) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            public final Object invoke(ScarEvent scarEvent, c<? super Boolean> cVar) {
                return ((AnonymousClass2) create(scarEvent, cVar)).invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.label == 0) {
                    kotlin.c.b(obj);
                    return oh.a.a(wh.p.b((ScarEvent) this.L$0, ScarEvent.Show.INSTANCE));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                }
                return s.a;
            }
            kotlin.c.b(obj);
            ki.b bVarA = ki.d.A(AndroidFullscreenWebViewAdPlayer.this.getOnScarEvent(), new AnonymousClass1(AndroidFullscreenWebViewAdPlayer.this, this.$showOptions, null));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            this.label = 1;
            if (ki.d.s(bVarA, anonymousClass2, this) == objF) {
                return objF;
            }
            final ki.l<GmaEventData> lVar = this.$scarEvents;
            ki.b<GMAEvent> bVar = new ki.b<GMAEvent>() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$invokeSuspend$$inlined$mapNotNull$1

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                public static final class AnonymousClass2<T> implements ki.c {
                    public final /* synthetic */ ki.c $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9$invokeSuspend$$inlined$mapNotNull$1$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {225}, m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        public Object L$0;
                        public int label;
                        public /* synthetic */ Object result;

                        public AnonymousClass1(c cVar) {
                            super(cVar);
                        }

                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Cue.TYPE_UNSET;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(ki.c cVar) {
                        this.$this_unsafeFlow = cVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                    @Override // ki.c
                    public final Object emit(Object obj, c cVar) {
                        AnonymousClass1 anonymousClass1;
                        if (cVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) cVar;
                            int i = anonymousClass1.label;
                            if ((i & Cue.TYPE_UNSET) != 0) {
                                anonymousClass1.label = i - Cue.TYPE_UNSET;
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
                            GMAEvent gmaEvent = ((GmaEventData) obj).getGmaEvent();
                            if (gmaEvent != null) {
                                anonymousClass1.label = 1;
                                if (cVar2.emit(gmaEvent, anonymousClass1) == objF) {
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

                @Override // ki.b
                public Object collect(ki.c<? super GMAEvent> cVar, c cVar2) {
                    Object objCollect = lVar.collect(new AnonymousClass2(cVar), cVar2);
                    return objCollect == nh.a.f() ? objCollect : s.a;
                }
            };
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(AndroidFullscreenWebViewAdPlayer.this.webViewAdPlayer);
            this.label = 2;
            if (bVar.collect(anonymousClass4, this) == objF) {
                return objF;
            }
            return s.a;
        }
    }

    public void dispatchShowCompleted() {
        this.webViewAdPlayer.dispatchShowCompleted();
    }

    public ki.b<LoadEvent> getOnLoadEvent() {
        return this.webViewAdPlayer.getOnLoadEvent();
    }

    public ki.b<OfferwallShowEvent> getOnOfferwallEvent() {
        return this.webViewAdPlayer.getOnOfferwallEvent();
    }

    public ki.b<ScarEvent> getOnScarEvent() {
        return this.webViewAdPlayer.getOnScarEvent();
    }

    public ki.b<ShowEvent> getOnShowEvent() {
        return this.webViewAdPlayer.getOnShowEvent();
    }

    public i0 getScope() {
        return this.webViewAdPlayer.getScope();
    }

    public Object onAllowedPiiChange(byte[] bArr, c<? super s> cVar) {
        return this.webViewAdPlayer.onAllowedPiiChange(bArr, cVar);
    }

    public Object onBroadcastEvent(String str, c<? super s> cVar) {
        return this.webViewAdPlayer.onBroadcastEvent(str, cVar);
    }

    public Object requestShow(Map<String, ? extends Object> map, c<? super s> cVar) {
        return this.webViewAdPlayer.requestShow(map, cVar);
    }

    public Object sendActivityDestroyed(c<? super s> cVar) {
        return this.webViewAdPlayer.sendActivityDestroyed(cVar);
    }

    public Object sendFocusChange(boolean z, c<? super s> cVar) {
        return this.webViewAdPlayer.sendFocusChange(z, cVar);
    }

    public Object sendGmaEvent(GMAEvent gMAEvent, c<? super s> cVar) {
        return this.webViewAdPlayer.sendGmaEvent(gMAEvent, cVar);
    }

    public Object sendMuteChange(boolean z, c<? super s> cVar) {
        return this.webViewAdPlayer.sendMuteChange(z, cVar);
    }

    public Object sendOfferwallEvent(OfferwallEvent offerwallEvent, c<? super s> cVar) {
        return this.webViewAdPlayer.sendOfferwallEvent(offerwallEvent, cVar);
    }

    public Object sendPrivacyFsmChange(byte[] bArr, c<? super s> cVar) {
        return this.webViewAdPlayer.sendPrivacyFsmChange(bArr, cVar);
    }

    public Object sendScarBannerEvent(BannerBridge.BannerEvent bannerEvent, c<? super s> cVar) {
        return this.webViewAdPlayer.sendScarBannerEvent(bannerEvent, cVar);
    }

    public Object sendUserConsentChange(byte[] bArr, c<? super s> cVar) {
        return this.webViewAdPlayer.sendUserConsentChange(bArr, cVar);
    }

    public Object sendVisibilityChange(boolean z, c<? super s> cVar) {
        return this.webViewAdPlayer.sendVisibilityChange(z, cVar);
    }

    public Object sendVolumeChange(double d, c<? super s> cVar) {
        return this.webViewAdPlayer.sendVolumeChange(d, cVar);
    }

    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final g<DisplayMessage> getDisplayMessages() {
            return AndroidFullscreenWebViewAdPlayer.displayMessages;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$displayEventsRouter$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$displayEventsRouter$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {190, 191, PsExtractor.AUDIO_STREAM, 193, 194, 196}, m = "invokeSuspend")
    public static final class C00201 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ DisplayMessage $displayMessage;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00201(DisplayMessage displayMessage, c<? super C00201> cVar) {
            super(2, cVar);
            this.$displayMessage = displayMessage;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidFullscreenWebViewAdPlayer.this.new C00201(this.$displayMessage, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00201) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            switch (this.label) {
                case 0:
                    kotlin.c.b(obj);
                    SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFullscreenWebViewAdPlayer.this.sendDiagnosticEvent, "native_show_ad_viewer_fullscreen_activity_event", null, k0.f(ih.i.a("eventType", String.valueOf(wh.s.b(this.$displayMessage.getClass()).f()))), null, AndroidFullscreenWebViewAdPlayer.this.getAdObject(), null, 42, null);
                    DisplayMessage displayMessage = this.$displayMessage;
                    if (displayMessage instanceof DisplayMessage.DisplayReady) {
                        WebViewAdPlayer webViewAdPlayer = AndroidFullscreenWebViewAdPlayer.this.webViewAdPlayer;
                        Map<String, Object> showOptions = ((DisplayMessage.DisplayReady) this.$displayMessage).getShowOptions();
                        this.label = 1;
                        if (webViewAdPlayer.requestShow(showOptions, this) == objF) {
                            return objF;
                        }
                    } else if (displayMessage instanceof DisplayMessage.WebViewInstanceRequest) {
                        g<DisplayMessage> displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                        DisplayMessage.WebViewInstanceResponse webViewInstanceResponse = new DisplayMessage.WebViewInstanceResponse(this.$displayMessage.getOpportunityId(), AndroidFullscreenWebViewAdPlayer.this.m333getWebViewContainer().getWebView());
                        this.label = 2;
                        if (displayMessages.emit(webViewInstanceResponse, this) == objF) {
                            return objF;
                        }
                    } else if (displayMessage instanceof DisplayMessage.VisibilityChanged) {
                        WebViewAdPlayer webViewAdPlayer2 = AndroidFullscreenWebViewAdPlayer.this.webViewAdPlayer;
                        boolean zIsVisible = ((DisplayMessage.VisibilityChanged) this.$displayMessage).isVisible();
                        this.label = 3;
                        if (webViewAdPlayer2.sendVisibilityChange(zIsVisible, this) == objF) {
                            return objF;
                        }
                    } else if (displayMessage instanceof DisplayMessage.FocusChanged) {
                        WebViewAdPlayer webViewAdPlayer3 = AndroidFullscreenWebViewAdPlayer.this.webViewAdPlayer;
                        boolean zIsFocused = ((DisplayMessage.FocusChanged) this.$displayMessage).isFocused();
                        this.label = 4;
                        if (webViewAdPlayer3.sendFocusChange(zIsFocused, this) == objF) {
                            return objF;
                        }
                    } else if (displayMessage instanceof DisplayMessage.DisplayDestroyed) {
                        WebViewAdPlayer webViewAdPlayer4 = AndroidFullscreenWebViewAdPlayer.this.webViewAdPlayer;
                        this.label = 5;
                        if (webViewAdPlayer4.sendActivityDestroyed(this) == objF) {
                            return objF;
                        }
                    } else if (displayMessage instanceof DisplayMessage.DisplayError) {
                        AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = AndroidFullscreenWebViewAdPlayer.this;
                        this.label = 6;
                        if (androidFullscreenWebViewAdPlayer.destroy(this) == objF) {
                            return objF;
                        }
                    }
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    kotlin.c.b(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {}, m = "invokeSuspend")
    public static final class C00211 extends SuspendLambda implements p<ki.c<? super DisplayMessage>, c<? super s>, Object> {
        public final /* synthetic */ w<s> $listenerStarted;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00211(w<s> wVar, c<? super C00211> cVar) {
            super(2, cVar);
            this.$listenerStarted = wVar;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new C00211(this.$listenerStarted, cVar);
        }

        public final Object invoke(ki.c<? super DisplayMessage> cVar, c<? super s> cVar2) {
            return ((C00211) create(cVar, cVar2)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                w<s> wVar = this.$listenerStarted;
                s sVar = s.a;
                wVar.m(sVar);
                return sVar;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$6, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$6", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {93}, m = "invokeSuspend")
    public static final class AnonymousClass6 extends SuspendLambda implements p<ShowEvent, c<? super s>, Object> {
        public int label;

        public AnonymousClass6(c<? super AnonymousClass6> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidFullscreenWebViewAdPlayer.this.new AnonymousClass6(cVar);
        }

        public final Object invoke(ShowEvent showEvent, c<? super s> cVar) {
            return ((AnonymousClass6) create(showEvent, cVar)).invokeSuspend(s.a);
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
                AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = AndroidFullscreenWebViewAdPlayer.this;
                this.label = 1;
                if (androidFullscreenWebViewAdPlayer.destroy(this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$8, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFullscreenWebViewAdPlayer.kt */
    @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$8", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {113}, m = "invokeSuspend")
    public static final class AnonymousClass8 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ Activity $context;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ w<s> $listenerStarted;
        public int label;
        public final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(w<s> wVar, Activity activity, Intent intent, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, c<? super AnonymousClass8> cVar) {
            super(2, cVar);
            this.$listenerStarted = wVar;
            this.$context = activity;
            this.$intent = intent;
            this.this$0 = androidFullscreenWebViewAdPlayer;
        }

        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.unity3d.ads");
            p0.startActivity(p1);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass8(this.$listenerStarted, this.$context, this.$intent, this.this$0, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass8) create(i0Var, cVar)).invokeSuspend(s.a);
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
                w<s> wVar = this.$listenerStarted;
                this.label = 1;
                if (wVar.q(this) == objF) {
                    return objF;
                }
            }
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.$context, this.$intent);
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_show_ad_viewer_fullscreen_intent", null, null, null, this.this$0.getAdObject(), null, 46, null);
            return s.a;
        }
    }

    public AndroidFullscreenWebViewAdPlayer(WebViewAdPlayer webViewAdPlayer, String str, AndroidWebViewContainer androidWebViewContainer, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, OpenMeasurementRepository openMeasurementRepository, ScarManager scarManager, OfferwallManager offerwallManager, SendDiagnosticEvent sendDiagnosticEvent, AdRepository adRepository) {
        wh.p.g(webViewAdPlayer, "webViewAdPlayer");
        wh.p.g(str, "opportunityId");
        wh.p.g(androidWebViewContainer, "webViewContainer");
        wh.p.g(deviceInfoRepository, "deviceInfoRepository");
        wh.p.g(sessionRepository, "sessionRepository");
        wh.p.g(openMeasurementRepository, "openMeasurementRepository");
        wh.p.g(scarManager, "scarManager");
        wh.p.g(offerwallManager, "offerwallManager");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        wh.p.g(adRepository, "adRepository");
        this.webViewAdPlayer = webViewAdPlayer;
        this.opportunityId = str;
        this.webViewContainer = androidWebViewContainer;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.openMeasurementRepository = openMeasurementRepository;
        this.scarManager = scarManager;
        this.offerwallManager = offerwallManager;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.adRepository = adRepository;
        this.adObject$delegate = kotlin.b.b(new vh.a<AdObject>() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$adObject$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final AdObject m334invoke() {
                Object obj;
                AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = this.this$0;
                try {
                    Result.a aVar = Result.Companion;
                    AdRepository adRepository2 = androidFullscreenWebViewAdPlayer.adRepository;
                    UUID uuidFromString = UUID.fromString(androidFullscreenWebViewAdPlayer.opportunityId);
                    wh.p.f(uuidFromString, "fromString(opportunityId)");
                    obj = Result.constructor-impl(adRepository2.getAd(ProtobufExtensionsKt.toByteString(uuidFromString)));
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    obj = Result.constructor-impl(kotlin.c.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                return (AdObject) obj;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getAdObject() {
        return (AdObject) this.adObject$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleSessionChange(SessionChange sessionChange, c<? super s> cVar) {
        if (sessionChange instanceof SessionChange.UserConsentChange) {
            WebViewAdPlayer webViewAdPlayer = this.webViewAdPlayer;
            byte[] byteArray = ((SessionChange.UserConsentChange) sessionChange).getValue().toByteArray();
            wh.p.f(byteArray, "change.value.toByteArray()");
            Object objSendUserConsentChange = webViewAdPlayer.sendUserConsentChange(byteArray, cVar);
            return objSendUserConsentChange == nh.a.f() ? objSendUserConsentChange : s.a;
        }
        if (!(sessionChange instanceof SessionChange.PrivacyFsmChange)) {
            return s.a;
        }
        WebViewAdPlayer webViewAdPlayer2 = this.webViewAdPlayer;
        byte[] byteArray2 = ((SessionChange.PrivacyFsmChange) sessionChange).getValue().toByteArray();
        wh.p.f(byteArray2, "change.value.toByteArray()");
        Object objSendPrivacyFsmChange = webViewAdPlayer2.sendPrivacyFsmChange(byteArray2, cVar);
        return objSendPrivacyFsmChange == nh.a.f() ? objSendPrivacyFsmChange : s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleVolumeSettingsChange(VolumeSettingsChange volumeSettingsChange, c<? super s> cVar) {
        if (volumeSettingsChange instanceof VolumeSettingsChange.MuteChange) {
            Object objSendMuteChange = this.webViewAdPlayer.sendMuteChange(((VolumeSettingsChange.MuteChange) volumeSettingsChange).isMuted(), cVar);
            return objSendMuteChange == nh.a.f() ? objSendMuteChange : s.a;
        }
        if (!(volumeSettingsChange instanceof VolumeSettingsChange.VolumeChange)) {
            return s.a;
        }
        Object objSendVolumeChange = this.webViewAdPlayer.sendVolumeChange(((VolumeSettingsChange.VolumeChange) volumeSettingsChange).getVolume(), cVar);
        return objSendVolumeChange == nh.a.f() ? objSendVolumeChange : s.a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0093 */
    /* JADX WARN: Code duplicated, block: B:34:0x009f */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object destroy(c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer;
        AndroidWebViewContainer androidWebViewContainerM333getWebViewContainer;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                anonymousClass1.label = i - Cue.TYPE_UNSET;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                androidFullscreenWebViewAdPlayer = (AndroidFullscreenWebViewAdPlayer) anonymousClass1.L$0;
                kotlin.c.b(obj);
            } else if (i2 == 2) {
                androidFullscreenWebViewAdPlayer = (AndroidFullscreenWebViewAdPlayer) anonymousClass1.L$0;
                kotlin.c.b(obj);
                androidWebViewContainerM333getWebViewContainer = androidFullscreenWebViewAdPlayer.m333getWebViewContainer();
                anonymousClass1.L$0 = androidFullscreenWebViewAdPlayer;
                anonymousClass1.label = 3;
                if (androidWebViewContainerM333getWebViewContainer.destroy(anonymousClass1) == objF) {
                    return objF;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 4;
                if (AdPlayer.DefaultImpls.destroy(androidFullscreenWebViewAdPlayer, anonymousClass1) == objF) {
                    return objF;
                }
            } else if (i2 == 3) {
                androidFullscreenWebViewAdPlayer = (AndroidFullscreenWebViewAdPlayer) anonymousClass1.L$0;
                kotlin.c.b(obj);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 4;
                if (AdPlayer.DefaultImpls.destroy(androidFullscreenWebViewAdPlayer, anonymousClass1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
        kotlin.c.b(obj);
        g<DisplayMessage> gVar = displayMessages;
        DisplayMessage.DisplayFinishRequest displayFinishRequest = new DisplayMessage.DisplayFinishRequest(this.opportunityId);
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        if (gVar.emit(displayFinishRequest, anonymousClass1) == objF) {
            return objF;
        }
        androidFullscreenWebViewAdPlayer = this;
        if (androidFullscreenWebViewAdPlayer.openMeasurementRepository.hasSessionFinished(ByteStringsKt.toByteStringUtf8(androidFullscreenWebViewAdPlayer.opportunityId))) {
            anonymousClass1.L$0 = androidFullscreenWebViewAdPlayer;
            anonymousClass1.label = 2;
            if (o0.a(1000L, anonymousClass1) == objF) {
                return objF;
            }
        }
        androidWebViewContainerM333getWebViewContainer = androidFullscreenWebViewAdPlayer.m333getWebViewContainer();
        anonymousClass1.L$0 = androidFullscreenWebViewAdPlayer;
        anonymousClass1.label = 3;
        if (androidWebViewContainerM333getWebViewContainer.destroy(anonymousClass1) == objF) {
            return objF;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 4;
        if (AdPlayer.DefaultImpls.destroy(androidFullscreenWebViewAdPlayer, anonymousClass1) == objF) {
            return objF;
        }
        return s.a;
    }

    /* JADX INFO: renamed from: getWebViewContainer, reason: from bridge method before code generation */
    public AndroidWebViewContainer m333getWebViewContainer() {
        return this.webViewContainer;
    }

    public void show(ShowOptions showOptions) {
        wh.p.g(showOptions, "showOptions");
        if (!(showOptions instanceof AndroidShowOptions)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        AndroidShowOptions androidShowOptions = (AndroidShowOptions) showOptions;
        Activity activity = (Activity) androidShowOptions.getActivity().get();
        if (activity == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        boolean zIsScarAd = androidShowOptions.isScarAd();
        boolean zIsOfferwallAd = androidShowOptions.isOfferwallAd();
        w wVarB = y.b(null, 1, null);
        final ki.l lVarB = ki.d.B(displayMessages, new C00211(wVarB, null));
        ki.d.w(ki.d.z(new ki.b<DisplayMessage>() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;
                public final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {223}, m = "emit")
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
                        this.label |= Cue.TYPE_UNSET;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
                    this.$this_unsafeFlow = cVar;
                    this.this$0 = androidFullscreenWebViewAdPlayer;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                @Override // ki.c
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Cue.TYPE_UNSET) != 0) {
                            anonymousClass1.label = i - Cue.TYPE_UNSET;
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
                        if (wh.p.b(((DisplayMessage) obj).getOpportunityId(), this.this$0.opportunityId)) {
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

            @Override // ki.b
            public Object collect(ki.c<? super DisplayMessage> cVar, c cVar2) {
                Object objCollect = lVarB.collect(new AnonymousClass2(cVar, this), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        }, new AnonymousClass3(this)), getScope());
        ki.d.w(ki.d.z(this.deviceInfoRepository.getVolumeSettingsChange(), new AnonymousClass4(this)), getScope());
        final ki.b onShowEvent = this.webViewAdPlayer.getOnShowEvent();
        ki.d.w(ki.d.z(new ki.b<ShowEvent>() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {223}, m = "emit")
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
                        this.label |= Cue.TYPE_UNSET;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ki.c cVar) {
                    this.$this_unsafeFlow = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                @Override // ki.c
                public final Object emit(Object obj, c cVar) {
                    AnonymousClass1 anonymousClass1;
                    if (cVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) cVar;
                        int i = anonymousClass1.label;
                        if ((i & Cue.TYPE_UNSET) != 0) {
                            anonymousClass1.label = i - Cue.TYPE_UNSET;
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
                        ShowEvent showEvent = (ShowEvent) obj;
                        if ((showEvent instanceof ShowEvent.Completed) || (showEvent instanceof ShowEvent.Error)) {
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

            @Override // ki.b
            public Object collect(ki.c<? super ShowEvent> cVar, c cVar2) {
                Object objCollect = onShowEvent.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        }, new AnonymousClass6(null)), getScope());
        ki.d.w(ki.d.z(this.sessionRepository.getOnChange(), new AnonymousClass7(this)), getScope());
        if (zIsScarAd || zIsOfferwallAd) {
            if (!zIsScarAd) {
                hi.h.d(getScope(), null, null, new AnonymousClass10(showOptions, null), 3, null);
                return;
            }
            ScarManager scarManager = this.scarManager;
            String placementId = androidShowOptions.getPlacementId();
            if (placementId == null) {
                placementId = "";
            }
            String scarQueryId = androidShowOptions.getScarQueryId();
            hi.h.d(getScope(), null, null, new AnonymousClass9(ki.d.C(scarManager.show(placementId, scarQueryId != null ? scarQueryId : ""), getScope(), kotlinx.coroutines.flow.a.a.a(), 10), showOptions, null), 3, null);
            return;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_ad_viewer_fullscreen", null, null, null, getAdObject(), null, 46, null);
        Intent intent = new Intent(activity, (Class<?>) FullScreenWebViewDisplay.class);
        intent.putExtra("opportunityId", this.opportunityId);
        Map unityAdsShowOptions = androidShowOptions.getUnityAdsShowOptions();
        if (unityAdsShowOptions != null) {
            intent.putExtra("showOptions", new JSONObject(unityAdsShowOptions).toString());
        }
        intent.addFlags(268500992);
        intent.putExtra("orientation", activity.getRequestedOrientation());
        hi.h.d(getScope(), null, null, new AnonymousClass8(wVarB, activity, intent, this, null), 3, null);
    }

    private final m1 displayEventsRouter(DisplayMessage displayMessage) {
        return hi.h.d(getScope(), null, null, new C00201(displayMessage, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object show$displayEventsRouter(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, DisplayMessage displayMessage, c cVar) {
        androidFullscreenWebViewAdPlayer.displayEventsRouter(displayMessage);
        return s.a;
    }
}
