package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: DiagnosticTagKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DiagnosticTagKtKt {
    /* JADX INFO: renamed from: -initializediagnosticTag, reason: not valid java name */
    public static final DiagnosticEventRequestOuterClass.DiagnosticTag m10initializediagnosticTag(l<? super DiagnosticTagKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        DiagnosticTagKt.Dsl.Companion companion = DiagnosticTagKt.Dsl.Companion;
        DiagnosticEventRequestOuterClass.DiagnosticTag.Builder builderNewBuilder = DiagnosticEventRequestOuterClass.DiagnosticTag.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        DiagnosticTagKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DiagnosticEventRequestOuterClass.DiagnosticTag copy(DiagnosticEventRequestOuterClass.DiagnosticTag diagnosticTag, l<? super DiagnosticTagKt.Dsl, s> lVar) {
        p.g(diagnosticTag, "<this>");
        p.g(lVar, "block");
        DiagnosticTagKt.Dsl.Companion companion = DiagnosticTagKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = diagnosticTag.toBuilder();
        p.f(builder, "this.toBuilder()");
        DiagnosticTagKt.Dsl dsl_create = companion._create((DiagnosticEventRequestOuterClass.DiagnosticTag.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
