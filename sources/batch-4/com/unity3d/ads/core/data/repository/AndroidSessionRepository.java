package com.unity3d.ads.core.data.repository;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.SessionChange;
import com.unity3d.ads.core.data.model.TokenCounters;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.protos.Sdk;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.SessionCountersKt;
import gatewayprotocol.v1.SessionCountersOuterClass;
import hi.i0;
import hi.j0;
import ih.i;
import ih.s;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import jh.k0;
import ki.b;
import ki.g;
import ki.h;
import ki.l;
import ki.m;
import ki.r;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidSessionRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AndroidSessionRepository implements SessionRepository {
    private final h<ByteString> _currentState;
    private h<String> _gameId;
    private final h<String> _gatewayUrl;
    private final h<Integer> _headerBiddingTokenCounter;
    private final h<InitializationState> _initializationState;
    private final h<Boolean> _isFirstInitAttempt;
    private final h<Boolean> _isTestModeEnabled;
    private g<SessionChange> _onChange;
    private final h<NativeConfigurationOuterClass.NativeConfiguration> _sdkConfiguration;
    private final h<SessionCountersOuterClass.SessionCounters> _sessionCounters;
    private final h<ByteString> _sessionId;
    private final h<ByteString> _sessionToken;
    private final h<Boolean> _shouldInitialize;
    private final h<TokenCounters> _tokenCounters;
    private final ByteStringDataSource fsmDataSource;
    private final ByteStringDataSource gatewayCacheDataSource;
    private final h<Boolean> isInit;
    private final ByteStringDataSource nativeConfigDataSource;
    private final l<SessionChange> onChange;
    private final b<NativeConfigurationOuterClass.NativeConfiguration> persistedNativeConfiguration;
    private final ByteStringDataSource privacyDataSource;
    private final List<InitializationResponseOuterClass.AdFormat> scarEligibleFormats;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$getGatewayCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSessionRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository", f = "AndroidSessionRepository.kt", l = {Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE}, m = "getGatewayCache")
    public static final class C00371 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C00371(c<? super C00371> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSessionRepository.this.getGatewayCache(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSessionRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository", f = "AndroidSessionRepository.kt", l = {211}, m = "getPrivacy")
    public static final class C00381 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C00381(c<? super C00381> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSessionRepository.this.getPrivacy(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacyFsm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSessionRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository", f = "AndroidSessionRepository.kt", l = {Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE}, m = "getPrivacyFsm")
    public static final class C00391 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C00391(c<? super C00391> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSessionRepository.this.getPrivacyFsm(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSessionRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository", f = "AndroidSessionRepository.kt", l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE}, m = "setPrivacy")
    public static final class C00401 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C00401(c<? super C00401> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSessionRepository.this.setPrivacy(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacyFsm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSessionRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository", f = "AndroidSessionRepository.kt", l = {Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE}, m = "setPrivacyFsm")
    public static final class C00411 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C00411(c<? super C00411> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSessionRepository.this.setPrivacyFsm(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSessionRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$1", f = "AndroidSessionRepository.kt", l = {42}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ SendDiagnosticEvent $sendDiagnosticEvent;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SendDiagnosticEvent sendDiagnosticEvent, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$sendDiagnosticEvent = sendDiagnosticEvent;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidSessionRepository.this.new AnonymousClass1(this.$sendDiagnosticEvent, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    ByteStringDataSource byteStringDataSource = AndroidSessionRepository.this.nativeConfigDataSource;
                    this.label = 1;
                    obj = byteStringDataSource.get(this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                ByteString data = ((ByteStringStoreOuterClass.ByteStringStore) obj).getData();
                if (!data.isEmpty()) {
                    h hVar = AndroidSessionRepository.this._sdkConfiguration;
                    NativeConfigurationOuterClass.NativeConfiguration from = NativeConfigurationOuterClass.NativeConfiguration.parseFrom(data);
                    wh.p.f(from, "parseFrom(data)");
                    hVar.setValue(from);
                }
            } catch (Exception e) {
                SendDiagnosticEvent sendDiagnosticEvent = this.$sendDiagnosticEvent;
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_initialize_missed_native_parsing", null, k0.f(i.a("debugReason", message)), null, null, null, 58, null);
            }
            AndroidSessionRepository.this.isInit.setValue(oh.a.a(true));
            return s.a;
        }
    }

    public AndroidSessionRepository(ByteStringDataSource byteStringDataSource, ByteStringDataSource byteStringDataSource2, ByteStringDataSource byteStringDataSource3, ByteStringDataSource byteStringDataSource4, NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration, CoroutineDispatcher coroutineDispatcher, SendDiagnosticEvent sendDiagnosticEvent) {
        wh.p.g(byteStringDataSource, "gatewayCacheDataSource");
        wh.p.g(byteStringDataSource2, "privacyDataSource");
        wh.p.g(byteStringDataSource3, "fsmDataSource");
        wh.p.g(byteStringDataSource4, "nativeConfigDataSource");
        wh.p.g(nativeConfiguration, "defaultNativeConfiguration");
        wh.p.g(coroutineDispatcher, "dispatcher");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.gatewayCacheDataSource = byteStringDataSource;
        this.privacyDataSource = byteStringDataSource2;
        this.fsmDataSource = byteStringDataSource3;
        this.nativeConfigDataSource = byteStringDataSource4;
        h<NativeConfigurationOuterClass.NativeConfiguration> hVarA = r.a(nativeConfiguration);
        this._sdkConfiguration = hVarA;
        h<Boolean> hVarA2 = r.a(Boolean.FALSE);
        this.isInit = hVarA2;
        hi.h.d(j0.a(coroutineDispatcher), null, null, new AnonymousClass1(sendDiagnosticEvent, null), 3, null);
        final b bVarU = ki.d.u(hVarA, hVarA2, new AndroidSessionRepository$persistedNativeConfiguration$1(null));
        final b<Pair<? extends NativeConfigurationOuterClass.NativeConfiguration, ? extends Boolean>> bVar = new b<Pair<? extends NativeConfigurationOuterClass.NativeConfiguration, ? extends Boolean>>() { // from class: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2", f = "AndroidSessionRepository.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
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
                    Object objF = a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj2);
                        ki.c cVar2 = this.$this_unsafeFlow;
                        if (((Boolean) ((Pair) obj).getSecond()).booleanValue()) {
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
                Object objCollect = bVarU.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == a.f() ? objCollect : s.a;
            }
        };
        this.persistedNativeConfiguration = new b<NativeConfigurationOuterClass.NativeConfiguration>() { // from class: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1

            /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements ki.c {
                public final /* synthetic */ ki.c $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2", f = "AndroidSessionRepository.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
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
                    Object objF = a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj2);
                        ki.c cVar2 = this.$this_unsafeFlow;
                        Object first = ((Pair) obj).getFirst();
                        anonymousClass1.label = 1;
                        if (cVar2.emit(first, anonymousClass1) == objF) {
                            return objF;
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
                Object objCollect = bVar.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == a.f() ? objCollect : s.a;
            }
        };
        this.scarEligibleFormats = new ArrayList();
        g<SessionChange> gVarB = m.b(0, 0, null, 7, null);
        this._onChange = gVarB;
        this.onChange = ki.d.a(gVarB);
        String gameId = ClientProperties.getGameId();
        this._gameId = r.a(gameId != null ? gameId : null);
        UUID uuidRandomUUID = UUID.randomUUID();
        wh.p.f(uuidRandomUUID, "randomUUID()");
        this._sessionId = r.a(ProtobufExtensionsKt.toByteString(uuidRandomUUID));
        this._isTestModeEnabled = r.a(Boolean.valueOf(SdkProperties.isTestMode()));
        GeneratedMessageLite generatedMessageLiteBuild = SessionCountersOuterClass.SessionCounters.newBuilder().build();
        wh.p.f(generatedMessageLiteBuild, "newBuilder().build()");
        this._sessionCounters = r.a(generatedMessageLiteBuild);
        this._tokenCounters = r.a(new TokenCounters(0, 0, 0));
        ByteString byteString = ByteString.EMPTY;
        wh.p.f(byteString, "EMPTY");
        this._sessionToken = r.a(byteString);
        wh.p.f(byteString, "EMPTY");
        this._currentState = r.a(byteString);
        this._gatewayUrl = r.a("https://gateway.unityads.unity3d.com/v1");
        this._initializationState = r.a(InitializationState.NOT_INITIALIZED);
        this._headerBiddingTokenCounter = r.a(0);
        Boolean bool = Boolean.TRUE;
        this._shouldInitialize = r.a(bool);
        this._isFirstInitAttempt = r.a(bool);
    }

    public void addTimeToGlobalAdsFocusTime(int i) {
        Object value;
        SessionCountersKt.Dsl dsl_create;
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = ((SessionCountersOuterClass.SessionCounters) value).toBuilder();
            wh.p.f(builder, "this.toBuilder()");
            dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
            dsl_create.setGlobalAdsFocusTime(dsl_create.getGlobalAdsFocusTime() + i);
        } while (!hVar.a(value, dsl_create._build()));
    }

    public String getGameId() {
        Object value;
        String gameId;
        h<String> hVar = this._gameId;
        do {
            value = hVar.getValue();
            gameId = ClientProperties.getGameId();
            if (gameId == null) {
                gameId = null;
            }
        } while (!hVar.a(value, gameId));
        return gameId;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object getGatewayCache(c<? super ByteString> cVar) {
        C00371 c00371;
        if (cVar instanceof C00371) {
            c00371 = (C00371) cVar;
            int i = c00371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00371.label = i - Integer.MIN_VALUE;
            } else {
                c00371 = new C00371(cVar);
            }
        } else {
            c00371 = new C00371(cVar);
        }
        Object obj = c00371.result;
        Object objF = a.f();
        int i2 = c00371.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            ByteStringDataSource byteStringDataSource = this.gatewayCacheDataSource;
            c00371.label = 1;
            obj = byteStringDataSource.get(c00371);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
        }
        ByteString data = ((ByteStringStoreOuterClass.ByteStringStore) obj).getData();
        wh.p.f(data, "gatewayCacheDataSource.get().data");
        return data;
    }

    public ByteString getGatewayState() {
        return (ByteString) this._currentState.getValue();
    }

    public String getGatewayUrl() {
        return (String) this._gatewayUrl.getValue();
    }

    public int getHeaderBiddingTokenCounter() {
        Object value;
        Number number;
        h<Integer> hVar = this._headerBiddingTokenCounter;
        do {
            value = hVar.getValue();
            number = (Number) value;
        } while (!hVar.a(value, Integer.valueOf(number.intValue() + 1)));
        return number.intValue();
    }

    public InitializationState getInitializationState() {
        return (InitializationState) this._initializationState.getValue();
    }

    public NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration() {
        return !((Boolean) this.isInit.getValue()).booleanValue() ? (NativeConfigurationOuterClass.NativeConfiguration) hi.h.f(null, new AndroidSessionRepository$nativeConfiguration$1(this, null), 1, null) : (NativeConfigurationOuterClass.NativeConfiguration) this._sdkConfiguration.getValue();
    }

    public b<InitializationState> getObserveInitializationState() {
        return this._initializationState;
    }

    public l<SessionChange> getOnChange() {
        return this.onChange;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object getPrivacy(c<? super ByteString> cVar) {
        C00381 c00381;
        if (cVar instanceof C00381) {
            c00381 = (C00381) cVar;
            int i = c00381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00381.label = i - Integer.MIN_VALUE;
            } else {
                c00381 = new C00381(cVar);
            }
        } else {
            c00381 = new C00381(cVar);
        }
        Object obj = c00381.result;
        Object objF = a.f();
        int i2 = c00381.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            ByteStringDataSource byteStringDataSource = this.privacyDataSource;
            c00381.label = 1;
            obj = byteStringDataSource.get(c00381);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
        }
        ByteString data = ((ByteStringStoreOuterClass.ByteStringStore) obj).getData();
        wh.p.f(data, "privacyDataSource.get().data");
        return data;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object getPrivacyFsm(c<? super ByteString> cVar) {
        C00391 c00391;
        if (cVar instanceof C00391) {
            c00391 = (C00391) cVar;
            int i = c00391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00391.label = i - Integer.MIN_VALUE;
            } else {
                c00391 = new C00391(cVar);
            }
        } else {
            c00391 = new C00391(cVar);
        }
        Object obj = c00391.result;
        Object objF = a.f();
        int i2 = c00391.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            ByteStringDataSource byteStringDataSource = this.fsmDataSource;
            c00391.label = 1;
            obj = byteStringDataSource.get(c00391);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
        }
        ByteString data = ((ByteStringStoreOuterClass.ByteStringStore) obj).getData();
        wh.p.f(data, "fsmDataSource.get().data");
        return data;
    }

    public List<InitializationResponseOuterClass.AdFormat> getScarEligibleFormats() {
        return this.scarEligibleFormats;
    }

    public SessionCountersOuterClass.SessionCounters getSessionCounters() {
        return (SessionCountersOuterClass.SessionCounters) this._sessionCounters.getValue();
    }

    public ByteString getSessionId() {
        return (ByteString) this._sessionId.getValue();
    }

    public ByteString getSessionToken() {
        return (ByteString) this._sessionToken.getValue();
    }

    public boolean getShouldInitialize() {
        return ((Boolean) this._shouldInitialize.getValue()).booleanValue();
    }

    public TokenCounters getTokenCounters() {
        return (TokenCounters) this._tokenCounters.getValue();
    }

    public void incrementBannerImpressionCount() {
        Object value;
        SessionCountersKt.Dsl dsl_create;
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = ((SessionCountersOuterClass.SessionCounters) value).toBuilder();
            wh.p.f(builder, "this.toBuilder()");
            dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
            dsl_create.setBannerImpressions(dsl_create.getBannerImpressions() + 1);
        } while (!hVar.a(value, dsl_create._build()));
    }

    public void incrementBannerLoadRequestAdmCount() {
        Object value;
        SessionCountersKt.Dsl dsl_create;
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = ((SessionCountersOuterClass.SessionCounters) value).toBuilder();
            wh.p.f(builder, "this.toBuilder()");
            dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
            dsl_create.setBannerRequestsAdm(dsl_create.getBannerRequestsAdm() + 1);
        } while (!hVar.a(value, dsl_create._build()));
    }

    public void incrementBannerLoadRequestCount() {
        Object value;
        SessionCountersKt.Dsl dsl_create;
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = ((SessionCountersOuterClass.SessionCounters) value).toBuilder();
            wh.p.f(builder, "this.toBuilder()");
            dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
            dsl_create.setBannerLoadRequests(dsl_create.getBannerLoadRequests() + 1);
        } while (!hVar.a(value, dsl_create._build()));
    }

    public void incrementFocusChangeCount() {
        Object value;
        SessionCountersKt.Dsl dsl_create;
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = ((SessionCountersOuterClass.SessionCounters) value).toBuilder();
            wh.p.f(builder, "this.toBuilder()");
            dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
            dsl_create.setFocusChangeCount(dsl_create.getFocusChangeCount() + 1);
        } while (!hVar.a(value, dsl_create._build()));
    }

    public void incrementGlobalAdsFocusChangeCount() {
        Object value;
        SessionCountersKt.Dsl dsl_create;
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = ((SessionCountersOuterClass.SessionCounters) value).toBuilder();
            wh.p.f(builder, "this.toBuilder()");
            dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
            dsl_create.setGlobalAdsFocusChangeCount(dsl_create.getGlobalAdsFocusChangeCount() + 1);
        } while (!hVar.a(value, dsl_create._build()));
    }

    public void incrementLoadRequestAdmCount() {
        Object value;
        SessionCountersKt.Dsl dsl_create;
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = ((SessionCountersOuterClass.SessionCounters) value).toBuilder();
            wh.p.f(builder, "this.toBuilder()");
            dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
            dsl_create.setLoadRequestsAdm(dsl_create.getLoadRequestsAdm() + 1);
        } while (!hVar.a(value, dsl_create._build()));
    }

    public void incrementLoadRequestCount() {
        Object value;
        SessionCountersKt.Dsl dsl_create;
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = ((SessionCountersOuterClass.SessionCounters) value).toBuilder();
            wh.p.f(builder, "this.toBuilder()");
            dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
            dsl_create.setLoadRequests(dsl_create.getLoadRequests() + 1);
        } while (!hVar.a(value, dsl_create._build()));
    }

    public void incrementTokenSequenceNumber() {
        Object value;
        TokenCounters tokenCounters;
        h<TokenCounters> hVar = this._tokenCounters;
        do {
            value = hVar.getValue();
            tokenCounters = (TokenCounters) value;
        } while (!hVar.a(value, TokenCounters.copy$default(tokenCounters, tokenCounters.getSeq() + 1, 0, 0, 6, null)));
    }

    public void incrementTokenStartsCount() {
        Object value;
        TokenCounters tokenCounters;
        h<TokenCounters> hVar = this._tokenCounters;
        do {
            value = hVar.getValue();
            tokenCounters = (TokenCounters) value;
        } while (!hVar.a(value, TokenCounters.copy$default(tokenCounters, 0, 0, tokenCounters.getStarts() + 1, 3, null)));
    }

    public void incrementTokenWinsCount() {
        Object value;
        TokenCounters tokenCounters;
        h<TokenCounters> hVar = this._tokenCounters;
        do {
            value = hVar.getValue();
            tokenCounters = (TokenCounters) value;
        } while (!hVar.a(value, TokenCounters.copy$default(tokenCounters, 0, tokenCounters.getWins() + 1, 0, 5, null)));
    }

    public boolean isFirstInitAttempt() {
        Object value;
        Boolean bool;
        h<Boolean> hVar = this._isFirstInitAttempt;
        do {
            value = hVar.getValue();
            bool = (Boolean) value;
            bool.booleanValue();
        } while (!hVar.a(value, Boolean.FALSE));
        return bool.booleanValue();
    }

    public boolean isTestModeEnabled() {
        Object value;
        Boolean boolValueOf;
        h<Boolean> hVar = this._isTestModeEnabled;
        do {
            value = hVar.getValue();
            ((Boolean) value).booleanValue();
            boolValueOf = Boolean.valueOf(SdkProperties.isTestMode());
        } while (!hVar.a(value, boolValueOf));
        return boolValueOf.booleanValue();
    }

    public Object persistNativeConfiguration(c<? super s> cVar) {
        ByteStringDataSource byteStringDataSource = this.nativeConfigDataSource;
        ByteString byteString = getNativeConfiguration().toByteString();
        wh.p.f(byteString, "nativeConfiguration.toByteString()");
        Object obj = byteStringDataSource.set(byteString, cVar);
        return obj == a.f() ? obj : s.a;
    }

    public void resetTokenCounters() {
        Object value;
        h<TokenCounters> hVar = this._tokenCounters;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, new TokenCounters(0, 0, 0)));
    }

    public void setGameId(String str) {
        Object value;
        h<String> hVar = this._gameId;
        do {
            value = hVar.getValue();
            ClientProperties.setGameId(str);
        } while (!hVar.a(value, str));
    }

    public Object setGatewayCache(ByteString byteString, c<? super s> cVar) {
        Object obj = this.gatewayCacheDataSource.set(byteString, cVar);
        return obj == a.f() ? obj : s.a;
    }

    public void setGatewayState(ByteString byteString) {
        Object value;
        wh.p.g(byteString, "value");
        h<ByteString> hVar = this._currentState;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, byteString));
    }

    public void setGatewayUrl(String str) {
        Object value;
        wh.p.g(str, "value");
        h<String> hVar = this._gatewayUrl;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, str));
    }

    public void setInitializationState(InitializationState initializationState) {
        Object value;
        wh.p.g(initializationState, "value");
        h<InitializationState> hVar = this._initializationState;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, initializationState));
    }

    public void setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration) {
        Object value;
        wh.p.g(nativeConfiguration, "value");
        h<NativeConfigurationOuterClass.NativeConfiguration> hVar = this._sdkConfiguration;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, nativeConfiguration));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object setPrivacy(ByteString byteString, c<? super s> cVar) {
        C00401 c00401;
        AndroidSessionRepository androidSessionRepository;
        if (cVar instanceof C00401) {
            c00401 = (C00401) cVar;
            int i = c00401.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00401.label = i - Integer.MIN_VALUE;
            } else {
                c00401 = new C00401(cVar);
            }
        } else {
            c00401 = new C00401(cVar);
        }
        Object obj = c00401.result;
        Object objF = a.f();
        int i2 = c00401.label;
        if (i2 != 0) {
            if (i2 == 1) {
                byteString = (ByteString) c00401.L$1;
                androidSessionRepository = (AndroidSessionRepository) c00401.L$0;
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
        ByteStringDataSource byteStringDataSource = this.privacyDataSource;
        c00401.L$0 = this;
        c00401.L$1 = byteString;
        c00401.label = 1;
        if (byteStringDataSource.set(byteString, c00401) == objF) {
            return objF;
        }
        androidSessionRepository = this;
        g<SessionChange> gVar = androidSessionRepository._onChange;
        SessionChange.UserConsentChange userConsentChange = new SessionChange.UserConsentChange(byteString);
        c00401.L$0 = null;
        c00401.L$1 = null;
        c00401.label = 2;
        if (gVar.emit(userConsentChange, c00401) == objF) {
            return objF;
        }
        return s.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object setPrivacyFsm(ByteString byteString, c<? super s> cVar) {
        C00411 c00411;
        AndroidSessionRepository androidSessionRepository;
        if (cVar instanceof C00411) {
            c00411 = (C00411) cVar;
            int i = c00411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00411.label = i - Integer.MIN_VALUE;
            } else {
                c00411 = new C00411(cVar);
            }
        } else {
            c00411 = new C00411(cVar);
        }
        Object obj = c00411.result;
        Object objF = a.f();
        int i2 = c00411.label;
        if (i2 != 0) {
            if (i2 == 1) {
                byteString = (ByteString) c00411.L$1;
                androidSessionRepository = (AndroidSessionRepository) c00411.L$0;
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
        ByteStringDataSource byteStringDataSource = this.fsmDataSource;
        c00411.L$0 = this;
        c00411.L$1 = byteString;
        c00411.label = 1;
        if (byteStringDataSource.set(byteString, c00411) == objF) {
            return objF;
        }
        androidSessionRepository = this;
        g<SessionChange> gVar = androidSessionRepository._onChange;
        SessionChange.PrivacyFsmChange privacyFsmChange = new SessionChange.PrivacyFsmChange(byteString);
        c00411.L$0 = null;
        c00411.L$1 = null;
        c00411.label = 2;
        if (gVar.emit(privacyFsmChange, c00411) == objF) {
            return objF;
        }
        return s.a;
    }

    public void setSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
        Object value;
        wh.p.g(sessionCounters, "value");
        h<SessionCountersOuterClass.SessionCounters> hVar = this._sessionCounters;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, sessionCounters));
    }

    public void setSessionToken(ByteString byteString) {
        Object value;
        wh.p.g(byteString, "value");
        h<ByteString> hVar = this._sessionToken;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, byteString));
    }

    public void setShouldInitialize(boolean z) {
        Object value;
        h<Boolean> hVar = this._shouldInitialize;
        do {
            value = hVar.getValue();
            ((Boolean) value).booleanValue();
        } while (!hVar.a(value, Boolean.valueOf(z)));
    }

    public void setTokenCounters(TokenCounters tokenCounters) {
        Object value;
        wh.p.g(tokenCounters, "value");
        h<TokenCounters> hVar = this._tokenCounters;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, tokenCounters));
    }

    public NativeConfigurationOuterClass.FeatureFlags getFeatureFlags() {
        NativeConfigurationOuterClass.FeatureFlags featureFlags = getNativeConfiguration().getFeatureFlags();
        wh.p.f(featureFlags, "nativeConfiguration.featureFlags");
        return featureFlags;
    }

    public boolean isDiagnosticsEnabled() {
        return getNativeConfiguration().getDiagnosticEvents().getEnabled();
    }

    public boolean isOmEnabled() {
        return getNativeConfiguration().getEnableOm();
    }

    public boolean isSdkInitialized() {
        if (getInitializationState() == InitializationState.INITIALIZED) {
            return true;
        }
        return false;
    }
}
