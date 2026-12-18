package com.unity3d.ads.core.domain.work;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.kotlin.DslList;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.repository.SessionRepository;
import gatewayprotocol.v1.DiagnosticEventKt;
import gatewayprotocol.v1.DiagnosticEventRequestKt;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import java.util.ArrayList;
import jh.t;
import wh.p;

/* JADX INFO: compiled from: DiagnosticEventRequestWorkModifier.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class DiagnosticEventRequestWorkModifier {
    private final LifecycleDataSource lifecycleDataSource;
    private final SessionRepository sessionRepository;

    public DiagnosticEventRequestWorkModifier(SessionRepository sessionRepository, LifecycleDataSource lifecycleDataSource) {
        p.g(sessionRepository, "sessionRepository");
        p.g(lifecycleDataSource, "lifecycleDataSource");
        this.sessionRepository = sessionRepository;
        this.lifecycleDataSource = lifecycleDataSource;
    }

    public final UniversalRequestOuterClass.UniversalRequest invoke(UniversalRequestOuterClass.UniversalRequest universalRequest) {
        p.g(universalRequest, "universalRequest");
        UniversalRequestKt.Dsl.Companion companion = UniversalRequestKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = universalRequest.toBuilder();
        p.f(builder, "this.toBuilder()");
        UniversalRequestKt.Dsl dsl_create = companion._create((UniversalRequestOuterClass.UniversalRequest.Builder) builder);
        UniversalRequestOuterClass.UniversalRequest.Payload payload = dsl_create.getPayload();
        UniversalRequestKt.PayloadKt.Dsl.Companion companion2 = UniversalRequestKt.PayloadKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder2 = payload.toBuilder();
        p.f(builder2, "this.toBuilder()");
        UniversalRequestKt.PayloadKt.Dsl dsl_create2 = companion2._create((UniversalRequestOuterClass.UniversalRequest.Payload.Builder) builder2);
        DiagnosticEventRequestOuterClass.DiagnosticEventRequest diagnosticEventRequest = dsl_create2.getDiagnosticEventRequest();
        DiagnosticEventRequestKt.Dsl.Companion companion3 = DiagnosticEventRequestKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder3 = diagnosticEventRequest.toBuilder();
        p.f(builder3, "this.toBuilder()");
        DiagnosticEventRequestKt.Dsl dsl_create3 = companion3._create((DiagnosticEventRequestOuterClass.DiagnosticEventRequest.Builder) builder3);
        DslList<DiagnosticEventRequestOuterClass.DiagnosticEvent> batch = dsl_create3.getBatch();
        ArrayList arrayList = new ArrayList(t.r(batch, 10));
        for (DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent : batch) {
            DiagnosticEventKt.Dsl.Companion companion4 = DiagnosticEventKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder4 = diagnosticEvent.toBuilder();
            p.f(builder4, "this.toBuilder()");
            DiagnosticEventKt.Dsl dsl_create4 = companion4._create((DiagnosticEventRequestOuterClass.DiagnosticEvent.Builder) builder4);
            dsl_create4.putStringTags(dsl_create4.getStringTagsMap(), "same_session", String.valueOf(p.b(universalRequest.getSharedData().getSessionToken(), this.sessionRepository.getSessionToken())));
            dsl_create4.putStringTags(dsl_create4.getStringTagsMap(), "app_active", String.valueOf(this.lifecycleDataSource.appIsForeground()));
            arrayList.add(dsl_create4._build());
        }
        dsl_create3.clearBatch(dsl_create3.getBatch());
        dsl_create3.addAllBatch(dsl_create3.getBatch(), arrayList);
        dsl_create2.setDiagnosticEventRequest(dsl_create3._build());
        dsl_create.setPayload(dsl_create2._build());
        return dsl_create._build();
    }
}
