package com.google.protobuf;

/* JADX INFO: compiled from: UInt64ValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class UInt64ValueKtKt {
    /* JADX INFO: renamed from: -initializeuInt64Value, reason: not valid java name */
    public static final UInt64Value m46initializeuInt64Value(vh.l<? super UInt64ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        UInt64ValueKt.Dsl.Companion companion = UInt64ValueKt.Dsl.Companion;
        UInt64Value.Builder builderNewBuilder = UInt64Value.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        UInt64ValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final UInt64Value copy(UInt64Value uInt64Value, vh.l<? super UInt64ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(uInt64Value, "<this>");
        wh.p.g(lVar, "block");
        UInt64ValueKt.Dsl.Companion companion = UInt64ValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = uInt64Value.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        UInt64ValueKt.Dsl dsl_create = companion._create((UInt64Value.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
