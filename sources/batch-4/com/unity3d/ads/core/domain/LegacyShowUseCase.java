package com.unity3d.ads.core.domain;

import android.app.Activity;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.EmbeddableAdPlayer;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.FlowExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.ShowStatusExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.vungle.ads.internal.protos.Sdk;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.OperativeEventErrorDataKt;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import gi.j;
import hi.i0;
import hi.j0;
import ih.s;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import jh.k0;
import ki.b;
import ki.h;
import ki.r;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import org.json.JSONObject;
import vh.q;
import vh.t;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: LegacyShowUseCase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LegacyShowUseCase {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_OBJECT_ID = "objectId";
    public static final String MESSAGE_AD_OBJECT_EXPIRED = "The ad has expired";
    public static final String MESSAGE_AD_PLAYER_UNAVAILABLE = "Ad player is unavailable.";
    public static final String MESSAGE_ALREADY_SHOWING = "Can't show a new ad unit when ad unit is already open";
    public static final String MESSAGE_NO_AD_OBJECT = "No ad object found for opportunity id: ";
    public static final String MESSAGE_OPPORTUNITY_ID = "No valid opportunity id provided";
    public static final String MESSAGE_OPT_TIMEOUT = "timeout";
    public static final String MESSAGE_PLACEMENT_NOT_LOADED = "Placement %s must be Loaded before calling Show";
    public static final String MESSAGE_TIMEOUT = "[UnityAds] Timeout while trying to show ";
    public static final String MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING = "[UnityAds] Object ID and Placement ID provided does not match previously loaded ad";
    private static volatile boolean isFullscreenAdShowing;
    private AdObject adObject;
    private final AdRepository adRepository;
    private final GetInitializationState getInitializationState;
    private final GetOperativeEventApi getOperativeEventApi;
    private final h<Boolean> hasStarted;
    private String placement;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final Show show;
    private final h<Boolean> timeoutCancellationRequested;
    private UnityAdsShowOptions unityAdsShowOptions;

    /* JADX INFO: compiled from: LegacyShowUseCase.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: LegacyShowUseCase.kt */
    @d(c = "com.unity3d.ads.core.domain.LegacyShowUseCase", f = "LegacyShowUseCase.kt", l = {90, 95, 105, 113, 121, 126, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 139, 144, 175}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacyShowUseCase.this.invoke(null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getTags(String str, Integer num, String str2) {
        Map<String, String> mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("operation", OperationType.SHOW.toString()), ih.i.a("reason", str)});
        if (num != null) {
            mapM.put("reason_code", String.valueOf(num.intValue()));
        }
        if (str2 != null) {
            mapM.put("reason_debug", str2);
        }
        return mapM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCompleted(gi.i iVar, final String str, final ShowStatus showStatus, final Listeners listeners, String str2, String str3) {
        DeviceLog.debug("Unity Ads Show Completed for placement " + str);
        Map mapC = k0.c();
        if (str2 != null) {
        }
        if (str3 != null) {
            mapC.put("reason_debug", str3);
        }
        Map mapB = k0.b(mapC);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_success_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(iVar)), mapB, null, this.adObject, null, 40, null);
        this.safeCallbackInvoke.invoke(new vh.a<s>() { // from class: com.unity3d.ads.core.domain.LegacyShowUseCase.showCompleted.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m16invoke();
                return s.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m16invoke() {
                Listeners listeners2 = listeners;
                String str4 = str;
                ShowStatus showStatus2 = showStatus;
                NativeConfigurationOuterClass.ShowCompletionState defaultShowCompletionState = this.sessionRepository.getNativeConfiguration().getDefaultShowCompletionState();
                p.f(defaultShowCompletionState, "sessionRepository.native…efaultShowCompletionState");
                listeners2.onComplete(str4, ShowStatusExtensionsKt.toUnityAdsShowCompletionState(showStatus2, defaultShowCompletionState));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02b3 */
    /* JADX WARN: Code duplicated, block: B:7:0x001b */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invoke(Activity activity, String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        JSONObject data;
        Object objOpt;
        int i;
        i0 scope;
        ByteString byteString;
        LegacyShowUseCase legacyShowUseCase;
        UUID uuid;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj2 = anonymousClass2.result;
        Object objF = nh.a.f();
        switch (anonymousClass2.label) {
            case 0:
                kotlin.c.b(obj2);
                long jB = j.a.b();
                this.placement = str;
                this.unityAdsShowOptions = unityAdsShowOptions;
                DeviceLog.debug("Unity Ads Show Start for placement " + str);
                showStart();
                t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> tVarShowError = showError(j.a.b(jB), str == null ? "" : str, listeners);
                if (str == null) {
                    UnityAds.UnityAdsShowError unityAdsShowError = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    anonymousClass2.label = 1;
                    if (tVarShowError.invoke("placement_null", unityAdsShowError, "[UnityAds] Placement ID cannot be null", null, null, anonymousClass2) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                if (GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null) != InitializationState.INITIALIZED) {
                    UnityAds.UnityAdsShowError unityAdsShowError2 = UnityAds.UnityAdsShowError.NOT_INITIALIZED;
                    anonymousClass2.label = 2;
                    if (tVarShowError.invoke("not_initialized", unityAdsShowError2, "[UnityAds] SDK not initialized", null, null, anonymousClass2) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                try {
                    Result.a aVar = Result.Companion;
                    obj = Result.constructor-impl(unityAdsShowOptions != null ? getOpportunityId(unityAdsShowOptions) : null);
                    break;
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    obj = Result.constructor-impl(kotlin.c.a(th));
                }
                if (Result.exceptionOrNull-impl(obj) != null) {
                    String string = (unityAdsShowOptions == null || (data = unityAdsShowOptions.getData()) == null || (objOpt = data.opt(KEY_OBJECT_ID)) == null) ? null : objOpt.toString();
                    UnityAds.UnityAdsShowError unityAdsShowError3 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    anonymousClass2.label = 3;
                    if (tVarShowError.invoke("no_opportunity_id", unityAdsShowError3, MESSAGE_OPPORTUNITY_ID, null, string, anonymousClass2) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                String string2 = (String) obj;
                if (string2 == null) {
                    ByteString byteStringPollOpportunityIdForPlacement = this.adRepository.pollOpportunityIdForPlacement(str);
                    string2 = (byteStringPollOpportunityIdForPlacement == null || (uuid = ProtobufExtensionsKt.toUUID(byteStringPollOpportunityIdForPlacement)) == null) ? null : uuid.toString();
                }
                if (string2 == null) {
                    UnityAds.UnityAdsShowError unityAdsShowError4 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    String str2 = String.format(MESSAGE_PLACEMENT_NOT_LOADED, Arrays.copyOf(new Object[]{str}, 1));
                    p.f(str2, "format(this, *args)");
                    anonymousClass2.label = 4;
                    if (tVarShowError.invoke("placement_not_loaded", unityAdsShowError4, str2, null, null, anonymousClass2) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                UUID uuidFromString = UUID.fromString(string2);
                p.f(uuidFromString, "fromString(opportunityId)");
                ByteString byteString2 = ProtobufExtensionsKt.toByteString(uuidFromString);
                AdObject ad = this.adRepository.getAd(byteString2);
                this.adObject = ad;
                if (ad == null) {
                    UnityAds.UnityAdsShowError unityAdsShowError5 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                    String str3 = MESSAGE_NO_AD_OBJECT + string2;
                    anonymousClass2.label = 5;
                    if (tVarShowError.invoke("ad_object_not_found", unityAdsShowError5, str3, null, null, anonymousClass2) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                if (ad.getState().getValue() == AdObjectState.EXPIRED) {
                    UnityAds.UnityAdsShowError unityAdsShowError6 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                    anonymousClass2.L$0 = this;
                    anonymousClass2.L$1 = byteString2;
                    anonymousClass2.label = 6;
                    if (tVarShowError.invoke("ad_object_expired", unityAdsShowError6, MESSAGE_AD_OBJECT_EXPIRED, null, null, anonymousClass2) == objF) {
                        return objF;
                    }
                    byteString = byteString2;
                    legacyShowUseCase = this;
                    legacyShowUseCase.adRepository.removeAd(byteString);
                    return s.a;
                }
                AdPlayer adPlayer = ad.getAdPlayer();
                if (((adPlayer == null || (scope = adPlayer.getScope()) == null || j0.g(scope)) ? false : true) == true) {
                    UnityAds.UnityAdsShowError unityAdsShowError7 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                    anonymousClass2.label = 7;
                    if (tVarShowError.invoke("ad_player_scope_not_active", unityAdsShowError7, MESSAGE_AD_PLAYER_UNAVAILABLE, null, null, anonymousClass2) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                boolean z = ad.getAdPlayer() instanceof EmbeddableAdPlayer;
                if (!z && isFullscreenAdShowing) {
                    UnityAds.UnityAdsShowError unityAdsShowError8 = UnityAds.UnityAdsShowError.ALREADY_SHOWING;
                    anonymousClass2.label = 8;
                    if (tVarShowError.invoke("already_showing", unityAdsShowError8, MESSAGE_ALREADY_SHOWING, null, null, anonymousClass2) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getOpportunityIdPlacementValidation() && !p.b(ad.getPlacementId(), str)) {
                    UnityAds.UnityAdsShowError unityAdsShowError9 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    anonymousClass2.label = 9;
                    if (tVarShowError.invoke("placement_validation", unityAdsShowError9, MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING, null, null, anonymousClass2) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                long showTimeoutMs = this.sessionRepository.getNativeConfiguration().getAdOperations().getShowTimeoutMs();
                if (!z) {
                    isFullscreenAdShowing = true;
                }
                b bVarF = ki.d.f(FlowExtensionsKt.timeoutAfter$default(this.show.invoke(activity, ad, unityAdsShowOptions), showTimeoutMs, false, new AnonymousClass2(z, ad, true, tVarShowError, str, null), 2, null), new AnonymousClass3(tVarShowError, z, null));
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(jB, str, listeners, ad, tVarShowError);
                anonymousClass2.I$0 = z ? 1 : 0;
                anonymousClass2.label = 10;
                if (bVarF.collect(anonymousClass4, anonymousClass2) == objF) {
                    return objF;
                }
                i = z ? 1 : 0;
                if (i == 0) {
                    isFullscreenAdShowing = false;
                }
                return s.a;
            case 1:
                kotlin.c.b(obj2);
                return s.a;
            case 2:
                kotlin.c.b(obj2);
                return s.a;
            case 3:
                kotlin.c.b(obj2);
                return s.a;
            case 4:
                kotlin.c.b(obj2);
                return s.a;
            case 5:
                kotlin.c.b(obj2);
                return s.a;
            case 6:
                byteString = (ByteString) anonymousClass2.L$1;
                legacyShowUseCase = (LegacyShowUseCase) anonymousClass2.L$0;
                kotlin.c.b(obj2);
                legacyShowUseCase.adRepository.removeAd(byteString);
                return s.a;
            case 7:
                kotlin.c.b(obj2);
                return s.a;
            case 8:
                kotlin.c.b(obj2);
                return s.a;
            case 9:
                kotlin.c.b(obj2);
                return s.a;
            case 10:
                i = anonymousClass2.I$0;
                kotlin.c.b(obj2);
                if (i == 0) {
                    isFullscreenAdShowing = false;
                }
                return s.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: LegacyShowUseCase.kt */
    @d(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2", f = "LegacyShowUseCase.kt", l = {158, 164, 165}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements vh.p<vh.a<? extends s>, c<? super s>, Object> {
        public final /* synthetic */ AdObject $adObject;
        public final /* synthetic */ boolean $isBanner;
        public final /* synthetic */ String $placement;
        public final /* synthetic */ t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> $reportShowError;
        public final /* synthetic */ boolean $useTimeout;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(boolean z, AdObject adObject, boolean z2, t<? super String, ? super UnityAds.UnityAdsShowError, ? super String, ? super Integer, ? super String, ? super c<? super s>, ? extends Object> tVar, String str, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$isBanner = z;
            this.$adObject = adObject;
            this.$useTimeout = z2;
            this.$reportShowError = tVar;
            this.$placement = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass2 anonymousClass2 = LegacyShowUseCase.this.new AnonymousClass2(this.$isBanner, this.$adObject, this.$useTimeout, this.$reportShowError, this.$placement, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(vh.a<s> aVar, c<? super s> cVar) {
            return ((AnonymousClass2) create(aVar, cVar)).invokeSuspend(s.a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00b3 */
        /* JADX WARN: Code duplicated, block: B:30:0x00b4 */
        public final Object invokeSuspend(Object obj) {
            vh.a aVar;
            t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> tVar;
            UnityAds.UnityAdsShowError unityAdsShowError;
            String str;
            vh.a aVar2;
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            aVar2 = (vh.a) this.L$0;
                            kotlin.c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        aVar = (vh.a) this.L$0;
                        kotlin.c.b(obj);
                        tVar = this.$reportShowError;
                        unityAdsShowError = UnityAds.UnityAdsShowError.TIMEOUT;
                        str = LegacyShowUseCase.MESSAGE_TIMEOUT + this.$placement;
                        this.L$0 = aVar;
                        this.label = 3;
                        if (tVar.invoke(LegacyShowUseCase.MESSAGE_OPT_TIMEOUT, unityAdsShowError, str, null, null, this) == objF) {
                            return objF;
                        }
                        aVar2 = aVar;
                    }
                } else {
                    aVar = (vh.a) this.L$0;
                    kotlin.c.b(obj);
                }
                aVar2.invoke();
                return s.a;
            }
            kotlin.c.b(obj);
            aVar = (vh.a) this.L$0;
            if (!((Boolean) LegacyShowUseCase.this.hasStarted.getValue()).booleanValue() && !((Boolean) LegacyShowUseCase.this.timeoutCancellationRequested.getValue()).booleanValue() && !this.$isBanner) {
                LegacyShowUseCase legacyShowUseCase = LegacyShowUseCase.this;
                OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType = OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT;
                AdObject adObject = this.$adObject;
                this.L$0 = aVar;
                this.label = 1;
                if (legacyShowUseCase.sendOperativeError(operativeEventErrorType, LegacyShowUseCase.MESSAGE_OPT_TIMEOUT, adObject, this) == objF) {
                    return objF;
                }
            } else {
                return s.a;
            }
            if (this.$useTimeout) {
                Show show = LegacyShowUseCase.this.show;
                AdObject adObject2 = this.$adObject;
                this.L$0 = aVar;
                this.label = 2;
                if (show.terminate(adObject2, this) == objF) {
                    return objF;
                }
                tVar = this.$reportShowError;
                unityAdsShowError = UnityAds.UnityAdsShowError.TIMEOUT;
                str = LegacyShowUseCase.MESSAGE_TIMEOUT + this.$placement;
                this.L$0 = aVar;
                this.label = 3;
                if (tVar.invoke(LegacyShowUseCase.MESSAGE_OPT_TIMEOUT, unityAdsShowError, str, null, null, this) == objF) {
                    return objF;
                }
                aVar2 = aVar;
                aVar2.invoke();
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: LegacyShowUseCase.kt */
    @d(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$3", f = "LegacyShowUseCase.kt", l = {170}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements q<ki.c<? super ShowEvent>, Throwable, c<? super s>, Object> {
        public final /* synthetic */ boolean $isBanner;
        public final /* synthetic */ t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> $reportShowError;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(t<? super String, ? super UnityAds.UnityAdsShowError, ? super String, ? super Integer, ? super String, ? super c<? super s>, ? extends Object> tVar, boolean z, c<? super AnonymousClass3> cVar) {
            super(3, cVar);
            this.$reportShowError = tVar;
            this.$isBanner = z;
        }

        public final Object invoke(ki.c<? super ShowEvent> cVar, Throwable th, c<? super s> cVar2) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$reportShowError, this.$isBanner, cVar2);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(s.a);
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
                Throwable th = (Throwable) this.L$0;
                t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> tVar = this.$reportShowError;
                UnityAds.UnityAdsShowError unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                String shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null);
                this.label = 1;
                if (tVar.invoke("uncaught_exception", unityAdsShowError, "Internal error", null, shortenedStackTrace$default, this) == objF) {
                    return objF;
                }
            }
            if (!this.$isBanner) {
                LegacyShowUseCase.isFullscreenAdShowing = false;
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LegacyShowUseCase.kt */
    @d(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1", f = "LegacyShowUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class C00441 extends SuspendLambda implements t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> {
        public final /* synthetic */ Listeners $listeners;
        public final /* synthetic */ String $placement;
        public final /* synthetic */ gi.i $startTime;
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public /* synthetic */ Object L$2;
        public /* synthetic */ Object L$3;
        public /* synthetic */ Object L$4;
        public int label;
        public final /* synthetic */ LegacyShowUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00441(String str, LegacyShowUseCase legacyShowUseCase, gi.i iVar, Listeners listeners, c<? super C00441> cVar) {
            super(6, cVar);
            this.$placement = str;
            this.this$0 = legacyShowUseCase;
            this.$startTime = iVar;
            this.$listeners = listeners;
        }

        public final Object invoke(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2, Integer num, String str3, c<? super s> cVar) {
            C00441 c00441 = new C00441(this.$placement, this.this$0, this.$startTime, this.$listeners, cVar);
            c00441.L$0 = str;
            c00441.L$1 = unityAdsShowError;
            c00441.L$2 = str2;
            c00441.L$3 = num;
            c00441.L$4 = str3;
            return c00441.invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                String str = (String) this.L$0;
                final UnityAds.UnityAdsShowError unityAdsShowError = (UnityAds.UnityAdsShowError) this.L$1;
                final String str2 = (String) this.L$2;
                Integer num = (Integer) this.L$3;
                String str3 = (String) this.L$4;
                DeviceLog.debug("Unity Ads Show Failed for placement " + this.$placement);
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_show_failure_time", oh.a.b(TimeExtensionsKt.elapsedMillis(this.$startTime)), this.this$0.getTags(str, num, str3), null, this.this$0.adObject, null, 40, null);
                SafeCallbackInvoke safeCallbackInvoke = this.this$0.safeCallbackInvoke;
                final Listeners listeners = this.$listeners;
                final String str4 = this.$placement;
                safeCallbackInvoke.invoke(new vh.a<s>() { // from class: com.unity3d.ads.core.domain.LegacyShowUseCase.showError.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m17invoke();
                        return s.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m17invoke() {
                        listeners.onError(str4, unityAdsShowError, str2);
                    }
                });
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public LegacyShowUseCase(Show show, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, GetInitializationState getInitializationState, SessionRepository sessionRepository, SafeCallbackInvoke safeCallbackInvoke) {
        p.g(show, "show");
        p.g(adRepository, "adRepository");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        p.g(getOperativeEventApi, "getOperativeEventApi");
        p.g(getInitializationState, "getInitializationState");
        p.g(sessionRepository, "sessionRepository");
        p.g(safeCallbackInvoke, "safeCallbackInvoke");
        this.show = show;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getInitializationState = getInitializationState;
        this.sessionRepository = sessionRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        Boolean bool = Boolean.FALSE;
        this.hasStarted = r.a(bool);
        this.timeoutCancellationRequested = r.a(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bannerLeftApplication(gi.i iVar, String str, Listeners listeners) {
        DeviceLog.debug("Unity Ads Show Left Application for placement " + str);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_left_app", Double.valueOf(TimeExtensionsKt.elapsedMillis(iVar)), null, null, this.adObject, null, 44, null);
        listeners.onLeftApplication(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelTimeout(gi.i iVar) {
        this.timeoutCancellationRequested.setValue(Boolean.TRUE);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_cancel_timeout", Double.valueOf(TimeExtensionsKt.elapsedMillis(iVar)), null, null, this.adObject, null, 44, null);
    }

    private final AdObject getTmpAdObject() {
        Object obj;
        ByteString byteString;
        ByteString byteStringUtf8;
        try {
            Result.a aVar = Result.Companion;
            UnityAdsShowOptions unityAdsShowOptions = this.unityAdsShowOptions;
            obj = Result.constructor-impl(unityAdsShowOptions != null ? getOpportunityId(unityAdsShowOptions) : null);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        String str = (String) (Result.isFailure-impl(obj) ? null : obj);
        if (str == null) {
            byteString = ByteString.EMPTY;
        } else {
            UUID uuidFromString = UUID.fromString(str);
            p.f(uuidFromString, "fromString(opportunityId)");
            byteString = ProtobufExtensionsKt.toByteString(uuidFromString);
        }
        AdRepository adRepository = this.adRepository;
        p.f(byteString, "opportunityIdByteString");
        AdObject ad = adRepository.getAd(byteString);
        if (ad != null) {
            return ad;
        }
        if (str == null || (byteStringUtf8 = ByteStringsKt.toByteStringUtf8(str)) == null) {
            byteStringUtf8 = ByteString.EMPTY;
        }
        ByteString byteString2 = byteStringUtf8;
        p.f(byteString2, "opportunityId?.toByteStr…tf8() ?: ByteString.EMPTY");
        String str2 = this.placement;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        ByteString byteString3 = ByteString.EMPTY;
        p.f(byteString3, "EMPTY");
        return new AdObject(byteString2, str3, byteString3, false, null, null, null, false, null, null, null, new UnityAdsLoadOptions(), false, DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_UNSPECIFIED, null, null, 50680, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendOperativeError(OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType, String str, AdObject adObject, c<? super s> cVar) {
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setErrorType(operativeEventErrorType);
        dsl_create.setMessage(str);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_SHOW_ERROR;
        ByteString byteString = operativeEventErrorData_build.toByteString();
        p.f(byteString, "errorData.toByteString()");
        Object objInvoke = getOperativeEventApi.invoke(operativeEventType, adObject, byteString, cVar);
        return objInvoke == nh.a.f() ? objInvoke : s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showClicked(gi.i iVar, final String str, final Listeners listeners) {
        DeviceLog.debug("Unity Ads Show Clicked for placement " + str);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_clicked", Double.valueOf(TimeExtensionsKt.elapsedMillis(iVar)), null, null, this.adObject, null, 44, null);
        this.safeCallbackInvoke.invoke(new vh.a<s>() { // from class: com.unity3d.ads.core.domain.LegacyShowUseCase.showClicked.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m15invoke();
                return s.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m15invoke() {
                listeners.onClick(str);
            }
        });
    }

    private final t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> showError(gi.i iVar, String str, Listeners listeners) {
        return new C00441(str, this, iVar, listeners, null);
    }

    private final void showStart() {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_started", null, null, null, getTmpAdObject(), null, 46, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStarted(gi.i iVar, final String str, final Listeners listeners) {
        DeviceLog.debug("Unity Ads Show WV Start for placement " + str);
        this.hasStarted.setValue(Boolean.TRUE);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_wv_started", Double.valueOf(TimeExtensionsKt.elapsedMillis(iVar)), null, null, this.adObject, null, 44, null);
        this.safeCallbackInvoke.invoke(new vh.a<s>() { // from class: com.unity3d.ads.core.domain.LegacyShowUseCase.showStarted.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m18invoke();
                return s.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18invoke() {
                listeners.onStart(str);
            }
        });
    }

    private final String getOpportunityId(UnityAdsShowOptions unityAdsShowOptions) throws IllegalArgumentException {
        Object objOpt;
        String string;
        JSONObject data = unityAdsShowOptions.getData();
        if (data != null && (objOpt = data.opt(KEY_OBJECT_ID)) != null && (string = objOpt.toString()) != null) {
            return UUID.fromString(string).toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$4, reason: invalid class name */
    /* JADX INFO: compiled from: LegacyShowUseCase.kt */
    public static final class AnonymousClass4<T> implements ki.c {
        public final /* synthetic */ AdObject $adObject;
        public final /* synthetic */ Listeners $listeners;
        public final /* synthetic */ String $placement;
        public final /* synthetic */ t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> $reportShowError;
        public final /* synthetic */ long $startTime;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(long j, String str, Listeners listeners, AdObject adObject, t<? super String, ? super UnityAds.UnityAdsShowError, ? super String, ? super Integer, ? super String, ? super c<? super s>, ? extends Object> tVar) {
            this.$startTime = j;
            this.$placement = str;
            this.$listeners = listeners;
            this.$adObject = adObject;
            this.$reportShowError = tVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0019 */
        public final Object emit(ShowEvent showEvent, c<? super s> cVar) {
            LegacyShowUseCase$invoke$4$emit$1 legacyShowUseCase$invoke$4$emit$1;
            AnonymousClass4<T> anonymousClass4;
            ShowEvent showEvent2 = showEvent;
            if (cVar instanceof LegacyShowUseCase$invoke$4$emit$1) {
                legacyShowUseCase$invoke$4$emit$1 = (LegacyShowUseCase$invoke$4$emit$1) cVar;
                int i = legacyShowUseCase$invoke$4$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    legacyShowUseCase$invoke$4$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    legacyShowUseCase$invoke$4$emit$1 = new LegacyShowUseCase$invoke$4$emit$1(this, cVar);
                }
            } else {
                legacyShowUseCase$invoke$4$emit$1 = new LegacyShowUseCase$invoke$4$emit$1(this, cVar);
            }
            LegacyShowUseCase$invoke$4$emit$1 legacyShowUseCase$invoke$4$emit$2 = legacyShowUseCase$invoke$4$emit$1;
            Object obj = legacyShowUseCase$invoke$4$emit$2.result;
            Object objF = nh.a.f();
            int i2 = legacyShowUseCase$invoke$4$emit$2.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    showEvent2 = (ShowEvent) legacyShowUseCase$invoke$4$emit$2.L$1;
                    anonymousClass4 = (AnonymousClass4) legacyShowUseCase$invoke$4$emit$2.L$0;
                    kotlin.c.b(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.c.b(obj);
                }
                return s.a;
            }
            kotlin.c.b(obj);
            if (showEvent2 instanceof ShowEvent.Started) {
                LegacyShowUseCase.this.showStarted(j.a.b(this.$startTime), this.$placement, this.$listeners);
            } else if (showEvent2 instanceof ShowEvent.Clicked) {
                LegacyShowUseCase.this.showClicked(j.a.b(this.$startTime), this.$placement, this.$listeners);
            } else if (showEvent2 instanceof ShowEvent.Completed) {
                ShowEvent.Completed completed = (ShowEvent.Completed) showEvent2;
                LegacyShowUseCase.this.showCompleted(j.a.b(this.$startTime), this.$placement, completed.getStatus(), this.$listeners, completed.getReason(), completed.getReasonDebug());
            } else if (showEvent2 instanceof ShowEvent.Error) {
                if (((Boolean) LegacyShowUseCase.this.hasStarted.getValue()).booleanValue()) {
                    ShowEvent.Error error = (ShowEvent.Error) showEvent2;
                    LegacyShowUseCase.this.showCompleted(j.a.b(this.$startTime), this.$placement, ShowStatus.ERROR, this.$listeners, error.getReason(), error.getMessage());
                } else {
                    LegacyShowUseCase legacyShowUseCase = LegacyShowUseCase.this;
                    OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType = OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED;
                    String message = ((ShowEvent.Error) showEvent2).getMessage();
                    AdObject adObject = this.$adObject;
                    legacyShowUseCase$invoke$4$emit$2.L$0 = this;
                    legacyShowUseCase$invoke$4$emit$2.L$1 = showEvent2;
                    legacyShowUseCase$invoke$4$emit$2.label = 1;
                    if (legacyShowUseCase.sendOperativeError(operativeEventErrorType, message, adObject, legacyShowUseCase$invoke$4$emit$2) == objF) {
                        return objF;
                    }
                    anonymousClass4 = this;
                }
            } else if (showEvent2 instanceof ShowEvent.CancelTimeout) {
                LegacyShowUseCase.this.cancelTimeout(j.a.b(this.$startTime));
            } else if (showEvent2 instanceof ShowEvent.LeftApplication) {
                LegacyShowUseCase.this.bannerLeftApplication(j.a.b(this.$startTime), this.$placement, this.$listeners);
            }
            return s.a;
            t<String, UnityAds.UnityAdsShowError, String, Integer, String, c<? super s>, Object> tVar = anonymousClass4.$reportShowError;
            ShowEvent.Error error2 = (ShowEvent.Error) showEvent2;
            String reason = error2.getReason();
            UnityAds.UnityAdsShowError unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
            String message2 = error2.getMessage();
            Integer numC = oh.a.c(error2.getErrorCode());
            String message3 = error2.getMessage();
            legacyShowUseCase$invoke$4$emit$2.L$0 = null;
            legacyShowUseCase$invoke$4$emit$2.L$1 = null;
            legacyShowUseCase$invoke$4$emit$2.label = 2;
            if (tVar.invoke(reason, unityAdsShowError, message2, numC, message3, legacyShowUseCase$invoke$4$emit$2) == objF) {
                return objF;
            }
            return s.a;
        }

        public /* bridge */ /* synthetic */ Object emit(Object obj, c cVar) {
            return emit((ShowEvent) obj, (c<? super s>) cVar);
        }
    }
}
