package com.google.protobuf;

/* JADX INFO: compiled from: AnyKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AnyKtKt {
    /* JADX INFO: renamed from: -initializeany, reason: not valid java name */
    public static final Any m6initializeany(vh.l<? super AnyKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        AnyKt.Dsl.Companion companion = AnyKt.Dsl.Companion;
        Any.Builder builderNewBuilder = Any.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        AnyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Any copy(Any any, vh.l<? super AnyKt.Dsl, ih.s> lVar) {
        wh.p.g(any, "<this>");
        wh.p.g(lVar, "block");
        AnyKt.Dsl.Companion companion = AnyKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = any.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        AnyKt.Dsl dsl_create = companion._create((Any.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
