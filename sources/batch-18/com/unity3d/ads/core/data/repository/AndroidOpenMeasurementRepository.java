package com.unity3d.ads.core.data.repository;

import android.content.Context;
import android.webkit.WebView;
import com.google.protobuf.ByteString;
import com.iab.omid.library.unity3d.adsession.AdEvents;
import com.iab.omid.library.unity3d.adsession.AdSession;
import com.iab.omid.library.unity3d.adsession.AdSessionConfiguration;
import com.iab.omid.library.unity3d.adsession.AdSessionContext;
import com.iab.omid.library.unity3d.adsession.CreativeType;
import com.iab.omid.library.unity3d.adsession.ImpressionType;
import com.iab.omid.library.unity3d.adsession.Owner;
import com.iab.omid.library.unity3d.adsession.Partner;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.model.OMData;
import com.unity3d.ads.core.data.model.OMResult;
import com.unity3d.ads.core.data.model.OmidOptions;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import hi.i0;
import ih.i;
import ih.s;
import java.util.Map;
import java.util.Set;
import jh.p0;
import jh.q0;
import ki.h;
import ki.r;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidOpenMeasurementRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AndroidOpenMeasurementRepository implements OpenMeasurementRepository {
    private final h<Boolean> _isOMActive;
    private final h<Map<String, AdSession>> activeSessions;
    private final h<Set<String>> finishedSessions;
    private final CoroutineDispatcher mainDispatcher;
    private final OmidManager omidManager;
    private final Partner partner;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$activateOM$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidOpenMeasurementRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$activateOM$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super OMResult>, Object> {
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$context = context;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidOpenMeasurementRepository.this.new AnonymousClass2(this.$context, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super OMResult> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object failure;
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                if (AndroidOpenMeasurementRepository.this.isOMActive()) {
                    return new OMResult.Failure("om_already_active", null, 2, null);
                }
                try {
                    AndroidOpenMeasurementRepository.this.omidManager.activate(this.$context);
                    AndroidOpenMeasurementRepository androidOpenMeasurementRepository = AndroidOpenMeasurementRepository.this;
                    androidOpenMeasurementRepository.setOMActive(androidOpenMeasurementRepository.omidManager.isActive());
                    if (AndroidOpenMeasurementRepository.this.isOMActive()) {
                        failure = OMResult.Success.INSTANCE;
                    } else {
                        failure = new OMResult.Failure("om_activate_failure_time", null, 2, null);
                    }
                    return failure;
                } catch (Throwable th) {
                    return new OMResult.Failure("uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null));
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$finishSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidOpenMeasurementRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$finishSession$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C00212 extends SuspendLambda implements p<i0, c<? super OMResult>, Object> {
        public final /* synthetic */ ByteString $opportunityId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00212(ByteString byteString, c<? super C00212> cVar) {
            super(2, cVar);
            this.$opportunityId = byteString;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidOpenMeasurementRepository.this.new C00212(this.$opportunityId, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super OMResult> cVar) {
            return ((C00212) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                if (AndroidOpenMeasurementRepository.this.isOMActive()) {
                    AdSession session = AndroidOpenMeasurementRepository.this.getSession(this.$opportunityId);
                    if (session == null) {
                        return new OMResult.Failure("om_session_not_found", null, 2, null);
                    }
                    session.finish();
                    AndroidOpenMeasurementRepository.this.sessionFinished(this.$opportunityId);
                    return OMResult.Success.INSTANCE;
                }
                return new OMResult.Failure("om_not_active", null, 2, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$impressionOccurred$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidOpenMeasurementRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$impressionOccurred$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C00222 extends SuspendLambda implements p<i0, c<? super OMResult>, Object> {
        public final /* synthetic */ ByteString $opportunityId;
        public final /* synthetic */ boolean $signalLoaded;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00222(ByteString byteString, boolean z, c<? super C00222> cVar) {
            super(2, cVar);
            this.$opportunityId = byteString;
            this.$signalLoaded = z;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidOpenMeasurementRepository.this.new C00222(this.$opportunityId, this.$signalLoaded, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super OMResult> cVar) {
            return ((C00222) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                AdSession session = AndroidOpenMeasurementRepository.this.getSession(this.$opportunityId);
                if (session == null) {
                    return new OMResult.Failure("om_session_not_found", null, 2, null);
                }
                AdEvents adEventsCreateAdEvents = AndroidOpenMeasurementRepository.this.omidManager.createAdEvents(session);
                if (this.$signalLoaded) {
                    adEventsCreateAdEvents.loaded();
                }
                adEventsCreateAdEvents.impressionOccurred();
                return OMResult.Success.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidOpenMeasurementRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C00232 extends SuspendLambda implements p<i0, c<? super OMResult>, Object> {
        public final /* synthetic */ ByteString $opportunityId;
        public final /* synthetic */ OmidOptions $options;
        public final /* synthetic */ WebView $webView;
        public int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2$WhenMappings */
        /* JADX INFO: compiled from: AndroidOpenMeasurementRepository.kt */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CreativeType.values().length];
                try {
                    iArr[CreativeType.HTML_DISPLAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CreativeType.VIDEO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00232(ByteString byteString, OmidOptions omidOptions, WebView webView, c<? super C00232> cVar) {
            super(2, cVar);
            this.$opportunityId = byteString;
            this.$options = omidOptions;
            this.$webView = webView;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidOpenMeasurementRepository.this.new C00232(this.$opportunityId, this.$options, this.$webView, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super OMResult> cVar) {
            return ((C00232) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            AdSessionContext adSessionContextCreateHtmlAdSessionContext;
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                try {
                    if (!AndroidOpenMeasurementRepository.this.isOMActive()) {
                        return new OMResult.Failure("om_not_active", null, 2, null);
                    }
                    if (((Map) AndroidOpenMeasurementRepository.this.activeSessions.getValue()).containsKey(this.$opportunityId.toStringUtf8())) {
                        return new OMResult.Failure("om_session_already_exists", null, 2, null);
                    }
                    CreativeType creativeType = this.$options.getCreativeType();
                    if (creativeType != null) {
                        OmidManager omidManager = AndroidOpenMeasurementRepository.this.omidManager;
                        ImpressionType impressionType = this.$options.getImpressionType();
                        if (impressionType == null) {
                            impressionType = ImpressionType.DEFINED_BY_JAVASCRIPT;
                        }
                        ImpressionType impressionType2 = impressionType;
                        Owner impressionOwner = this.$options.getImpressionOwner();
                        if (impressionOwner == null) {
                            impressionOwner = Owner.JAVASCRIPT;
                        }
                        Owner owner = impressionOwner;
                        Owner videoEventsOwner = this.$options.getVideoEventsOwner();
                        if (videoEventsOwner == null) {
                            videoEventsOwner = Owner.JAVASCRIPT;
                        }
                        AdSessionConfiguration adSessionConfigurationCreateAdSessionConfiguration = omidManager.createAdSessionConfiguration(creativeType, impressionType2, owner, videoEventsOwner, this.$options.getIsolateVerificationScripts());
                        int i = WhenMappings.$EnumSwitchMapping$0[creativeType.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                return new OMResult.Failure("om_creative_type_invalid", null, 2, null);
                            }
                            adSessionContextCreateHtmlAdSessionContext = AndroidOpenMeasurementRepository.this.omidManager.createJavaScriptAdSessionContext(AndroidOpenMeasurementRepository.this.partner, this.$webView, null, this.$options.getCustomReferenceData());
                        } else {
                            adSessionContextCreateHtmlAdSessionContext = AndroidOpenMeasurementRepository.this.omidManager.createHtmlAdSessionContext(AndroidOpenMeasurementRepository.this.partner, this.$webView, null, this.$options.getCustomReferenceData());
                        }
                        AdSession adSessionCreateAdSession = AndroidOpenMeasurementRepository.this.omidManager.createAdSession(adSessionConfigurationCreateAdSessionConfiguration, adSessionContextCreateHtmlAdSessionContext);
                        adSessionCreateAdSession.registerAdView(this.$webView);
                        adSessionCreateAdSession.start();
                        AndroidOpenMeasurementRepository.this.addSession(this.$opportunityId, adSessionCreateAdSession);
                        return OMResult.Success.INSTANCE;
                    }
                    return new OMResult.Failure("om_creative_type_null", null, 2, null);
                } catch (Throwable th) {
                    return new OMResult.Failure("uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null));
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public AndroidOpenMeasurementRepository(CoroutineDispatcher coroutineDispatcher, OmidManager omidManager) {
        wh.p.g(coroutineDispatcher, "mainDispatcher");
        wh.p.g(omidManager, "omidManager");
        this.mainDispatcher = coroutineDispatcher;
        this.omidManager = omidManager;
        this.partner = Partner.createPartner("Unity3d", "4.15.1");
        this.activeSessions = r.a(kotlin.collections.a.h());
        this.finishedSessions = r.a(p0.b());
        this._isOMActive = r.a(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSession(ByteString byteString, AdSession adSession) {
        Object value;
        h<Map<String, AdSession>> hVar = this.activeSessions;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, kotlin.collections.a.p((Map) value, i.a(byteString.toStringUtf8(), adSession))));
    }

    private final OMData buildOmData() {
        return new OMData(this.omidManager.getVersion(), "Unity3d", "1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdSession getSession(ByteString byteString) {
        return (AdSession) ((Map) this.activeSessions.getValue()).get(byteString.toStringUtf8());
    }

    private final void removeSession(ByteString byteString) {
        Object value;
        String stringUtf8;
        h<Map<String, AdSession>> hVar = this.activeSessions;
        do {
            value = hVar.getValue();
            stringUtf8 = byteString.toStringUtf8();
            wh.p.f(stringUtf8, "opportunityId.toStringUtf8()");
        } while (!hVar.a(value, kotlin.collections.a.l((Map) value, stringUtf8)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionFinished(ByteString byteString) {
        Object value;
        String stringUtf8;
        h<Set<String>> hVar = this.finishedSessions;
        do {
            value = hVar.getValue();
            stringUtf8 = byteString.toStringUtf8();
            wh.p.f(stringUtf8, "opportunityId.toStringUtf8()");
        } while (!hVar.a(value, q0.i((Set) value, stringUtf8)));
        removeSession(byteString);
    }

    public Object activateOM(Context context, c<? super OMResult> cVar) {
        return hi.h.g(this.mainDispatcher, new AnonymousClass2(context, null), cVar);
    }

    public Object finishSession(ByteString byteString, c<? super OMResult> cVar) {
        return hi.h.g(this.mainDispatcher, new C00212(byteString, null), cVar);
    }

    public boolean hasSessionFinished(ByteString byteString) {
        wh.p.g(byteString, "opportunityId");
        return ((Set) this.finishedSessions.getValue()).contains(byteString.toStringUtf8());
    }

    public Object impressionOccurred(ByteString byteString, boolean z, c<? super OMResult> cVar) {
        return hi.h.g(this.mainDispatcher, new C00222(byteString, z, null), cVar);
    }

    public boolean isOMActive() {
        return ((Boolean) this._isOMActive.getValue()).booleanValue();
    }

    public void setOMActive(boolean z) {
        Object value;
        h<Boolean> hVar = this._isOMActive;
        do {
            value = hVar.getValue();
            ((Boolean) value).booleanValue();
        } while (!hVar.a(value, Boolean.valueOf(z)));
    }

    public Object startSession(ByteString byteString, WebView webView, OmidOptions omidOptions, c<? super OMResult> cVar) {
        return hi.h.g(this.mainDispatcher, new C00232(byteString, omidOptions, webView, null), cVar);
    }

    public OMData getOmData() {
        return buildOmData();
    }
}
