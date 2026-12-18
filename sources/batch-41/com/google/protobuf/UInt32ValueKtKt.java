package com.google.protobuf;

/* JADX INFO: compiled from: UInt32ValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class UInt32ValueKtKt {
    /* JADX INFO: renamed from: -initializeuInt32Value, reason: not valid java name */
    public static final UInt32Value m24initializeuInt32Value(vh.l<? super UInt32ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        UInt32ValueKt.Dsl.Companion companion = UInt32ValueKt.Dsl.Companion;
        UInt32Value.Builder builderNewBuilder = UInt32Value.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        UInt32ValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final UInt32Value copy(UInt32Value uInt32Value, vh.l<? super UInt32ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(uInt32Value, "<this>");
        wh.p.g(lVar, "block");
        UInt32ValueKt.Dsl.Companion companion = UInt32ValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = uInt32Value.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        UInt32ValueKt.Dsl dsl_create = companion._create((UInt32Value.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
