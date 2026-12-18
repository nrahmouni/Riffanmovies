package com.unity3d.ads.core.data.manager;

import android.content.Context;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.f;
import com.unity3d.ads.core.data.model.exception.LoadException;
import com.unity3d.ads.core.domain.scar.CommonScarEventReceiver;
import com.unity3d.ads.core.domain.scar.GmaEventData;
import com.unity3d.ads.core.domain.scar.ScarTimeHackFixer;
import com.unity3d.ads.core.extensions.AdFormatExtensions;
import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import com.unity3d.services.ads.gmascar.GMAScarAdapterBridge;
import com.unity3d.services.ads.gmascar.handlers.BiddingSignalsHandler;
import com.unity3d.services.ads.gmascar.listeners.IBiddingSignalsListener;
import com.unity3d.services.ads.gmascar.models.BiddingSignals;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import com.vungle.ads.internal.protos.Sdk;
import fi.y;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import hi.i0;
import hi.n;
import hi.o;
import ih.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh.t;
import ki.l;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.TimeoutKt;
import mh.c;
import oh.d;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: AndroidScarManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AndroidScarManager implements ScarManager {
    private final GMAScarAdapterBridge gmaBridge;
    private final CommonScarEventReceiver scarEventReceiver;
    private final ScarTimeHackFixer scarTimeHackFixer;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$getVersion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScarManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$getVersion$2", f = "AndroidScarManager.kt", l = {42}, m = "invokeSuspend")
    public static final class C00322 extends SuspendLambda implements p<i0, c<? super String>, Object> {
        public int label;

        public C00322(c<? super C00322> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidScarManager.this.new C00322(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super String> cVar) {
            return ((C00322) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$getVersion$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScarManager.kt */
        @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$getVersion$2$1", f = "AndroidScarManager.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements p<ki.c<? super String>, c<? super s>, Object> {
            public int label;
            public final /* synthetic */ AndroidScarManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidScarManager androidScarManager, c<? super AnonymousClass1> cVar) {
                super(2, cVar);
                this.this$0 = androidScarManager;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                return new AnonymousClass1(this.this$0, cVar);
            }

            public final Object invoke(ki.c<? super String> cVar, c<? super s> cVar2) {
                return ((AnonymousClass1) create(cVar, cVar2)).invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.label == 0) {
                    kotlin.c.b(obj);
                    this.this$0.gmaBridge.getVersion();
                    return s.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
                l lVarB = ki.d.B(AndroidScarManager.this.scarEventReceiver.getVersionFlow(), new AnonymousClass1(AndroidScarManager.this, null));
                this.label = 1;
                obj = ki.d.r(lVarB, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$loadAd$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScarManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager", f = "AndroidScarManager.kt", l = {89}, m = f.H)
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScarManager.this.loadAd(null, null, null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$getSignals$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScarManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$getSignals$2", f = "AndroidScarManager.kt", l = {Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super BiddingSignals>, Object> {
        public final /* synthetic */ List<InitializationResponseOuterClass.AdFormat> $adFormat;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ AndroidScarManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(List<? extends InitializationResponseOuterClass.AdFormat> list, AndroidScarManager androidScarManager, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$adFormat = list;
            this.this$0 = androidScarManager;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass2(this.$adFormat, this.this$0, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super BiddingSignals> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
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
                List<InitializationResponseOuterClass.AdFormat> list = this.$adFormat;
                AndroidScarManager androidScarManager = this.this$0;
                this.L$0 = list;
                this.L$1 = androidScarManager;
                this.label = 1;
                final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(this), 1);
                oVar.E();
                if (list != null) {
                    arrayList = new ArrayList(t.r(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(AdFormatExtensions.toUnityAdFormat((InitializationResponseOuterClass.AdFormat) it.next()));
                    }
                } else {
                    arrayList = null;
                }
                androidScarManager.gmaBridge.getSCARBiddingSignals(arrayList, new BiddingSignalsHandler(true, new IBiddingSignalsListener() { // from class: com.unity3d.ads.core.data.manager.AndroidScarManager$getSignals$2$1$1
                    public void onSignalsFailure(String str) {
                        n<BiddingSignals> nVar = oVar;
                        Result.a aVar = Result.Companion;
                        nVar.resumeWith(Result.constructor-impl(kotlin.c.a(new Exception(str))));
                    }

                    public void onSignalsReady(BiddingSignals biddingSignals) {
                        oVar.resumeWith(Result.constructor-impl(biddingSignals));
                    }
                }));
                obj = oVar.y();
                if (obj == nh.a.f()) {
                    oh.f.c(this);
                }
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$loadAd$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScarManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$loadAd$2", f = "AndroidScarManager.kt", l = {}, m = "invokeSuspend")
    public static final class C00332 extends SuspendLambda implements p<ki.c<? super GmaEventData>, c<? super s>, Object> {
        public final /* synthetic */ String $adString;
        public final /* synthetic */ String $adUnitId;
        public final /* synthetic */ boolean $canSkip;
        public final /* synthetic */ String $placementId;
        public final /* synthetic */ String $queryId;
        public final /* synthetic */ int $videoLength;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00332(boolean z, String str, String str2, String str3, String str4, int i, c<? super C00332> cVar) {
            super(2, cVar);
            this.$canSkip = z;
            this.$placementId = str;
            this.$queryId = str2;
            this.$adString = str3;
            this.$adUnitId = str4;
            this.$videoLength = i;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidScarManager.this.new C00332(this.$canSkip, this.$placementId, this.$queryId, this.$adString, this.$adUnitId, this.$videoLength, cVar);
        }

        public final Object invoke(ki.c<? super GmaEventData> cVar, c<? super s> cVar2) {
            return ((C00332) create(cVar, cVar2)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                AndroidScarManager.this.gmaBridge.load(this.$canSkip, this.$placementId, this.$queryId, this.$adString, this.$adUnitId, AndroidScarManager.this.scarTimeHackFixer.invoke(this.$videoLength));
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$loadAd$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScarManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$loadAd$3", f = "AndroidScarManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements p<GmaEventData, c<? super Boolean>, Object> {
        public final /* synthetic */ String $placementId;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, c<? super AnonymousClass3> cVar) {
            super(2, cVar);
            this.$placementId = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$placementId, cVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(GmaEventData gmaEventData, c<? super Boolean> cVar) {
            return ((AnonymousClass3) create(gmaEventData, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                GmaEventData gmaEventData = (GmaEventData) this.L$0;
                boolean z = false;
                if ((jh.s.k(new GMAEvent[]{GMAEvent.AD_LOADED, GMAEvent.LOAD_ERROR}).contains(gmaEventData.getGmaEvent()) && wh.p.b(gmaEventData.getPlacementId(), this.$placementId)) || jh.s.k(new GMAEvent[]{GMAEvent.METHOD_ERROR, GMAEvent.SCAR_NOT_PRESENT, GMAEvent.INTERNAL_LOAD_ERROR}).contains(gmaEventData.getGmaEvent())) {
                    z = true;
                }
                return oh.a.a(z);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$loadBannerAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScarManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$loadBannerAd$1", f = "AndroidScarManager.kt", l = {}, m = "invokeSuspend")
    public static final class C00341 extends SuspendLambda implements p<ki.c<? super GmaEventData>, c<? super s>, Object> {
        public final /* synthetic */ UnityBannerSize $bannerSize;
        public final /* synthetic */ BannerView $bannerView;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ String $opportunityId;
        public final /* synthetic */ yb.c $scarAdMetadata;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00341(Context context, BannerView bannerView, String str, yb.c cVar, UnityBannerSize unityBannerSize, c<? super C00341> cVar2) {
            super(2, cVar2);
            this.$context = context;
            this.$bannerView = bannerView;
            this.$opportunityId = str;
            this.$scarAdMetadata = cVar;
            this.$bannerSize = unityBannerSize;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidScarManager.this.new C00341(this.$context, this.$bannerView, this.$opportunityId, this.$scarAdMetadata, this.$bannerSize, cVar);
        }

        public final Object invoke(ki.c<? super GmaEventData> cVar, c<? super s> cVar2) {
            return ((C00341) create(cVar, cVar2)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                AndroidScarManager.this.gmaBridge.loadBanner(this.$context, this.$bannerView, this.$opportunityId, this.$scarAdMetadata, this.$bannerSize);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScarManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$show$1", f = "AndroidScarManager.kt", l = {}, m = "invokeSuspend")
    public static final class C00351 extends SuspendLambda implements p<ki.c<? super GmaEventData>, c<? super s>, Object> {
        public final /* synthetic */ String $placementId;
        public final /* synthetic */ String $queryId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00351(String str, String str2, c<? super C00351> cVar) {
            super(2, cVar);
            this.$placementId = str;
            this.$queryId = str2;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidScarManager.this.new C00351(this.$placementId, this.$queryId, cVar);
        }

        public final Object invoke(ki.c<? super GmaEventData> cVar, c<? super s> cVar2) {
            return ((C00351) create(cVar, cVar2)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                AndroidScarManager.this.gmaBridge.show(this.$placementId, this.$queryId);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$show$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScarManager.kt */
    @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$show$2", f = "AndroidScarManager.kt", l = {123}, m = "invokeSuspend")
    public static final class C00362 extends SuspendLambda implements q<ki.c<? super GmaEventData>, GmaEventData, c<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        public C00362(c<? super C00362> cVar) {
            super(3, cVar);
        }

        public final Object invoke(ki.c<? super GmaEventData> cVar, GmaEventData gmaEventData, c<? super Boolean> cVar2) {
            C00362 c00362 = new C00362(cVar2);
            c00362.L$0 = cVar;
            c00362.L$1 = gmaEventData;
            return c00362.invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            GmaEventData gmaEventData;
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    gmaEventData = (GmaEventData) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                ki.c cVar = (ki.c) this.L$0;
                GmaEventData gmaEventData2 = (GmaEventData) this.L$1;
                this.L$0 = gmaEventData2;
                this.label = 1;
                if (cVar.emit(gmaEventData2, this) == objF) {
                    return objF;
                }
                gmaEventData = gmaEventData2;
            }
            return oh.a.a(!jh.n.v(new GMAEvent[]{GMAEvent.AD_CLOSED, GMAEvent.NO_AD_ERROR, GMAEvent.INTERSTITIAL_SHOW_ERROR, GMAEvent.REWARDED_SHOW_ERROR}, gmaEventData.getGmaEvent()));
        }
    }

    public AndroidScarManager(CommonScarEventReceiver commonScarEventReceiver, GMAScarAdapterBridge gMAScarAdapterBridge, ScarTimeHackFixer scarTimeHackFixer) {
        wh.p.g(commonScarEventReceiver, "scarEventReceiver");
        wh.p.g(gMAScarAdapterBridge, "gmaBridge");
        wh.p.g(scarTimeHackFixer, "scarTimeHackFixer");
        this.scarEventReceiver = commonScarEventReceiver;
        this.gmaBridge = gMAScarAdapterBridge;
        this.scarTimeHackFixer = scarTimeHackFixer;
    }

    public Object getSignals(List<? extends InitializationResponseOuterClass.AdFormat> list, c<? super BiddingSignals> cVar) {
        return TimeoutKt.d(50000L, new AnonymousClass2(list, this, null), cVar);
    }

    public Object getVersion(c<? super String> cVar) {
        return TimeoutKt.d(5000L, new C00322(null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public Object loadAd(String str, String str2, String str3, String str4, String str5, int i, c<? super s> cVar) throws LoadException {
        AnonymousClass1 anonymousClass1;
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
        Object objS = anonymousClass2.result;
        Object objF = nh.a.f();
        int i3 = anonymousClass2.label;
        if (i3 == 0) {
            kotlin.c.b(objS);
            l lVarB = ki.d.B(this.scarEventReceiver.getGmaEventFlow(), new C00332(y.B(str, UnityAdFormat.INTERSTITIAL.toString(), true), str2, str5, str3, str4, i, null));
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(str2, null);
            anonymousClass2.label = 1;
            objS = ki.d.s(lVarB, anonymousClass3, anonymousClass2);
            if (objS == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(objS);
        }
        GmaEventData gmaEventData = (GmaEventData) (((GmaEventData) objS).getGmaEvent() != GMAEvent.AD_LOADED ? objS : null);
        if (gmaEventData == null) {
            return s.a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Error loading SCAR ad: ");
        Object errorMessage = gmaEventData.getErrorMessage();
        if (errorMessage == null) {
            errorMessage = gmaEventData.getGmaEvent();
        }
        sb.append(errorMessage);
        throw new LoadException(0, sb.toString());
    }

    public ki.b<GmaEventData> loadBannerAd(Context context, BannerView bannerView, yb.c cVar, UnityBannerSize unityBannerSize, final String str) {
        wh.p.g(context, "context");
        wh.p.g(bannerView, "bannerView");
        wh.p.g(cVar, "scarAdMetadata");
        wh.p.g(unityBannerSize, "bannerSize");
        wh.p.g(str, "opportunityId");
        final ki.b bVarA = ki.d.A(this.scarEventReceiver.getGmaEventFlow(), new C00341(context, bannerView, str, cVar, unityBannerSize, null));
        return new ki.b<GmaEventData>() { // from class: com.unity3d.ads.core.data.manager.AndroidScarManager$loadBannerAd$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$loadBannerAd$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ String $opportunityId$inlined;
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidScarManager$loadBannerAd$$inlined$filter$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.core.data.manager.AndroidScarManager$loadBannerAd$$inlined$filter$1$2", f = "AndroidScarManager.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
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

                public AnonymousClass2(ki.c cVar, String str) {
                    this.$this_unsafeFlow = cVar;
                    this.$opportunityId$inlined = str;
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
                        GmaEventData gmaEventData = (GmaEventData) obj;
                        if (gmaEventData.getGmaEvent() == GMAEvent.BANNER && wh.p.b(gmaEventData.getOpportunityId(), this.$opportunityId$inlined)) {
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

            public Object collect(ki.c cVar2, c cVar3) {
                Object objCollect = bVarA.collect(new AnonymousClass2(cVar2, str), cVar3);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
    }

    public ki.b<GmaEventData> show(String str, String str2) {
        wh.p.g(str, "placementId");
        wh.p.g(str2, "queryId");
        return ki.d.G(ki.d.B(this.scarEventReceiver.getGmaEventFlow(), new C00351(str, str2, null)), new C00362(null));
    }
}
