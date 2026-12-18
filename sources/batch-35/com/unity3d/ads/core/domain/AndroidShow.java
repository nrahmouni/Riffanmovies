package com.unity3d.ads.core.domain;

import android.app.Activity;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidShowOptions;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.extensions.JSONObjectExtensionsKt;
import ih.i;
import ih.s;
import java.lang.ref.WeakReference;
import java.util.Map;
import jh.k0;
import ki.b;
import ki.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import oh.d;
import org.json.JSONObject;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: AndroidShow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class AndroidShow implements Show {
    private final AdRepository adRepository;
    private final GameServerIdReader gameServerIdReader;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidShow.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1", f = "AndroidShow.kt", l = {62}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<c<? super ShowEvent>, mh.c<? super s>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ AdObject $adObject;
        public final /* synthetic */ UnityAdsShowOptions $showOptions;
        private /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ AndroidShow this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdObject adObject, AndroidShow androidShow, Activity activity, UnityAdsShowOptions unityAdsShowOptions, mh.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$adObject = adObject;
            this.this$0 = androidShow;
            this.$activity = activity;
            this.$showOptions = unityAdsShowOptions;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, this.$activity, this.$showOptions, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(c<? super ShowEvent> cVar, mh.c<? super s> cVar2) {
            return ((AnonymousClass1) create(cVar, cVar2)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidShow.kt */
        @d(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$2", f = "AndroidShow.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass2 extends SuspendLambda implements p<c<? super ShowEvent>, mh.c<? super s>, Object> {
            public final /* synthetic */ Activity $activity;
            public final /* synthetic */ AdObject $ad;
            public final /* synthetic */ AdObject $adObject;
            public final /* synthetic */ UnityAdsShowOptions $showOptions;
            public int label;
            public final /* synthetic */ AndroidShow this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AdObject adObject, AndroidShow androidShow, AdObject adObject2, Activity activity, UnityAdsShowOptions unityAdsShowOptions, mh.c<? super AnonymousClass2> cVar) {
                super(2, cVar);
                this.$ad = adObject;
                this.this$0 = androidShow;
                this.$adObject = adObject2;
                this.$activity = activity;
                this.$showOptions = unityAdsShowOptions;
            }

            public final mh.c<s> create(Object obj, mh.c<?> cVar) {
                return new AnonymousClass2(this.$ad, this.this$0, this.$adObject, this.$activity, this.$showOptions, cVar);
            }

            public final Object invoke(c<? super ShowEvent> cVar, mh.c<? super s> cVar2) {
                return ((AnonymousClass2) create(cVar, cVar2)).invokeSuspend(s.a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002e */
            public final Object invokeSuspend(Object obj) {
                JSONObject data;
                nh.a.f();
                if (this.label == 0) {
                    kotlin.c.b(obj);
                    AdObject adObject = this.$ad;
                    GameServerIdReader gameServerIdReader = this.this$0.gameServerIdReader;
                    Object obj2 = gameServerIdReader.getJsonStorage().get(gameServerIdReader.getKey());
                    Map builtInMap = null;
                    if (obj2 != null) {
                        wh.p.f(obj2, "get(key)");
                        if (!(obj2 instanceof String)) {
                            obj2 = null;
                        }
                        if (obj2 == null) {
                            obj2 = null;
                        }
                    } else {
                        obj2 = null;
                    }
                    Object obj3 = gameServerIdReader.getJsonStorage().get(gameServerIdReader.getKey());
                    if (obj3 != null) {
                        wh.p.f(obj3, "get(key)");
                        gameServerIdReader.getJsonStorage().delete(gameServerIdReader.getKey());
                    }
                    adObject.setPlayerServerId((String) obj2);
                    this.$adObject.getState().setValue(AdObjectState.SHOWING);
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_show_event_flow_started", null, null, null, this.$adObject, null, 46, null);
                    AdPlayer adPlayer = this.$ad.getAdPlayer();
                    WeakReference weakReference = new WeakReference(this.$activity);
                    UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                    if (unityAdsShowOptions != null && (data = unityAdsShowOptions.getData()) != null) {
                        builtInMap = JSONObjectExtensionsKt.toBuiltInMap(data);
                    }
                    adPlayer.show(new AndroidShowOptions(weakReference, builtInMap, this.$ad.getPlacementId(), this.$ad.isScarAd(), this.$ad.getScarQueryId(), this.$ad.getScarAdString(), this.$ad.getScarAdUnitId(), this.$ad.isOfferwallAd(), this.$ad.getOfferwallPlacementName()));
                    return s.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidShow.kt */
        @d(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$3", f = "AndroidShow.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass3 extends SuspendLambda implements q<c<? super ShowEvent>, Throwable, mh.c<? super s>, Object> {
            public final /* synthetic */ AdObject $adObject;
            public final /* synthetic */ ByteString $opportunityId;
            public int label;
            public final /* synthetic */ AndroidShow this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(AndroidShow androidShow, AdObject adObject, ByteString byteString, mh.c<? super AnonymousClass3> cVar) {
                super(3, cVar);
                this.this$0 = androidShow;
                this.$adObject = adObject;
                this.$opportunityId = byteString;
            }

            public final Object invoke(c<? super ShowEvent> cVar, Throwable th, mh.c<? super s> cVar2) {
                return new AnonymousClass3(this.this$0, this.$adObject, this.$opportunityId, cVar2).invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.label == 0) {
                    kotlin.c.b(obj);
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_show_event_flow_completed", null, null, null, this.$adObject, null, 46, null);
                    this.$adObject.getState().setValue(AdObjectState.COMPLETED);
                    this.this$0.adRepository.removeAd(this.$opportunityId);
                    return s.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidShow.kt */
        @d(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$4", f = "AndroidShow.kt", l = {59}, m = "invokeSuspend")
        public static final class AnonymousClass4 extends SuspendLambda implements q<c<? super ShowEvent>, ShowEvent, mh.c<? super Boolean>, Object> {
            private /* synthetic */ Object L$0;
            public /* synthetic */ Object L$1;
            public int label;

            public AnonymousClass4(mh.c<? super AnonymousClass4> cVar) {
                super(3, cVar);
            }

            public final Object invoke(c<? super ShowEvent> cVar, ShowEvent showEvent, mh.c<? super Boolean> cVar2) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(cVar2);
                anonymousClass4.L$0 = cVar;
                anonymousClass4.L$1 = showEvent;
                return anonymousClass4.invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) {
                ShowEvent showEvent;
                Object objF = nh.a.f();
                int i = this.label;
                boolean z = true;
                if (i != 0) {
                    if (i == 1) {
                        showEvent = (ShowEvent) this.L$0;
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    c cVar = (c) this.L$0;
                    ShowEvent showEvent2 = (ShowEvent) this.L$1;
                    this.L$0 = showEvent2;
                    this.label = 1;
                    if (cVar.emit(showEvent2, this) == objF) {
                        return objF;
                    }
                    showEvent = showEvent2;
                }
                if ((showEvent instanceof ShowEvent.Completed) || (showEvent instanceof ShowEvent.Error)) {
                    z = false;
                }
                return oh.a.a(z);
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i == 0) {
                kotlin.c.b(obj);
                final c cVar = (c) this.L$0;
                if (!(!this.$adObject.getOpportunityId().isEmpty())) {
                    throw new IllegalArgumentException("No opportunityId".toString());
                }
                ByteString opportunityId = this.$adObject.getOpportunityId();
                AdObject ad = this.this$0.adRepository.getAd(opportunityId);
                if (ad == null) {
                    throw new IllegalStateException("No ad associated with opportunityId");
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_show_started_ad_viewer", null, null, null, this.$adObject, null, 46, null);
                AdPlayer adPlayer = ad.getAdPlayer();
                if (adPlayer == null) {
                    throw new IllegalStateException("No adPlayer associated with ad");
                }
                b bVarG = ki.d.G(ki.d.y(ki.d.A(adPlayer.getOnShowEvent(), new AnonymousClass2(ad, this.this$0, this.$adObject, this.$activity, this.$showOptions, null)), new AnonymousClass3(this.this$0, this.$adObject, opportunityId, null)), new AnonymousClass4(null));
                final AndroidShow androidShow = this.this$0;
                final AdObject adObject = this.$adObject;
                c cVar2 = new c() { // from class: com.unity3d.ads.core.domain.AndroidShow.invoke.1.5
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, mh.c cVar3) {
                        return emit((ShowEvent) obj2, (mh.c<? super s>) cVar3);
                    }

                    public final Object emit(ShowEvent showEvent, mh.c<? super s> cVar3) {
                        SendDiagnosticEvent.DefaultImpls.invoke$default(androidShow.sendDiagnosticEvent, "native_show_event_flow_collected", null, k0.f(i.a("event", showEvent.getClass().getSimpleName())), null, adObject, null, 42, null);
                        Object objEmit = cVar.emit(showEvent, cVar3);
                        return objEmit == nh.a.f() ? objEmit : s.a;
                    }
                };
                this.label = 1;
                if (bVarG.collect(cVar2, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public AndroidShow(AdRepository adRepository, GameServerIdReader gameServerIdReader, SendDiagnosticEvent sendDiagnosticEvent) {
        wh.p.g(adRepository, "adRepository");
        wh.p.g(gameServerIdReader, "gameServerIdReader");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.adRepository = adRepository;
        this.gameServerIdReader = gameServerIdReader;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    public b<ShowEvent> invoke(Activity activity, AdObject adObject, UnityAdsShowOptions unityAdsShowOptions) {
        wh.p.g(activity, "activity");
        wh.p.g(adObject, "adObject");
        return ki.d.t(new AnonymousClass1(adObject, this, activity, unityAdsShowOptions, null));
    }

    public Object terminate(AdObject adObject, mh.c<? super s> cVar) {
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer != null) {
            Object objDestroy = adPlayer.destroy(cVar);
            if (objDestroy == nh.a.f()) {
                return objDestroy;
            }
            return s.a;
        }
        return s.a;
    }
}
