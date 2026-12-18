package com.google.protobuf;

/* JADX INFO: compiled from: Int32ValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class Int32ValueKtKt {
    /* JADX INFO: renamed from: -initializeint32Value, reason: not valid java name */
    public static final Int32Value m41initializeint32Value(vh.l<? super Int32ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        Int32ValueKt.Dsl.Companion companion = Int32ValueKt.Dsl.Companion;
        Int32Value.Builder builderNewBuilder = Int32Value.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        Int32ValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Int32Value copy(Int32Value int32Value, vh.l<? super Int32ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(int32Value, "<this>");
        wh.p.g(lVar, "block");
        Int32ValueKt.Dsl.Companion companion = Int32ValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = int32Value.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        Int32ValueKt.Dsl dsl_create = companion._create((Int32Value.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
