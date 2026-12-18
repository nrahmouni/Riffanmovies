package com.google.protobuf;

/* JADX INFO: compiled from: ApiKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ApiKtKt {
    /* JADX INFO: renamed from: -initializeapi, reason: not valid java name */
    public static final Api m38initializeapi(vh.l<? super ApiKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        ApiKt.Dsl.Companion companion = ApiKt.Dsl.Companion;
        Api.Builder builderNewBuilder = Api.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        ApiKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Api copy(Api api, vh.l<? super ApiKt.Dsl, ih.s> lVar) {
        wh.p.g(api, "<this>");
        wh.p.g(lVar, "block");
        ApiKt.Dsl.Companion companion = ApiKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = api.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        ApiKt.Dsl dsl_create = companion._create((Api.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final SourceContext getSourceContextOrNull(ApiOrBuilder apiOrBuilder) {
        wh.p.g(apiOrBuilder, "<this>");
        if (apiOrBuilder.hasSourceContext()) {
            return apiOrBuilder.getSourceContext();
        }
        return null;
    }
}
