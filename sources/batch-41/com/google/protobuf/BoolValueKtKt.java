package com.google.protobuf;

/* JADX INFO: compiled from: BoolValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class BoolValueKtKt {
    /* JADX INFO: renamed from: -initializeboolValue, reason: not valid java name */
    public static final BoolValue m19initializeboolValue(vh.l<? super BoolValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        BoolValueKt.Dsl.Companion companion = BoolValueKt.Dsl.Companion;
        BoolValue.Builder builderNewBuilder = BoolValue.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        BoolValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final BoolValue copy(BoolValue boolValue, vh.l<? super BoolValueKt.Dsl, ih.s> lVar) {
        wh.p.g(boolValue, "<this>");
        wh.p.g(lVar, "block");
        BoolValueKt.Dsl.Companion companion = BoolValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = boolValue.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        BoolValueKt.Dsl dsl_create = companion._create((BoolValue.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
