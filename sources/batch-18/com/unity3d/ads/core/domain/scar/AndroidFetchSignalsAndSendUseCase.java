package com.unity3d.ads.core.domain.scar;

import com.google.protobuf.ByteString;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.data.manager.ScarManager;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.AdFormatExtensions;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.ads.gmascar.models.BiddingSignals;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gi.j;
import hi.h;
import hi.i0;
import ih.s;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jh.r;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidFetchSignalsAndSendUseCase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AndroidFetchSignalsAndSendUseCase implements FetchSignalsAndSendUseCase {
    private final HandleGetTokenRequest handleGetTokenRequest;
    private final ScarManager scarManager;
    private final i0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.scar.AndroidFetchSignalsAndSendUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFetchSignalsAndSendUseCase.kt */
    @d(c = "com.unity3d.ads.core.domain.scar.AndroidFetchSignalsAndSendUseCase$invoke$2", f = "AndroidFetchSignalsAndSendUseCase.kt", l = {36, 56}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ TokenConfiguration $tokenConfiguration;
        public final /* synthetic */ ByteString $tokenId;
        public final /* synthetic */ int $tokenNumber;
        public long J$0;
        private /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TokenConfiguration tokenConfiguration, int i, ByteString byteString, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$tokenConfiguration = tokenConfiguration;
            this.$tokenNumber = i;
            this.$tokenId = byteString;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass2 anonymousClass2 = AndroidFetchSignalsAndSendUseCase.this.new AnonymousClass2(this.$tokenConfiguration, this.$tokenNumber, this.$tokenId, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00ff */
        /* JADX WARN: Code duplicated, block: B:46:0x0102 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v12 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v15 */
        /* JADX WARN: Type inference failed for: r4v16 */
        /* JADX WARN: Type inference failed for: r4v17 */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3, types: [long] */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Object obj2;
            ?? r4;
            Object objInvoke;
            long j;
            String str;
            Object signals;
            Object objF = a.f();
            int i = this.label;
            ?? r5 = 1;
            try {
                if (i != 0) {
                    if (i == 1) {
                        long j2 = this.J$0;
                        kotlin.c.b(obj);
                        signals = obj;
                        r5 = j2;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = this.J$0;
                        kotlin.c.b(obj);
                        objInvoke = obj;
                    }
                    if (((UniversalResponseOuterClass.UniversalResponse) objInvoke).hasError()) {
                        str = "native_scar_signals_upload_failure_time";
                    } else {
                        str = "native_scar_signals_upload_success_time";
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, str, oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), AndroidFetchSignalsAndSendUseCase.this.getTags(), null, null, oh.a.c(this.$tokenNumber), 24, null);
                    return s.a;
                }
                kotlin.c.b(obj);
                long jB = j.a.b();
                List requestedSignalFormats = AndroidFetchSignalsAndSendUseCase.this.getRequestedSignalFormats(this.$tokenConfiguration);
                if (requestedSignalFormats.isEmpty()) {
                    return s.a;
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, "native_scar_signals_collection_started", null, null, null, null, oh.a.c(this.$tokenNumber), 30, null);
                AndroidFetchSignalsAndSendUseCase androidFetchSignalsAndSendUseCase = AndroidFetchSignalsAndSendUseCase.this;
                try {
                    Result.a aVar = Result.Companion;
                    ScarManager scarManager = androidFetchSignalsAndSendUseCase.scarManager;
                    this.J$0 = jB;
                    this.label = 1;
                    signals = scarManager.getSignals(requestedSignalFormats, this);
                    if (signals == objF) {
                        return objF;
                    }
                    r5 = jB;
                } catch (Throwable th2) {
                    th = th2;
                    r5 = jB;
                    Result.a aVar2 = Result.Companion;
                    obj2 = Result.constructor-impl(kotlin.c.a(th));
                    r4 = r5;
                }
                obj2 = Result.constructor-impl((BiddingSignals) signals);
                r4 = r5;
            } catch (Throwable th3) {
                th = th3;
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            BiddingSignals biddingSignals = (BiddingSignals) obj2;
            SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, biddingSignals != null ? "native_scar_signals_collection_success_time" : "native_scar_signals_collection_failure_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(r4))), AndroidFetchSignalsAndSendUseCase.this.getTags(), null, null, oh.a.c(this.$tokenNumber), 24, null);
            if (biddingSignals == null) {
                return s.a;
            }
            long jB2 = j.a.b();
            SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, "native_scar_signals_upload_started", null, null, null, null, oh.a.c(this.$tokenNumber), 30, null);
            HandleGetTokenRequest handleGetTokenRequest = AndroidFetchSignalsAndSendUseCase.this.handleGetTokenRequest;
            ByteString byteString = this.$tokenId;
            this.J$0 = jB2;
            this.label = 2;
            objInvoke = handleGetTokenRequest.invoke(byteString, biddingSignals, this);
            if (objInvoke == objF) {
                return objF;
            }
            j = jB2;
            if (((UniversalResponseOuterClass.UniversalResponse) objInvoke).hasError()) {
                str = "native_scar_signals_upload_failure_time";
            } else {
                str = "native_scar_signals_upload_success_time";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, str, oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), AndroidFetchSignalsAndSendUseCase.this.getTags(), null, null, oh.a.c(this.$tokenNumber), 24, null);
            return s.a;
        }
    }

    public AndroidFetchSignalsAndSendUseCase(i0 i0Var, SessionRepository sessionRepository, ScarManager scarManager, HandleGetTokenRequest handleGetTokenRequest, SendDiagnosticEvent sendDiagnosticEvent) {
        wh.p.g(i0Var, "scope");
        wh.p.g(sessionRepository, "sessionRepository");
        wh.p.g(scarManager, "scarManager");
        wh.p.g(handleGetTokenRequest, "handleGetTokenRequest");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.scope = i0Var;
        this.sessionRepository = sessionRepository;
        this.scarManager = scarManager;
        this.handleGetTokenRequest = handleGetTokenRequest;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<InitializationResponseOuterClass.AdFormat> getRequestedSignalFormats(TokenConfiguration tokenConfiguration) {
        List<InitializationResponseOuterClass.AdFormat> listB;
        if (tokenConfiguration == null) {
            return this.sessionRepository.getScarEligibleFormats();
        }
        InitializationResponseOuterClass.AdFormat protoAdFormat = AdFormatExtensions.toProtoAdFormat(tokenConfiguration.getAdFormat());
        if (!this.sessionRepository.getScarEligibleFormats().contains(protoAdFormat)) {
            protoAdFormat = null;
        }
        return (protoAdFormat == null || (listB = r.b(protoAdFormat)) == null) ? jh.s.h() : listB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getTags() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List scarEligibleFormats = this.sessionRepository.getScarEligibleFormats();
        if (scarEligibleFormats.contains(InitializationResponseOuterClass.AdFormat.AD_FORMAT_BANNER)) {
            linkedHashMap.put("banner", "true");
        }
        if (scarEligibleFormats.contains(InitializationResponseOuterClass.AdFormat.AD_FORMAT_REWARDED)) {
            linkedHashMap.put("rewarded", "true");
        }
        if (scarEligibleFormats.contains(InitializationResponseOuterClass.AdFormat.AD_FORMAT_INTERSTITIAL)) {
            linkedHashMap.put("interstitial", "true");
        }
        return linkedHashMap;
    }

    public Object invoke(int i, ByteString byteString, TokenConfiguration tokenConfiguration, c<? super s> cVar) {
        h.d(this.scope, null, null, new AnonymousClass2(tokenConfiguration, i, byteString, null), 3, null);
        return s.a;
    }
}
