package com.google.protobuf;

/* JADX INFO: compiled from: Int64ValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class Int64ValueKtKt {
    /* JADX INFO: renamed from: -initializeint64Value, reason: not valid java name */
    public static final Int64Value m42initializeint64Value(vh.l<? super Int64ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        Int64ValueKt.Dsl.Companion companion = Int64ValueKt.Dsl.Companion;
        Int64Value.Builder builderNewBuilder = Int64Value.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        Int64ValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Int64Value copy(Int64Value int64Value, vh.l<? super Int64ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(int64Value, "<this>");
        wh.p.g(lVar, "block");
        Int64ValueKt.Dsl.Companion companion = Int64ValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = int64Value.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        Int64ValueKt.Dsl dsl_create = companion._create((Int64Value.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
