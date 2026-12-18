package com.google.protobuf;

/* JADX INFO: compiled from: SourceContextKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SourceContextKtKt {
    /* JADX INFO: renamed from: -initializesourceContext, reason: not valid java name */
    public static final SourceContext m7initializesourceContext(vh.l<? super SourceContextKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        SourceContextKt.Dsl.Companion companion = SourceContextKt.Dsl.Companion;
        SourceContext.Builder builderNewBuilder = SourceContext.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        SourceContextKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final SourceContext copy(SourceContext sourceContext, vh.l<? super SourceContextKt.Dsl, ih.s> lVar) {
        wh.p.g(sourceContext, "<this>");
        wh.p.g(lVar, "block");
        SourceContextKt.Dsl.Companion companion = SourceContextKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = sourceContext.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        SourceContextKt.Dsl dsl_create = companion._create((SourceContext.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
